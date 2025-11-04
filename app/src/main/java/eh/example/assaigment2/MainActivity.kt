package eh.example.assaigmant2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.compose.ui.platform.LocalConfiguration

class MainActivity : ComponentActivity() {
    private val formViewModel: FormViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF4CAF50),
                    secondary = Color(0xFF03A9F4),
                    background = Color(0xFFFFFFFF),
                    error = Color(0xFFD32F2F)
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FormScreen(viewModel = formViewModel)
                }
            }
        }
    }
}

// ---------------------------
// VIEWMODEL
// ---------------------------
class FormViewModel : ViewModel() {
    var firstName = mutableStateOf("")
    var lastName = mutableStateOf("")
    var email = mutableStateOf("")
    var fullName = mutableStateOf("")
    var errorMessage = mutableStateOf("")

    fun validateAndSubmit() {
        when {
            firstName.value.isBlank() || lastName.value.isBlank() || email.value.isBlank() -> {
                errorMessage.value = "Semua field harus diisi."
                fullName.value = ""
            }
            !email.value.contains("@") -> {
                errorMessage.value = "Email tidak valid."
                fullName.value = ""
            }
            else -> {
                errorMessage.value = ""
                fullName.value = "${firstName.value} ${lastName.value}"
            }
        }
    }
}

// ---------------------------
// UI COMPOSABLE
// ---------------------------
@Composable
fun FormScreen(viewModel: FormViewModel) {
    val firstName by viewModel.firstName
    val lastName by viewModel.lastName
    val email by viewModel.email
    val errorMessage by viewModel.errorMessage
    val fullName by viewModel.fullName

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.screenWidthDp > configuration.screenHeightDp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF81C784), Color(0xFFB3E5FC))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = if (isLandscape) 100.dp else 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // -----------------------
                    // FORM INPUT
                    // -----------------------
                    OutlinedTextField(
                        value = firstName,
                        onValueChange = { viewModel.firstName.value = it },
                        label = { Text("Nama Depan") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = lastName,
                        onValueChange = { viewModel.lastName.value = it },
                        label = { Text("Nama Belakang") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = { viewModel.email.value = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // -----------------------
                    // TOMBOL SUBMIT
                    // -----------------------
                    Button(
                        onClick = { viewModel.validateAndSubmit() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            "Submit",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // -----------------------
                    // PESAN ERROR / HASIL INPUT
                    // -----------------------
                    if (errorMessage.isNotEmpty()) {
                        Text(
                            text = errorMessage,
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    if (fullName.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Divider(thickness = 1.dp, color = Color.LightGray)
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Nama Lengkap: $fullName",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Text(
                            text = "Email: $email",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = MaterialTheme.colorScheme.secondary
                            )
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "✅ ",
                                fontSize = 18.sp
                            )
                            Text(
                                text = "Data berhasil disimpan!",
                                color = Color(0xFF388E3C),
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(50.dp))
        }
    }
}
