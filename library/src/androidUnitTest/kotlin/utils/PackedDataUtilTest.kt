package com.freeraspkmp.android.utils

import app.talsec.rasp.security.api.PackedDataResult
import com.freeraspkmp.model.exception.FreeraspKMPException
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class PackedDataUtilTest {

    @Test
    fun successReturnsTheDecryptedData() {
        val data = byteArrayOf(1, 2, 3)

        assertContentEquals(data, PackedDataResult.Success(data).toDecryptedData())
    }

    @Test
    fun errorIsThrownWithTheMessageOfTheSdk() {
        val exception = assertFailsWith<FreeraspKMPException> {
            PackedDataResult.Error("authentication failed").toDecryptedData()
        }

        assertEquals("authentication failed", exception.message)
    }
}
