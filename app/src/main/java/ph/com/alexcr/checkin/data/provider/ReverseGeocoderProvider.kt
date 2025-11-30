package ph.com.alexcr.checkin.data.provider

import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import kotlinx.coroutines.suspendCancellableCoroutine
import java.io.IOException
import java.util.Locale
import kotlin.coroutines.resume

class ReverseGeocoderProvider(
    private val context: Context
) {
    suspend fun getAddress(lat: Double, lon: Double): String =
        suspendCancellableCoroutine { cont ->
            val geocoder = Geocoder(context, Locale.getDefault())

            if (!Geocoder.isPresent()) {
                cont.resume("Geocoder not available")
                return@suspendCancellableCoroutine
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                geocoder.getFromLocation(
                    lat, lon, 1,
                    object : Geocoder.GeocodeListener {
                        override fun onError(errorMessage: String?) {
                            cont.resume("Geocoding failed: ${errorMessage ?: "Unknown error"}")
                        }

                        override fun onGeocode(addresses: List<Address?>) {
                            val address = addresses.firstOrNull()?.getAddressLine(0) ?: "Unknown"
                            cont.resume(address)
                        }
                    }
                )
            } else {
                try {
                    val addresses = geocoder.getFromLocation(lat, lon, 1)
                    val address = addresses?.firstOrNull()?.getAddressLine(0) ?: "Unknown"
                    cont.resume(address)
                } catch (e: IOException) {
                    cont.resume("Geocoding error: ${e.localizedMessage}")
                }
            }
        }
}

