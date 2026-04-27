package com.aethermall.app.data.model

import androidx.annotation.StringRes
import com.aethermall.app.R

enum class ATHLCategory(@field:StringRes val titleRes: Int) {
    GROCERIES(R.string.category_groceries),
    ELECTRONICS(R.string.category_electronics),
    CLOTHING(R.string.category_clothing),
    HOME(R.string.category_home),
    HEALTH(R.string.category_health),
    STATIONERY(R.string.category_stationery),
}
