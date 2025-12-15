package com.aly_yoryo.amphibians.data


import com.aly_yoryo.amphibians.model.Amphibian
import com.aly_yoryo.amphibians.network.AmphibiansApiService

/**
 * Repository retrieves amphibian data from underlying data source.
 */
interface AmphibiansRepository {
    /** Retrieves list of amphibians from underlying data source */
    suspend fun getAmphibians(): List<Amphibian>
}

class DefaultAmphibiansRepository(
    private val amphibiansApiService: AmphibiansApiService
) : AmphibiansRepository {
    /** Retrieves list of amphibians from underlying data source */
    override suspend fun getAmphibians():
            List<Amphibian> = amphibiansApiService.getAmphibians()
}