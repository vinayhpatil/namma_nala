package com.nammanala.app.utils

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.*

data class CanalMilestone(val id: String, val name: String, val km: Int, val lat: Double, val lng: Double)

object LocationHelper {
    val milestones = listOf(
        CanalMilestone("MS01", "Bathi Head Works",   0,  14.4400, 75.9000),
        CanalMilestone("MS02", "Hosakere Village",   12, 14.4500, 75.9100),
        CanalMilestone("MS03", "KM-18 Checkpoint",   18, 14.4644, 75.9218),
        CanalMilestone("MS04", "Kondajji Village",    24, 14.4750, 75.9350),
        CanalMilestone("MS05", "KM-31 Junction",      31, 14.4850, 75.9480),
        CanalMilestone("MS06", "Rayanal (Tail-End)",  38, 14.4950, 75.9600)
    )

    fun nearestMilestone(lat: Double, lng: Double): Pair<CanalMilestone, Float> {
        val results = FloatArray(1)
        return milestones.minByOrNull { ms ->
            Location.distanceBetween(lat, lng, ms.lat, ms.lng, results); results[0]
        }!!.let { ms ->
            Location.distanceBetween(lat, lng, ms.lat, ms.lng, results)
            Pair(ms, results[0])
        }
    }

    fun formatDistance(m: Float) = if (m < 1000) "${m.toInt()} m" else "${"%.1f".format(m / 1000)} km"

    @SuppressLint("MissingPermission")
    fun getLastLocation(ctx: Context, cb: (Location?) -> Unit) {
        LocationServices.getFusedLocationProviderClient(ctx).lastLocation
            .addOnSuccessListener(cb).addOnFailureListener { cb(null) }
    }
}
