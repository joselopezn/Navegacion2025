package edu.ulsa.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.ulsa.navegacion.Routes.Form
import edu.ulsa.navegacion.ui.theme.NavegacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacionTheme {
                Surface (modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background) {
                    AppNav()
                }
            }
        }
    }
}

/* Rutas de navegación */
object Routes {
    const val Form = "form"
    const val Greeting = "greeting"

    // Argumentos
    const val GreetingRoute = "$Greeting/{firstName}/{lastName}"
}


@Composable
fun AppNav() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Form) {
        composable(Form) {

        }

    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NameFormScreen(
    onNext: (String, String) -> Unit
) {
    val focusManager = LocalFocusManager.current

    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }

    val isValid = firstName.isNotBlank() && lastName.isNotBlank()

    Scaffold( topBar =  {
        TopAppBar(title = { Text("Datos del usuario") } )
    })
    {
        padding ->
        Column(
            modifier =
                Modifier.padding(padding)
                    .padding(20.dp)
                    .fillMaxSize(),
            verticalArrangement =
                Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {

            OutlinedTextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = "Nombre",
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done,
                    capitalization = KeyboardCapitalization.Words

                )

            )

        }
    }
}

