package com.example.basdai

import org.junit.Assert.assertEquals
import org.junit.Test

class BasdaiCalculatorTest {
    @Test
    fun calculateBasdai_usesAverageMorningStiffnessScore() {
        val result = calculateBasdai(listOf(4f, 5f, 6f, 7f, 8f, 2f))

        assertEquals(5.4f, result, 0.001f)
    }
}
