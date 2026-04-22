package com.youarelaunched.challenge.data.repository

import com.youarelaunched.challenge.data.model.Category
import com.youarelaunched.challenge.data.model.Vendor
import com.youarelaunched.challenge.network.api.ApiVendors

class VendorsRepository(private val api: ApiVendors) {

    suspend fun getVendors(): List<Vendor> {
        return api.getVendors().map { networkVendor ->
            Vendor(
                id = networkVendor.id,
                companyName = networkVendor.companyName,
                areaServed = networkVendor.areaServed,
                coverPhotoUrl = networkVendor.coverPhoto.mediaUrl,
                categories = networkVendor.categories?.map { cat ->
                    Category(
                        id = cat.id,
                        name = cat.name,
                        imageUrl = cat.image.mediaUrl
                    )
                } ?: emptyList(),
                tags = networkVendor.tags?.map { it.name } ?: emptyList(),
                isFavorited = networkVendor.favorite
            )
        }
    }
}