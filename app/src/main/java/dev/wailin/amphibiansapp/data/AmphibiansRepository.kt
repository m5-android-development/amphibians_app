package dev.wailin.amphibiansapp.data

import dev.wailin.amphibiansapp.network.Amphibian

interface AmphibiansRepository {
    suspend fun getAmphibians(): List<Amphibian>
}