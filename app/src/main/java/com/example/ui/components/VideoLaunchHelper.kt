package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

object VideoLaunchHelper {
    fun openVideoSearch(context: Context, query: String) {
        if (query.isBlank()) return
        val encoded = Uri.encode(query)
        val url = "https://www.youtube.com/results?search_query=$encoded"
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching {
            context.startActivity(intent)
        }.onFailure {
            Toast.makeText(context, "Browser ya YouTube app nahi mila.", Toast.LENGTH_SHORT).show()
        }
    }
}
