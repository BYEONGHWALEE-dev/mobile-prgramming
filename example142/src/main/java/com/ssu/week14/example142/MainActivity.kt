package com.ssu.week14.example142

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import okhttp3.Call
import okhttp3.Callback
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val client = OkHttpClient()
    private val apiKey = BuildConfig.OPENWEATHER_API_KEY   //local.properties의 OPENWEATHER_API_KEY
    private val city = "Seoul"
    lateinit var textViewWeather: TextView
    lateinit var buttonFetch : Button
    lateinit var editTextCity : EditText
    lateinit var imageViewWeatherIcon : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        buttonFetch = findViewById(R.id.buttonFetch)
        textViewWeather= findViewById(R.id.textViewWeather)
        editTextCity= findViewById(R.id.editTextCity)
        imageViewWeatherIcon = findViewById(R.id.imageViewWeatherIcon)
        //버튼 클릭 시 날씨 정보를 요청
        buttonFetch.setOnClickListener {
            val city = editTextCity.text.toString().trim()
            if (apiKey.isEmpty()) {
                Toast.makeText(this, "local.properties에 OPENWEATHER_API_KEY를 넣으세요", Toast.LENGTH_LONG).show()
            } else if (city.isNotEmpty()) {
                fetchWeather(city)
            } else {
                textViewWeather.text = "도시 이름을 입력하세요."
            }
        }
    }
    //날씨 정보를 API에서 가져오기
    private fun fetchWeather(city: String) {
        //OpenWeatherMap API의 URL 구성
        //도시 이름에 &·# 같은 문자가 있어도 쿼리가 깨지지 않도록 파라미터 단위로 인코딩한다
        val url = "https://api.openweathermap.org/data/2.5/weather".toHttpUrl().newBuilder()
            .addQueryParameter("q", city)
            .addQueryParameter("appid", apiKey)
            .addQueryParameter("units", "metric")
            .build()
        val request = Request.Builder().url(url).build()        //HTTP 요청 객체 생성
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    textViewWeather.text = "날씨 정보를 가져오는 데 실패했습니다."
                }
            }
            override fun onResponse(call: Call, response: Response) {
                //use로 응답을 닫고, 예상과 다른 JSON이 와도 OkHttp 스레드에서 앱이 죽지 않게 한다
                response.use {
                    if (!response.isSuccessful) {
                        //401은 도시가 아니라 키 문제라서 따로 알려 준다(새 키는 활성화까지 시간이 걸림)
                        val message = if (response.code == 401) "API 키가 유효하지 않습니다. 키를 확인하세요."
                        else "도시 정보를 찾을 수 없습니다."
                        runOnUiThread {
                            textViewWeather.text = message
                            imageViewWeatherIcon.setImageDrawable(null)
                        }
                        return
                    }
                    //응답 데이터가 성공적이면 JSON 파싱
                    try {
                        val json = JSONObject(response.body?.string() ?: "")
                        val temp = json.getJSONObject("main").getDouble("temp")
                        val weather = json.getJSONArray("weather").getJSONObject(0)
                        val description = weather.getString("description")
                        val iconCode = weather.getString("icon")
                        val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
                        val currentTime = SimpleDateFormat(
                            "yyyy-MM-dd HH:mm",
                            Locale.getDefault()
                        ).format(Date())
                        runOnUiThread {
                            //응답 전에 화면을 닫았으면 Glide가 파괴된 액티비티로 로드하다 예외를 던진다
                            if (isDestroyed) return@runOnUiThread
                            textViewWeather.text = """
                                $city 현재 온도: $temp°C
                                날씨: $description
                                조회 시각: $currentTime
                                """.trimIndent()
                            Glide.with(this@MainActivity)
                                .load(iconUrl)
                                .into(imageViewWeatherIcon)
                        }
                    } catch (e: JSONException) {
                        runOnUiThread {
                            textViewWeather.text = "날씨 응답을 해석하지 못했습니다: ${e.message}"
                            imageViewWeatherIcon.setImageDrawable(null)
                        }
                    }
                }
            }
        })
    }
}
