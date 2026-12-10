package com.droiddeck.launcher.gpu

import com.droiddeck.launcher.gpu.GpuInfo.Family
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MaliSocDetectionTest {
    @Test
    fun identifiesDimensity8400FamilySoCIdsAsMaliG720() {
        for (id in listOf("mt6899", "MT6899", "mt6989", "MT6989")) {
            val name = GpuInfo.maliOfSoc(listOf(id))
            assertEquals("Mali-G720 (by chip ${id.lowercase()})", name)
            assertEquals(Family.MALI_G720, GpuInfo.familyOf(false, 0, mali = name))
            assertTrue(GpuInfo.maliKbaseCovered(name!!))
        }
    }

    @Test
    fun recommendsKbaseOnAndroid15AndNewerForTheDetectedG720() {
        val name = GpuInfo.maliOfSoc(listOf("mt6899"))!!
        val gpu = GpuInfo(name, 0, GpuInfo.familyOf(false, 0, mali = name), "", false)

        assertEquals(DriverPairs.NAD_MALI_G720, DriverPairs.recommendedKey(gpu, emptyList(), sdk = 34))
        assertEquals(DriverPairs.NAD_MALI_KBASE, DriverPairs.recommendedKey(gpu, emptyList(), sdk = 35))
    }
}
