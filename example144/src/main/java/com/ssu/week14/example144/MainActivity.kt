package com.ssu.week14.example144

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private val client = OkHttpClient() //OkHttp 클라이언트 객체 생성
    //Spring Boot 서버: local.properties의 GAME_SERVER_URL, 없으면 에뮬레이터에서 본 PC 주소(10.0.2.2)
    private val baseUrl = BuildConfig.GAME_SERVER_URL

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val etNumber = findViewById<EditText>(R.id.etNumber)
        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        //게임 시작 요청
        btnStart.setOnClickListener {
            //서버의 /game/start 엔드포인트 호출(GET 방식)
            val request = Request.Builder()
                .url(baseUrl + "start")
                .get()
                .build()
            //서버에 비동기 요청
            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    runOnUiThread {
                        tvStatus.text = "서버 연결 실패!"
                    }
                }
                override fun onResponse(call: Call, response: Response) {
                    val msg = response.body?.string()
                    runOnUiThread {
                        tvStatus.text = msg
                    }
                }
            })
        }
        //사용자가 입력한 숫자를 서버에 전송
        btnGuess.setOnClickListener {
            val numberText = etNumber.text.toString()
            //입력값 검증
            if (numberText.isEmpty()) {
                Toast.makeText(this, "숫자를 입력하세요!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            //서버의 /game/guess 엔드포인트 호출(쿼리 파라미터로 숫자 전달)
            val request = Request.Builder()
                .url(baseUrl + "guess?number=$numberText")
                .get()
                .build()
            //서버에 비동기 요청
            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    runOnUiThread {
                        tvStatus.text = "서버 연결 실패!"
                    }
                }
                override fun onResponse(call: Call, response: Response) {
                    val json = response.use { it.body?.string() }.orEmpty()
                    //int 범위를 넘는 숫자 등은 서버가 400과 message 없는 오류 JSON을 보내므로 먼저 걸러 낸다
                    if (!response.isSuccessful) {
                        runOnUiThread {
                            tvStatus.text = "요청 오류 (HTTP ${response.code}): 1~100 사이 숫자를 입력하세요."
                        }
                        return
                    }
                    try {
                        val obj = JSONObject(json)
                        //JSON 데이터 추출
                        val msg = obj.getString("message")
                        val attempts = obj.getInt("attempts")
                        val correct = obj.getBoolean("correct")
                        //UI 업데이트(메인 스레드)
                        runOnUiThread {
                            tvStatus.text = "결과: $msg (${attempts}회 시도)"
                            if (correct) { Toast.makeText(this@MainActivity, "정답입니다!",
                                Toast.LENGTH_LONG).show()
                            }
                        }
                    } catch (e: JSONException) {
                        runOnUiThread {
                            tvStatus.text = "서버 응답 오류: $json"
                        }
                    }
                }
            })
        }
    }
}
