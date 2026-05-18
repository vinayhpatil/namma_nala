package com.nammanala.app.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.nammanala.app.R
import com.nammanala.app.data.MaintenanceStatus
import com.nammanala.app.data.MockDataRepository
import java.text.SimpleDateFormat
import java.util.*

class MaintenanceFragment : Fragment() {
    private val fmt = SimpleDateFormat("dd MMM", Locale.getDefault())

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        i.inflate(R.layout.fragment_maintenance, c, false)

    override fun onViewCreated(view: View, s: Bundle?) {
        val schedList = view.findViewById<LinearLayout>(R.id.schedule_list)
        MockDataRepository.getMaintenanceTasks().forEach { task ->
            val row = layoutInflater.inflate(R.layout.item_maintenance_task, schedList, false)
            row.findViewById<TextView>(R.id.task_title).text    = task.title
            row.findViewById<TextView>(R.id.task_location).text = task.location
            row.findViewById<TextView>(R.id.task_date).text     = fmt.format(task.scheduledDate)
            val badge = row.findViewById<TextView>(R.id.task_status)
            badge.text = when (task.status) {
                MaintenanceStatus.SCHEDULED   -> "⏰ Scheduled"
                MaintenanceStatus.COMPLETED   -> "✓ Completed"
                MaintenanceStatus.DELAYED     -> "⚠ Delayed"
                MaintenanceStatus.IN_PROGRESS -> "🔄 In Progress"
            }
            schedList.addView(row)
        }
        val siltList = view.findViewById<LinearLayout>(R.id.silt_list)
        MockDataRepository.getSiltAlerts().forEach { silt ->
            val row = layoutInflater.inflate(R.layout.item_silt_alert, siltList, false)
            row.findViewById<TextView>(R.id.silt_name).text  = silt.location
            row.findViewById<TextView>(R.id.silt_km).text    = "KM ${silt.kmMarker}"
            row.findViewById<ProgressBar>(R.id.silt_bar).progress = silt.blockagePercent
            row.findViewById<TextView>(R.id.silt_meta).text =
                "${silt.blockagePercent}% blocked · ${silt.farmerReportCount} farmer reports · ${silt.urgency}"
            siltList.addView(row)
        }
    }
}
