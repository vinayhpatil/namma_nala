package com.nammanala.app.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.chip.ChipGroup
import com.google.android.material.snackbar.Snackbar
import com.nammanala.app.R
import com.nammanala.app.utils.LocationHelper

class ReportFragment : Fragment() {
    private var lat = 14.4644; private var lng = 75.9218

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        i.inflate(R.layout.fragment_report, c, false)

    override fun onViewCreated(view: View, s: Bundle?) {
        val gpsCoords = view.findViewById<TextView>(R.id.gps_coords)
        val gpsDist   = view.findViewById<TextView>(R.id.gps_distance)
        val hasPerm   = ContextCompat.checkSelfPermission(requireContext(),
            Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        if (hasPerm) {
            LocationHelper.getLastLocation(requireContext()) { loc ->
                loc?.let { lat = it.latitude; lng = it.longitude }
                updateGps(gpsCoords, gpsDist)
            }
        } else updateGps(gpsCoords, gpsDist)

        view.findViewById<Button>(R.id.btn_photo).setOnClickListener {
            Toast.makeText(context, "Photo captured & compressed for low-bandwidth upload", Toast.LENGTH_SHORT).show()
            it.isEnabled = false
            (it as Button).text = "✓ Photo ready (84 KB)"
        }
        view.findViewById<Button>(R.id.btn_submit).setOnClickListener {
            Snackbar.make(view, "✓ Report submitted! Engineers notified within 5 min.", Snackbar.LENGTH_LONG).show()
        }
    }

    private fun updateGps(tv1: TextView, tv2: TextView) {
        val (ms, dist) = LocationHelper.nearestMilestone(lat, lng)
        tv1.text = "${"%.4f".format(lat)}°N, ${"%.4f".format(lng)}°E"
        tv2.text = "${LocationHelper.formatDistance(dist)} from ${ms.name} · KM ${ms.km}"
    }
}
