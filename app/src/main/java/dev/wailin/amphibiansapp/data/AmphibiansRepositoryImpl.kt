package dev.wailin.amphibiansapp.data

import dev.wailin.amphibiansapp.network.Amphibian
import dev.wailin.amphibiansapp.network.AmphibiansApiService

class AmphibiansRepositoryImpl(
    private val amphibiansApiService: AmphibiansApiService
) : AmphibiansRepository {
    override suspend fun getAmphibians(): List<Amphibian> =
        amphibiansApiService.getAmphibians()
}