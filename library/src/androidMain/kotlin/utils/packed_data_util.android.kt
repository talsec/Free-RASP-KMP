package com.freeraspkmp.android.utils

import app.talsec.rasp.security.api.PackedDataResult
import com.freeraspkmp.model.exception.FreeraspKMPException

/**
 * Returns the decrypted data of a successful result, or throws [FreeraspKMPException] with the message of the SDK.
 */
internal fun PackedDataResult.toDecryptedData(): ByteArray = when (this) {
    is PackedDataResult.Success -> data
    is PackedDataResult.Error -> throw FreeraspKMPException(errorMsg)
    else -> throw FreeraspKMPException("Unknown packed data result")
}
