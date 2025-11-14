//Felipe Abrao Marino rm98805 e Humberto Gutierres rm99695
package br.com.fiap.gs2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import br.com.fiap.gs2.ui.theme.Gs2Theme

sealed class Screen {
    data object Login : Screen()
    data object Menu : Screen()
    data object Imc : Screen()
    data object Equipe : Screen()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Gs2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Gs2App()
                }
            }
        }
    }
}

@Composable
fun Gs2App() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }
    when (currentScreen) {
        is Screen.Login -> LoginScreen(
            onLoginSuccess = { currentScreen = Screen.Menu }
        )
        is Screen.Menu -> MenuScreen(
            onNavigateToImc = { currentScreen = Screen.Imc },
            onNavigateToEquipe = { currentScreen = Screen.Equipe },
            onBackToLogin = { currentScreen = Screen.Login }
        )
        is Screen.Imc -> ImcScreen(
            onBackToMenu = { currentScreen = Screen.Menu }
        )
        is Screen.Equipe -> EquipeScreen(
            onBackToMenu = { currentScreen = Screen.Menu }
        )
    }
}

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {
    var user by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = user,
            onValueChange = {
                user = it
                errorMessage = ""
            },
            label = { Text("Usuário") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                errorMessage = ""
            },
            label = { Text("Senha") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Button(
            onClick = {
                if (user == "admin" && password == "123456") {
                    errorMessage = ""
                    onLoginSuccess()
                } else {
                    errorMessage = "Usuário inválido"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }
    }
}

@Composable
fun MenuScreen(
    onNavigateToImc: () -> Unit,
    onNavigateToEquipe: () -> Unit,
    onBackToLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Menu",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Button(
            onClick = onNavigateToImc,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Text("Cálculo de IMC")
        }

        Button(
            onClick = onNavigateToEquipe,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Text("Equipe")
        }

        OutlinedButton(
            onClick = onBackToLogin,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Voltar para o Login")
        }
    }
}

@Composable
fun ImcScreen(
    onBackToMenu: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Cálculo de IMC",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Seu nome") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        )

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        )

        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )
        }

        Button(
            onClick = {
                val pesoDouble = peso.replace(",", ".").toDoubleOrNull()
                val alturaDouble = altura.replace(",", ".").toDoubleOrNull()

                if (pesoDouble != null && alturaDouble != null && alturaDouble > 0.0) {
                    val imc = pesoDouble / (alturaDouble * alturaDouble)
                    val imcFormatado = String.format("%.2f", imc)
                    val nomeExibicao = if (nome.isNotBlank()) nome else "Usuário"
                    resultado = "$nomeExibicao, seu IMC é $imcFormatado"
                } else {
                    resultado = "Preencha peso e altura corretamente"
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        ) {
            Text("Calcular IMC")
        }

        OutlinedButton(
            onClick = onBackToMenu,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Voltar ao Menu")
        }
    }
}

@Composable
fun EquipeScreen(
    onBackToMenu: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Equipe",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text("Felipe Marino", fontSize = 18.sp, modifier = Modifier.padding(bottom = 4.dp))
        Text("Humberto Gutierres", fontSize = 18.sp, modifier = Modifier.padding(bottom = 16.dp))

        OutlinedButton(
            onClick = onBackToMenu,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Voltar ao Menu")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    Gs2Theme {
        LoginScreen(onLoginSuccess = {})
    }
}
