package com.nammanala.app.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.nammanala.app.R
import com.nammanala.app.data.MockDataRepository
import java.text.SimpleDateFormat
import java.util.*

class FeedFragment : Fragment() {
    private val fmt = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        i.inflate(R.layout.fragment_feed, c, false)

    override fun onViewCreated(view: View, s: Bundle?) {
        val list = view.findViewById<LinearLayout>(R.id.feed_list)
        MockDataRepository.getWaterStatusFeed().forEach { u ->
            val row = layoutInflater.inflate(R.layout.item_feed_card, list, false)
            row.findViewById<TextView>(R.id.feed_village).text  = u.villageName
            row.findViewById<TextView>(R.id.feed_time).text     = fmt.format(u.timestamp)
            row.findViewById<TextView>(R.id.feed_message).text  = u.message
            row.findViewById<TextView>(R.id.feed_reporter).text = u.reporterName
            row.findViewById<TextView>(R.id.feed_section).text  = u.canalSection
            val btn = row.findViewById<Button>(R.id.btn_confirm)
            var count = u.confirmCount
            btn.text = "👍 $count confirm"
            btn.setOnClickListener { count++; btn.text = "👍 $count confirmed"; btn.isEnabled = false }
            list.addView(row)
        }
    }
}
