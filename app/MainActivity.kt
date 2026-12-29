package com.tvlauncher.iptv

import android.os.Bundle
import android.view.KeyEvent
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TvLauncherApp()
        }
    }

    // Mapeamento dos botões coloridos do controle remoto
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        return when (keyCode) {
            KeyEvent.KEYCODE_PROG_RED -> {
                Toast.makeText(this, "TV Guide / EPG", Toast.LENGTH_SHORT).show()
                true
            }
            KeyEvent.KEYCODE_PROG_GREEN -> {
                Toast.makeText(this, "Opções de Áudio", Toast.LENGTH_SHORT).show()
                true
            }
            KeyEvent.KEYCODE_PROG_YELLOW -> {
                Toast.makeText(this, "Favoritar Canal", Toast.LENGTH_SHORT).show()
                true
            }
            KeyEvent.KEYCODE_PROG_BLUE -> {
                Toast.makeText(this, "Legendas / CC", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onKeyDown(keyCode, event)
        }
    }
}

@Composable
fun TvLauncherApp() {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0F14))
            .padding(24.dp)
    ) {
        // Coluna esquerda: Categorias e Lista Numerada
        Column(modifier = Modifier.weight(0.35f).fillMaxHeight()) {
            Text("Categorias & Canais", color = Color.White, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Text("001 • Cinemax HD", color = Color(0xFFCCCCCC), fontSize = 16.sp)
            Text("002 • Canal Sony", color = Color(0xFFCCCCCC), fontSize = 16.sp)
        }

        // Lado direito: Player Fixo + Mini-EPG abaixo
        Column(modifier = Modifier.weight(0.65f).fillMaxHeight()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.7f)
                    .background(Color.Black)
            ) {
                Text("Player Fixo (Media3 ExoPlayer)", color = Color.Gray, modifier = Modifier.padding(16.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Column(modifier = Modifier.weight(0.3f)) {
                Text("Agora: Programação ao Vivo", color = Color.White, fontSize = 18.sp)
                Text("A seguir: Próximo Programa • Sinopse", color = Color(0xFFAAAAAA), fontSize = 14.sp)
            }
        }
    }
}
