package cu.core.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CoreAdvisorApp() }
    }
}

private data class ChatMessage(val text: String, val fromUser: Boolean)

private val interviewQuestions = listOf(
    "¿Qué actividad económica deseas desarrollar? Describe los productos o servicios que ofrecerá el negocio.",
    "¿En qué provincia y municipio de Cuba se establecerá la empresa?",
    "¿La Mipyme tendrá un solo socio o varios? Si son varios, indica cuántos.",
    "¿Cuántas personas estimas contratar inicialmente?",
    "¿La empresa está en fase de idea, ya tiene local, o está realizando trámites?"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CoreAdvisorApp() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                "Hola. Soy el Asesor Jurídico de Core. Puedo acompañarte en la preparación de tu proyecto de Mipyme privada en Cuba. Comenzaremos recopilando la información necesaria, paso a paso.",
                false
            ),
            ChatMessage(
                "Esta versión Android inicial permite probar la conversación y la entrevista. La consulta automática de legislación y la generación jurídica verificada se conectarán en una siguiente etapa.",
                false
            ),
            ChatMessage(interviewQuestions.first(), false)
        )
    }
    var input by remember { mutableStateOf("") }
    var questionIndex by remember { mutableStateOf(0) }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = {
                    Column {
                        Text("CORE")
                        Text("Asesor Jurídico · Cuba", style = MaterialTheme.typography.labelMedium)
                    }
                })
            },
            bottomBar = {
                Surface(shadowElevation = 8.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = input,
                            onValueChange = { input = it },
                            modifier = Modifier.weight(1f),
                            placeholder = { Text("Escribe tu respuesta…") },
                            maxLines = 4
                        )
                        Button(
                            enabled = input.isNotBlank(),
                            onClick = {
                                val answer = input.trim()
                                messages.add(ChatMessage(answer, true))
                                input = ""
                                if (questionIndex < interviewQuestions.lastIndex) {
                                    questionIndex += 1
                                    messages.add(ChatMessage(interviewQuestions[questionIndex], false))
                                } else {
                                    messages.add(
                                        ChatMessage(
                                            "Gracias. Has completado esta entrevista inicial. En la versión conectada, Core utilizará estos datos para contrastar las actividades con las normas aplicables y preparar tu expediente. Por ahora, esta compilación no realiza todavía ese análisis jurídico automático.",
                                            false
                                        )
                                    )
                                }
                            }
                        ) { Text("Enviar") }
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).background(Color(0xFFF5F7FA))
            ) {
                Surface(color = Color(0xFFFFF3CD), modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "Versión de prueba: las respuestas aún no se contrastan automáticamente con la legislación.",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF624B00)
                    )
                }
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth().padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { message ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start
                        ) {
                            Surface(
                                color = if (message.fromUser) Color(0xFFDCEBFF) else Color.White,
                                shape = RoundedCornerShape(16.dp),
                                shadowElevation = 1.dp,
                                modifier = Modifier.fillMaxWidth(0.88f)
                            ) {
                                Text(message.text, modifier = Modifier.padding(14.dp))
                            }
                        }
                    }
                    item { Spacer(Modifier.height(4.dp)) }
                }
            }
        }
    }
}
