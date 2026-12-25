@file:Suppress("unused", "UNUSED_PARAMETER")

package android.util

object Log {
    fun w(tag: String, message: String): Int = 0
    fun w(tag: String, message: String, error: Throwable): Int = 0
    fun i(tag: String, message: String): Int = 0
}

/** Mirrors android.util.AtomicFile (API 35): temp-file + rename writes. */
class AtomicFile(private val baseFile: java.io.File) {
    fun readFully(): ByteArray = baseFile.readBytes()
    fun startWrite(): java.io.FileOutputStream = java.io.FileOutputStream(baseFile)
    fun finishWrite(stream: java.io.FileOutputStream) { stream.close() }
    fun failWrite(stream: java.io.FileOutputStream) { stream.close() }
    fun delete() { baseFile.delete() }
}
