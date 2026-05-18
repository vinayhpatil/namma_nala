package com.nammanala.app.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.nammanala.app.R
import com.nammanala.app.data.MockDataRepository

class MapFragment : Fragment() {
    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        i.inflate(R.layout.fragment_map, c, false)

    override fun onViewCreated(view: View, s: Bundle?) {
        val sections = MockDataRepository.getCanalSections()
        view.findViewById<TextView>(R.id.stat_health).text = "${sections.map{it.flowPercentage}.average().toInt()}%"
        view.findViewById<TextView>(R.id.stat_alerts).text = "${sections.count{it.hasActiveAlert}}"
        view.findViewById<TextView>(R.id.stat_efficiency).text = "${sections.minOf{it.flowPercentage}}%"
        view.findViewById<TextView>(R.id.stat_reports).text = "11"
        val list = view.findViewById<LinearLayout>(R.id.canal_sections_list)
        sections.forEach { sec ->
            val row = layoutInflater.inflate(R.layout.item_canal_section, list, false)
            row.findViewById<TextView>(R.id.canal_name).text = sec.name
            row.findViewById<TextView>(R.id.canal_km).text = "KM ${sec.fromKm}–${sec.toKm}"
            row.findViewById<ProgressBar>(R.id.flow_progress).progress = sec.flowPercentage
            row.findViewById<TextView>(R.id.flow_pct).text = "${sec.flowPercentage}%"
            if (sec.hasActiveAlert) row.setBackgroundColor(0xFFFFF0F0.toInt())
            list.addView(row)
        }
    }
}
