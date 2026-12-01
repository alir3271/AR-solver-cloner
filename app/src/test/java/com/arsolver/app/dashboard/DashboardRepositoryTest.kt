package com.arsolver.app.dashboard

import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardRepositoryTest {
    @Test
    fun emptyRepositoryReportsNoRecordedState() {
        val snapshot = EmptyDashboardRepository().getSnapshot()
        assertEquals(0, snapshot.instanceCount)
        assertEquals(0, snapshot.installedPackageCount)
    }

    @Test
    fun summaryCountsAreDerivedFromRepositoryRecords() {
        val snapshot = DashboardSnapshot(
            listOf(ManagedInstanceSummary("one", 2), ManagedInstanceSummary("two", 1)),
        )
        assertEquals(2, snapshot.instanceCount)
        assertEquals(3, snapshot.installedPackageCount)
    }
}
