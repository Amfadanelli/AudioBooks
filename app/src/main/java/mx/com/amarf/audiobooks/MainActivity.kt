package mx.com.amarf.audiobooks

import android.media.MediaPlayer
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.view.View
import android.widget.MediaController
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.net.toUri
import mx.com.amarf.audiobooks.entities.Book
import mx.com.amarf.audiobooks.screens.MainScreen
import mx.com.amarf.audiobooks.screens.TopBarSettingsScreen
import mx.com.amarf.audiobooks.ui.theme.AudioBooksTheme

private const val MEDIA_PLAYER_POSITION = "mp_position"

/**
 * Actividad principal de la aplicación
 * @property books [List<Book>] Lista de libros
 * @property mediaPlayer [MediaPlayer?] Reproductor de audio
 * @property mediaController [MediaController?] Controlador de audio
 */
class MainActivity : ComponentActivity(), MediaPlayer.OnPreparedListener,
    MediaController.MediaPlayerControl {
    private lateinit var books: List<Book>
    private var mediaPlayer: MediaPlayer? = null
    private var mediaController: MediaController? = null

    /**
     * Se crea la actividad
     * @param savedInstanceState [Bundle?] Estado de la actividad
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Iniciar las propiedades
        books = (application as MainApplication).books
        mediaPlayer = MediaPlayer()
        mediaController = MediaController(this)

        setContent {
            AudioBooksTheme {
                Scaffold(
                    topBar = { TopBarSettingsScreen() },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    MainScreen(
                        books = books,
                        modifier = Modifier.padding(innerPadding),
                        playMusic = { urlAudio, view -> playAudio(urlAudio, view) },
                        onTouch = { mediaController?.show() }
                    )
                }
            }
        }
    }

    /**
     * Reproducir un audio
     * @param urlAudio [String] La url del audio a reproducir
     * @param view [View] La vista donde se reproduce el audio
     */
    private fun playAudio(urlAudio: String, view: View) {
        mediaPlayer?.release()
        mediaPlayer = MediaPlayer().apply {
            setOnPreparedListener(this@MainActivity)
        }
        mediaController = MediaController(this).apply {
            setAnchorView(view)
        }
        try {
            mediaPlayer?.apply {
                setDataSource(this@MainActivity, urlAudio.toUri())
                prepareAsync()
            }
        } catch (e: Exception) {
            val tag = getString(R.string.app_name)
            val msgErr = getString(R.string.error_audio_no_play) + urlAudio
            Log.e(tag, msgErr, e)
        }
    }

    /**
     * Preparar el reproductor de audio
     * @param mp [MediaPlayer?] El reproductor de audio
     */
    override fun onPrepared(mp: MediaPlayer?) {
        mp?.start()
        mediaController?.apply {
            setMediaPlayer(this@MainActivity)
            isEnabled = true
            show()
        }
    }

    // Al iniciar la actividad se reproduce el audio
    override fun onResume() {
        mediaPlayer?.start()
        super.onResume()
    }

    // Al pausar la actividad se pausa el audio
    override fun onStop() {
        mediaPlayer?.pause()
        mediaController?.hide()
        super.onStop()
    }

    // Al destruir la actividad se libera el reproductor de audio
    override fun onDestroy() {
        try {
            mediaPlayer?.apply {
                stop()
                release()
            }
        } catch (_: Exception) {
            val tag = getString(R.string.app_name)
            val msgErr = getString(R.string.error_media_player_stop)
            Log.d(tag, msgErr)
        }
        super.onDestroy()
    }

    // Detener la reproducción del audio
    override fun canPause(): Boolean = true

    // Permitir el retroceso del audio
    override fun canSeekBackward(): Boolean = true

    // Permitir el avance del audio
    override fun canSeekForward(): Boolean = true

    // Obtener el porcentaje de llenado del audio
    override fun getBufferPercentage(): Int = 0

    // Obtener la duración del audio
    override fun getDuration(): Int = mediaPlayer?.duration ?: 0

    // True si el audio se está reproduciendo
    override fun isPlaying(): Boolean = mediaPlayer?.isPlaying ?: false

    // Obtener el ID de la sesión de audio
    override fun getAudioSessionId(): Int = 0

    // Obtener la posición actual del audio
    override fun getCurrentPosition(): Int =
        try {
            mediaPlayer?.currentPosition ?: 0
        } catch (e: Exception) {
            0
        }

    // Pausar el audio
    override fun pause() {
        mediaPlayer?.pause()
    }

    // Poner el audio en una posición específica
    override fun seekTo(pos: Int) {
        mediaPlayer?.seekTo(pos)
    }

    // Iniciar el audio
    override fun start() {
        mediaPlayer?.start()
    }

    // Guardar la posición actual del audio al salir de la aplicación
    override fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
        val pos = mediaPlayer?.currentPosition ?: 0
        outState.putInt(MEDIA_PLAYER_POSITION, pos)
    }

    // Recuperar la posición actual del audio al volver a la aplicación
    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        val pos = savedInstanceState.getInt(MEDIA_PLAYER_POSITION, 0)
        mediaPlayer?.seekTo(pos)
    }
}