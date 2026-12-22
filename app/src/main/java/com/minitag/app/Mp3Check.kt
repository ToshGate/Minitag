package com.minitag.app

import java.io.File
import java.io.RandomAccessFile

/**
 * Verificação estrutural de um MP3 acabado de converter: o 1.º frame a seguir ao ID3v2 tem de
 * ser o frame Xing/Info (é ele que guarda a duração) e o frame seguinte tem de começar exactamente
 * onde esse acaba. Leitores como o ExoPlayer/Media3 exigem este encadeamento; sem ele ignoram o
 * Xing e estimam a duração pelo bitrate do primeiro frame (muito errado em VBR).
 * Sem dependências Android.
 */
object Mp3Check {
    /** null = ficheiro bem formado; caso contrário, o motivo. */
    fun problem(file: File): String? = RandomAccessFile(file, "r").use { f ->
        val head = ByteArray(10)
        f.seek(0); f.readFully(head)
        var pos = 0L
        if (head[0] == 'I'.code.toByte() && head[1] == 'D'.code.toByte() && head[2] == '3'.code.toByte()) {
            val size = ((head[6].toInt() and 0x7f) shl 21) or ((head[7].toInt() and 0x7f) shl 14) or
                ((head[8].toInt() and 0x7f) shl 7) or (head[9].toInt() and 0x7f)
            pos = 10L + size + if (head[5].toInt() and 0x10 != 0) 10 else 0 // rodapé ID3v2.4
        }
        val first = header(f, pos) ?: return "sem frame MPEG no início do áudio"
        val buf = ByteArray(first.length)
        f.seek(pos); f.readFully(buf)
        val text = String(buf, Charsets.ISO_8859_1)
        if ("Xing" !in text && "Info" !in text) return "o 1.º frame não tem o cabeçalho Xing/Info (duração)"
        val next = header(f, pos + first.length)
            ?: return "o frame a seguir ao cabeçalho Xing não começa onde devia (estrutura partida)"
        if (next.sampleRate != first.sampleRate || next.version != first.version)
            return "frames seguintes incompatíveis com o cabeçalho Xing"
        null
    }

    private class Header(val version: Int, val sampleRate: Int, val length: Int)

    private val BITRATE_V1 = intArrayOf(0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 0)
    private val BITRATE_V2 = intArrayOf(0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160, 0)
    private val RATES = intArrayOf(44100, 48000, 32000, 0)

    /** Cabeçalho MPEG Layer III na posição dada, ou null se lá não houver um válido. */
    private fun header(f: RandomAccessFile, pos: Long): Header? {
        if (pos < 0 || pos + 4 > f.length()) return null
        val b = ByteArray(4); f.seek(pos); f.readFully(b)
        val h = ((b[0].toInt() and 0xff) shl 24) or ((b[1].toInt() and 0xff) shl 16) or
            ((b[2].toInt() and 0xff) shl 8) or (b[3].toInt() and 0xff)
        if (h ushr 21 != 0x7ff) return null                 // sincronismo
        val ver = (h ushr 19) and 3                          // 3 = MPEG1, 2 = MPEG2, 0 = MPEG2.5
        if (ver == 1 || (h ushr 17) and 3 != 1) return null  // reservado / não é Layer III
        val br = (h ushr 12) and 0xf
        val sr = (h ushr 10) and 3
        if (br == 0 || br == 15 || sr == 3) return null
        val pad = (h ushr 9) and 1
        val rate = RATES[sr] shr (if (ver == 3) 0 else if (ver == 2) 1 else 2)
        val kbps = if (ver == 3) BITRATE_V1[br] else BITRATE_V2[br]
        val len = (if (ver == 3) 144_000 else 72_000) * kbps / rate + pad
        return Header(ver, rate, len)
    }
}
