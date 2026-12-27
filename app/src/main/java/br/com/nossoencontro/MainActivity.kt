package br.com.nossoencontro

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.content.Intent
import android.net.Uri
import org.jitsi.meet.sdk.JitsiMeet
import org.jitsi.meet.sdk.JitsiMeetActivity
import org.jitsi.meet.sdk.JitsiMeetConferenceOptions
import java.net.URL

class MainActivity : Activity() {
    private val siteUrl = "https://aquamarine-amii-37.tiiny.site/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(0xFFFFF7FA.toInt())
        }

        val title = TextView(this).apply {
            text = "Nosso Encontro"
            textSize = 30f
            setTextColor(0xFF9C3568.toInt())
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Entre em uma sala para conversar por vídeo"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 24)
        }
        val roomInput = EditText(this).apply {
            hint = "Nome da sala (ex.: familia-123)"
            setSingleLine(true)
        }
        val joinButton = Button(this).apply {
            text = "Entrar na chamada"
            setOnClickListener {
                val room = roomInput.text.toString().trim()
                if (!room.matches(Regex("[A-Za-z0-9_-]{3,80}"))) {
                    Toast.makeText(this@MainActivity, "Digite um nome de sala com pelo menos 3 caracteres (letras, números, _ ou -).", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
                try {
                    val server = URL("https://meet.jit.si")
                    val defaults = JitsiMeetConferenceOptions.Builder()
                        .setServerURL(server)
                        .setRoom(room)
                        .setFeatureFlag("welcomepage.enabled", false)
                        .build()
                    JitsiMeet.setDefaultConferenceOptions(defaults)
                    JitsiMeetActivity.launch(this@MainActivity, defaults)
                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "Não foi possível abrir a chamada: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
        val siteButton = Button(this).apply {
            text = "Abrir nosso site"
            setOnClickListener { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(siteUrl))) }
        }
        val note = TextView(this).apply {
            text = "Use o mesmo nome de sala para todos. A sala é hospedada no serviço Jitsi público."
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 0)
        }

        listOf(title, subtitle, roomInput, joinButton, siteButton, note).forEach {
            layout.addView(it, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { if (it is Button) topMargin = 10 })
        }
        setContentView(layout)
    }
}
