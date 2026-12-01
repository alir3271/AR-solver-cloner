package com.arsolver.app.dashboard

/** A record is included only when AR Solver has persisted it locally. */
data class ManagedInstanceSummary(val id: String, val installedPackageCount: Int)

data class DashboardSnapshot(val instances: List<ManagedInstanceSummary>) {
    val instanceCount: Int get() = instances.size
    val installedPackageCount: Int get() = instances.sumOf { it.installedPackageCount }
}

/** Phase 1 has no persistence yet; this source deliberately reports an empty local state. */
fun interface DashboardRepository {
    fun getSnapshot(): DashboardSnapshot
}

class EmptyDashboardRepository : DashboardRepository {
    override fun getSnapshot() = DashboardSnapshot(emptyList())
}
