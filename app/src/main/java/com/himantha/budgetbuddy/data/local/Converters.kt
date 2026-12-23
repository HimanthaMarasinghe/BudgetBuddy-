package com.himantha.budgetbuddy.data.local

import androidx.room.TypeConverter
import com.himantha.budgetbuddy.model.ExpenseCategory

class Converters {

    @TypeConverter
    fun fromCategory(category: ExpenseCategory): String {
        return category.name
    }

    @TypeConverter
    fun toCategory(value: String): ExpenseCategory {
        return runCatching { ExpenseCategory.valueOf(value) }
            .getOrDefault(ExpenseCategory.OTHER)
    }
}