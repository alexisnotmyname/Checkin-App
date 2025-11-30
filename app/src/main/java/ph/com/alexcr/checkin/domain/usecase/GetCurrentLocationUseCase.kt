package ph.com.alexcr.checkin.domain.usecase

import ph.com.alexcr.checkin.data.provider.LocationProvider
import ph.com.alexcr.checkin.data.provider.ReverseGeocoderProvider
import ph.com.alexcr.checkin.domain.model.LocationData
import ph.com.alexcr.checkin.domain.model.Result

class GetCurrentLocationUseCase(
    private val locationProvider: LocationProvider,
    private val reverseGeocoderProvider: ReverseGeocoderProvider,
) {
    suspend operator fun invoke(): Result<LocationData> {
        val currentLocation = locationProvider.getCurrentLocation()
        return currentLocation?.let {
            val lat = currentLocation.latitude
            val lon = currentLocation.longitude
            val address = reverseGeocoderProvider.getAddress(lat, lon)
            Result.Success(LocationData(lat = lat, lon = lon, address = address))
        } ?: run {
            Result.Error(Throwable("Location not available"))
        }
    }
}