package com.aethermall.app.data.repository

import com.aethermall.app.data.model.ATHL
import com.aethermall.app.data.model.ATHLCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ATHLRepository {
    private val athls: List<ATHL> = listOf(
        ATHL(
            id = 1,
            title = "Cold-Pressed Cold Brew — 500ml",
            description = "Single-origin Colombian concentrate with deep notes of dark cherry and cocoa. Cold-brewed for 18 hours then cold-pressed for an ultra-smooth finish. Ready to drink or dilute 1:1 with milk. No sugar, no preservatives.",
            category = ATHLCategory.GROCERIES,
            price = 14.50,
            imageUrl = "https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=800",
        ),
        ATHL(
            id = 2,
            title = "Noise-Cancelling Foldable Headphones",
            description = "Over-ear ANC headphones delivering studio-quality audio with 40-hour battery life. Premium leather memory-foam ear cups, touch controls, and dual-device Bluetooth pairing. Folds flat for travel.",
            category = ATHLCategory.ELECTRONICS,
            price = 79.95,
            imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=800",
        ),
        ATHL(
            id = 3,
            title = "Organic Cotton Oversized Sweatshirt",
            description = "Dropped-shoulder silhouette in brushed fleece interior. Made from 100% GOTS-certified organic cotton. Pre-washed for a lived-in softness from day one. Available in six understated tones. Sizes XS–XXL.",
            category = ATHLCategory.CLOTHING,
            price = 55.00,
            imageUrl = "https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=800",
        ),
        ATHL(
            id = 4,
            title = "Handwoven Jute Storage Basket Set",
            description = "Set of three nesting baskets in natural jute with hand-stitched leather handles. Sturdy double-wall construction holds shape when empty. 100% biodegradable and responsibly sourced. Sizes S/M/L.",
            category = ATHLCategory.HOME,
            price = 34.99,
            imageUrl = "https://images.unsplash.com/photo-1584184924103-e310d9dc82fc?w=800",
        ),
        ATHL(
            id = 5,
            title = "Lion's Mane & Ashwagandha Stack",
            description = "Dual-extract lion's mane (30% polysaccharides) combined with KSM-66 ashwagandha root. Clinically dosed for cognitive support and stress adaptation. 60 vegan capsules — one month's supply. Third-party tested.",
            category = ATHLCategory.HEALTH,
            price = 29.95,
            imageUrl = "https://images.unsplash.com/photo-1550572017-edd951b55104?w=800",
        ),
        ATHL(
            id = 6,
            title = "Smart Wireless Desk Lamp",
            description = "Touch-dimming LED lamp with 5 colour temperatures from 2700K warm to 6500K daylight. USB-C pass-through charging port on base. 50,000-hour lifespan. Flexible gooseneck arm adjusts 360°. Memory function retains last setting.",
            category = ATHLCategory.ELECTRONICS,
            price = 44.99,
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800",
        ),
        ATHL(
            id = 7,
            title = "Slim-Cut Stretch Chinos — Slate",
            description = "Four-way stretch fabric with a water-resistant DWR coating. Tapered slim cut sits just above the ankle. Hidden zip pocket, reinforced belt loops. Machine washable at 30°C. Available in slate, clay, and ink.",
            category = ATHLCategory.CLOTHING,
            price = 44.00,
            imageUrl = "https://images.unsplash.com/photo-1542272604-787c3835535d?w=800",
        ),
        ATHL(
            id = 8,
            title = "Artisan Sourdough Cracker Box",
            description = "Four varieties of hand-baked sourdough crackers: sea salt & rosemary, aged cheddar, black pepper & thyme, and smoked paprika. Each pack baked in small batches using a 72-hour fermented dough. Perfect for entertaining.",
            category = ATHLCategory.GROCERIES,
            price = 11.99,
            imageUrl = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=800",
        ),
        ATHL(
            id = 9,
            title = "Eucalyptus Shower Steamers — 12pk",
            description = "Dissolving aromatherapy tablets that transform your daily shower into a spa experience. Activated by steam, each tablet releases a blend of eucalyptus, peppermint, and bergamot. 100% natural, cruelty-free, and compostable packaging.",
            category = ATHLCategory.HEALTH,
            price = 19.99,
            imageUrl = "https://images.unsplash.com/photo-1571019614242-c5c5dee9f50b?w=800",
        ),
        ATHL(
            id = 10,
            title = "Minimalist Concrete Wall Clock",
            description = "Hand-cast ultra-thin concrete clock face with brushed brass hands. Silent sweep movement — completely noiseless. Diameter 30cm, depth just 8mm. Wall-mounted with a single nail. Each piece has a uniquely textured finish.",
            category = ATHLCategory.HOME,
            price = 59.00,
            imageUrl = "https://images.unsplash.com/photo-1544367567-0f2fcb009e0b?w=800",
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
