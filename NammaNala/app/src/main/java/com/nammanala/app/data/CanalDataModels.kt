package com.nammanala.app.data

import java.util.Date

enum class IssueType { BREACH, BLOCKAGE, SILT, ILLEGAL_LIFTING }
enum class Severity  { LOW, MEDIUM, HIGH }
enum class MaintenanceStatus { SCHEDULED, IN_PROGRESS, COMPLETED, DELAYED }

data class WaterStatusUpdate(
    val id: String, val villageName: String, val message: String,
    val canalSection: String, val kmMarker: Int, val timestamp: Date,
    val confirmCount: Int, val reporterName: String, val tags: List<String>
)

data class CanalSection(
    val id: String, val name: String, val fromKm: Int, val toKm: Int,
    val flowPercentage: Int, val siltLevel: Int, val hasActiveAlert: Boolean
)

data class MaintenanceTask(
    val id: String, val title: String, val location: String,
    val scheduledDate: Date, val status: MaintenanceStatus, val canalSection: String
)

data class SiltAlert(
    val id: String, val location: String, val kmMarker: Int,
    val blockagePercent: Int, val farmerReportCount: Int, val urgency: String
)
