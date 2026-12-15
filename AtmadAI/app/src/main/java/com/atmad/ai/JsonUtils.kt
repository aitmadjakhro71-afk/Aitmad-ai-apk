package com.atmad.ai

import android.webkit.JavascriptInterface
import android.content.Context
import org.json.JSONObject
import org.json.JSONArray
import org.json.JSONException
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class JsonUtils(private val context: Context) {

    @JavascriptInterface
    fun fetchJson(url: String): String {
        return try {
            val connection = (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                connectTimeout = 10000
                readTimeout = 10000
                useCaches = false
                allowUserInteraction = false
            }
            val responseCode = connection.responseCode
            if (responseCode in 200..299) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = StringBuilder()
                var line: String?
                while (reader.readLine().also { line = it } != null) {
                    response.append(line)
                }
                reader.close()
                response.toString()
            } else {
                "{\"error\":\"HTTP $responseCode\"}"
            }
        } catch (e: Exception) {
            "{\"error\":\"${e.message}\"}"
        }
    }

    @JavascriptInterface
    fun parseJson(jsonString: String): JSONObject {
        return try {
            JSONObject(jsonString)
        } catch (e: JSONException) {
            JSONObject()
        }
    }

    @JavascriptInterface
    fun parseJsonArray(jsonString: String): JSONArray {
        return try {
            JSONArray(jsonString)
        } catch (e: JSONException) {
            JSONArray()
        }
    }
}
