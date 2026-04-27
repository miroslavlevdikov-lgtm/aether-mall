package com.aethermall.app.data.repository

import com.aethermall.app.R
import com.aethermall.app.data.model.ATHL
import com.aethermall.app.data.model.ATHLCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ATHLRepository {
    private val athls: List<ATHL> = listOf(
        ATHL(
            id = 1,
            title = "Organic Mixed Nuts — 500g",
            description = "A premium blend of cashews, almonds, walnuts, and Brazil nuts sourced from certified organic farms. Rich in healthy fats, protein, and essential minerals. No added salt, oil, or artificial preservatives. Great as a snack or salad topping.",
            category = ATHLCategory.GROCERIES,
            price = 12.99,
            imageRes = R.drawable.athl_1,
        ),
        ATHL(
            id = 2,
            title = "Wireless Bluetooth Earbuds",
            description = "True wireless earbuds with active noise cancellation, 30-hour total battery life, and IPX5 water resistance. Fast charging gives 2 hours of playback in just 10 minutes. Comfortable ear tips in 3 sizes included.",
            category = ATHLCategory.ELECTRONICS,
            price = 59.95,
            imageRes = R.drawable.athl_2,
        ),
        ATHL(
            id = 3,
            title = "Men's Oxford Shirt — White",
            description = "Classic Oxford weave shirt crafted from 100% combed cotton. Tailored fit with a button-down collar and single chest pocket. Machine washable and easy to iron. Available in S, M, L, XL.",
            category = ATHLCategory.CLOTHING,
            price = 39.00,
            imageRes = R.drawable.athl_3,
        ),
        ATHL(
            id = 4,
            title = "Bamboo Cutting Board Set",
            description = "Set of three eco-friendly bamboo cutting boards in small, medium, and large sizes. Naturally antimicrobial and gentle on knife edges. Juice groove design prevents spills. Dishwasher safe and food-grade certified.",
            category = ATHLCategory.HOME,
            price = 24.99,
            imageRes = R.drawable.athl_4,
        ),
        ATHL(
            id = 5,
            title = "Vitamin D3 + K2 Supplements",
            description = "High-potency Vitamin D3 (4000 IU) combined with K2 (MK-7, 100mcg) for maximum absorption and bone health support. 90 vegetarian capsules. Suitable for adults. No fillers, colours, or artificial additives.",
            category = ATHLCategory.HEALTH,
            price = 18.50,
            imageRes = R.drawable.athl_5,
        ),
        ATHL(
            id = 6,
            title = "Portable Power Bank — 20,000mAh",
            description = "High-capacity power bank with dual USB-A and one USB-C output. Supports 22.5W fast charging. LED display shows remaining charge. Slim profile fits easily in a bag. Charges two phones simultaneously.",
            category = ATHLCategory.ELECTRONICS,
            price = 44.99,
            imageRes = R.drawable.athl_6,
        ),
        ATHL(
            id = 7,
            title = "Women's Wool Blend Cardigan",
            description = "Cosy button-front cardigan in a soft wool-acrylic blend. Ribbed cuffs and hem for a neat finish. Perfect layering piece for transitional weather. Available in navy, camel, and charcoal.",
            category = ATHLCategory.CLOTHING,
            price = 49.00,
            imageRes = R.drawable.athl_7,
        ),
        ATHL(
            id = 8,
            title = "A4 Hardcover Notebook — 200 Pages",
            description = "Premium hardcover notebook with 200 pages of 90gsm acid-free paper. Lay-flat binding for comfortable writing. Elastic closure strap and ribbon bookmark. Ruled pages with subtle grid reference.",
            category = ATHLCategory.STATIONERY,
            price = 9.95,
            imageRes = R.drawable.athl_8,
        ),
        ATHL(
            id = 9,
            title = "Scented Soy Wax Candles — Set of 3",
            description = "Hand-poured soy wax candles in vanilla, lavender, and cedarwood fragrances. 40-hour burn time each. Cotton wick for clean burning. Presented in reusable amber glass jars.",
            category = ATHLCategory.HOME,
            price = 29.99,
            imageRes = R.drawable.athl_9,
        ),
        ATHL(
            id = 10,
            title = "Arabica Ground Coffee — 250g",
            description = "Single-origin 100% Arabica ground coffee from the highlands of Ethiopia. Medium roast with tasting notes of dark chocolate, dried fruit, and hazelnut. Freshly ground and sealed for peak freshness.",
            category = ATHLCategory.GROCERIES,
            price = 11.50,
            imageRes = R.drawable.athl_10,
        ),
    )

    fun observeById(id: Int): Flow<ATHL?> {
        val item = athls.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): ATHL? {
        return athls.find { it.id == id }
    }

    fun observeAll(): Flow<List<ATHL>> {
        return flowOf(athls)
    }
}
