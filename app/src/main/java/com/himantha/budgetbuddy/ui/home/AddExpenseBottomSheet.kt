package com.himantha.budgetbuddy.ui.home

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.ui.text.font.FontWeight
import com.himantha.budgetbuddy.model.Expense
import com.himantha.budgetbuddy.model.ExpenseCategory
import com.himantha.budgetbuddy.ui.theme.EmeraldPrimary
import com.himantha.budgetbuddy.ui.theme.SurfaceDark
import com.himantha.budgetbuddy.ui.theme.SurfaceWhite
import com.himantha.budgetbuddy.ui.theme.TextPrimaryDark
import com.himantha.budgetbuddy.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseBottomSheet(
    initialExpense: Expense? = null,
    onDismiss: () -> Unit,
    onConfirm: (title: String, amount: Double, category: ExpenseCategory) -> Unit
) {
    val isEditing = initialExpense != null
    var title by remember(initialExpense) {
        mutableStateOf(initialExpense?.title ?: "")
    }
    var amount by remember(initialExpense) {
        mutableStateOf(initialExpense?.amount?.toString() ?: "")
    }
    var selectedCategory by remember(initialExpense) {
        mutableStateOf(initialExpense?.category ?: ExpenseCategory.FOOD)
    }
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    )
    val parsedAmount = amount.toDoubleOrNull()
    val isValidAmount = title.isNotBlank() && parsedAmount != null && parsedAmount > 0.0

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SurfaceDark,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Sheet Title
            Text(
                text = if (isEditing) "Edit Expense" else "New Expense",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = TextPrimaryDark
            )

            // Title Input
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                placeholder = { Text("e.g., Coffee, Groceries") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            // Amount Input
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount") },
                placeholder = { Text("0.00") },
                prefix = { Text("$") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(keyboardType =
                    KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            // Category Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Category",
                    style = MaterialTheme.typography.labelLarge,
                    color = TextSecondary
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ExpenseCategory.entries.forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category.displayName) },
                            shape = RoundedCornerShape(12.dp),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor =
                                    category.color.copy(alpha = 0.16f),
                                selectedLabelColor = category.color,
                                selectedLeadingIconColor = category.color
                            ),
                            leadingIcon = {
                                Icon(
                                    imageVector = category.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Full-width Emerald Action Button
            Button(
                onClick = {
                    if (parsedAmount != null) {
                        onConfirm(title, parsedAmount, selectedCategory)
                    }
                },
                enabled = isValidAmount,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = EmeraldPrimary,
                    contentColor = SurfaceWhite
                )
            ) {
                Text(
                    text = if (isEditing) "Save Changes" else "Add Expense",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }

    //    AlertDialog(
//        onDismissRequest = onDismiss,
//        title = {
//            Text(text = "Add Expense")
//        },
//        text = {
//            Column(
//                verticalArrangement = Arrangement.spacedBy(12.dp)
//            ) {
//                OutlinedTextField(
//                    value = title,
//                    onValueChange = { title = it },
//                    label = { Text("Title") },
//                    placeholder = { Text("e.g., Coffee, Groceries") },
//                    singleLine = true,
//                    modifier = Modifier.fillMaxWidth()
//                )
//
//                Text(
//                    text = "Category",
//                    style = MaterialTheme.typography.labelLarge
//                )
//
//                FlowRow(
//                    horizontalArrangement = Arrangement.spacedBy(8.dp),
//                    verticalArrangement = Arrangement.spacedBy(4.dp)
//                ) {
//                    ExpenseCategory.entries.forEach { category ->
//                        FilterChip(
//                            selected = selectedCategory == category,
//                            onClick = { selectedCategory = category },
//                            label = { Text(category.displayName) },
//                            leadingIcon = {
//                                Icon(
//                                    imageVector = category.icon,
//                                    contentDescription = null,
//                                    modifier = Modifier.size(18.dp)
//                                )
//                            }
//                        )
//                    }
//                }
//
//                OutlinedTextField(
//                    value = amount,
//                    onValueChange = { amount = it },
//                    label = { Text("Amount") },
//                    placeholder = { Text("0.00") },
//                    prefix = { Text("$") },
//                    singleLine = true,
//                    keyboardOptions = KeyboardOptions(keyboardType =
//                        KeyboardType.Decimal),
//                    modifier = Modifier.fillMaxWidth()
//                )
//            }
//        },
//        confirmButton = {
//            Button(onClick = onConfirm) {
//                Text(text = "Save")
//            }
//        },
//        dismissButton = {
//            TextButton(onClick = onDismiss) {
//                Text(text = "Cancel")
//            }
//        }
//    )

}