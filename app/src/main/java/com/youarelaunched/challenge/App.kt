package com.youarelaunched.challenge

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.decode.SvgDecoder
import com.youarelaunched.challenge.data.repository.VendorsRepository
import com.youarelaunched.challenge.network.api.NetworkDataProvider
import kotlinx.coroutines.Dispatchers

class App : Application(), ImageLoaderFactory {

    val vendorsRepository by lazy {
        VendorsRepository(
            NetworkDataProvider(
                workDispatcher = Dispatchers.IO,
                appContext = this
            )
        )
    }

    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .components {
                add(SvgDecoder.Factory())
            }
            .build()
    }
}