package id.ac.itera.laporkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json

const val GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"
const val GEMINI_MODEL = "gemini-2.5-flash"
const val URL_GEMINI = "$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent"

fun susunPrompt(deskripsi: String) = buildString {
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang.")
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti")
    appendLine("kategori Listrik, gedung GKU 2, urgensi Rendah.")
    append("Deskripsi pelapor: $deskripsi")
}

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {
    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(isi: String): Result<SaranLaporan> = try {
        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(isi)))
        }.body()
        val teks = jawab.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")
        Result.success(json.decodeFromString<SaranLaporan>(teks))
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}
