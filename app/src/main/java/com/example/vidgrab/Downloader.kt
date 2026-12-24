package com.example.vidgrab

import android.content.Context
import android.os.Environment
import com.yausername.youtubedl_android.YoutubeDL
import com.yausername.youtubedl_android.YoutubeDLRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

object Downloader {
    suspend fun run(ctx: Context, url: String, onProgress: (Float) -> Unit) =
        withContext(Dispatchers.IO) {
            val dir = File(ctx.getExternalFilesDir(Environment.DIRECTORY_MOVIES), "dl")
                .apply { mkdirs() }

            val req = YoutubeDLRequest(url)
            req.addOption("-o", "${dir.absolutePath}/%(title)s.%(ext)s")
            req.addOption("-f", "bv*+ba/b")
            req.addOption("--merge-output-format", "mp4")

            YoutubeDL.getInstance().execute(req) { progress, _, _ ->
                onProgress(progress)
            }
            dir
        }
}
