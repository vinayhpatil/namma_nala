package com.nammanala.app.data

import java.util.Date

object MockDataRepository {
    private fun h(hrs: Long) = Date(System.currentTimeMillis() - hrs * 3_600_000)
    private fun d(days: Long) = Date(System.currentTimeMillis() - days * 86_400_000)
    private fun df(days: Long) = Date(System.currentTimeMillis() + days * 86_400_000)

    fun getCanalSections() = listOf(
        CanalSection("C1", "Primary — KM 0–15",  0,  15, 88, 12, false),
        CanalSection("C2", "Primary — KM 15–30", 15, 30, 64, 38, true),
        CanalSection("C3", "Secondary S1 Branch", 14, 20, 72, 20, false),
        CanalSection("C4", "Secondary S3 Branch", 28, 38, 31, 87, true)
    )

    fun getWaterStatusFeed() = listOf(
        WaterStatusUpdate("F1","Kondajji Village",
            "Water reached our fields. Flow ~70% of normal. Tail-end farmers please note 2-hour delay.",
            "Primary KM 24", 24, h(2), 12, "Raju K. · Farmer Guard", listOf("Water Reached","KM 24")),
        WaterStatusUpdate("F2","Hosakere — KM 18",
            "Breach spotted on left bank. ~2-foot gap. Water escaping into adjoining field. Team dispatched.",
            "Primary KM 18", 18, h(5), 7, "Sridevi M. · Farmer Guard", listOf("Breach Active","High Priority")),
        WaterStatusUpdate("F3","Rayanal (Tail-End)",
            "No water since yesterday morning. Silt at S3 junction suspected. Crops at risk. Urgent de-silting needed.",
            "Secondary S3", 31, h(14), 19, "Basavaraj P. · Tail-End Farmer", listOf("Silt Alert","No Flow")),
        WaterStatusUpdate("F4","Bathi Head Works",
            "Release started: 2.4 cumecs for Hosakere branch. Expected: Kondajji 10 AM, Rayanal 1 PM.",
            "Head Works KM 0", 0, h(20), 34, "AEE Irrigation Office", listOf("Official Update"))
    )

    fun getMaintenanceTasks() = listOf(
        MaintenanceTask("M1","De-silting — KM 24–28","Kondajji to Rayanal junction",df(4),MaintenanceStatus.SCHEDULED,"Secondary S3"),
        MaintenanceTask("M2","Bank reinforcement — KM 15–17","Left bank, Hosakere bypass",d(3),MaintenanceStatus.COMPLETED,"Primary"),
        MaintenanceTask("M3","Gate inspection — Head Works","Bathi headworks, sluice gate 3",df(1),MaintenanceStatus.DELAYED,"Primary")
    )

    fun getSiltAlerts() = listOf(
        SiltAlert("S1","S3 Junction — Rayanal",31,87,19,"URGENT"),
        SiltAlert("S2","KM 22–24 Stretch",22,52,8,"MONITOR"),
        SiltAlert("S3","Secondary S1 Offtake",14,28,3,"LOW")
    )

    fun simulatedWaterLevel(sectionId: String): Int {
        val base = mapOf("C1" to 88,"C2" to 64,"C3" to 72,"C4" to 31)
        return ((base[sectionId] ?: 50) + (-3..3).random()).coerceIn(0,100)
    }
}
