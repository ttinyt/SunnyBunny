package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary
import in2000.prosjektoppgave.team_22.ui.theme.customFontFamily

@Composable
fun UserInputForCalculation(
    address: String,
    latitude: Double,
    longitude: Double,
    onCalculateClicked: (Double, Double, Double) -> Unit
) {
    var area by remember { mutableStateOf("") }
    var angle by remember { mutableStateOf("") }
    var direction by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    Box(
        Modifier
            .fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Row(
            modifier = Modifier
                .padding(start = 28.dp, end = 28.dp)
                .width(311.dp)
                .height(515.dp)
                .background(color = Color(0xE5FFFFFF), shape = RoundedCornerShape(size = 28.dp))
        ) {

            Column(
                modifier = Modifier
                    .padding(top = 26.dp, start = 40.dp, end = 40.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier
                        .padding(bottom = 4.dp)
                        .fillMaxWidth(),
                    text = address,
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontFamily = customFontFamily,
                        fontWeight = FontWeight.Normal,
                        color = Color.Black
                    )
                )
                OutlinedTextField(
                    value = area,
                    onValueChange = { newArea -> area = newArea },
                    label = { Text("Areal takoverflate") },
                    supportingText = { Text("Hvor mange kvm er flaten panelene skal installeres på?") },
                    keyboardOptions = KeyboardOptions(imeAction = androidx.compose.ui.text.input.ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Tertiary,
                        unfocusedIndicatorColor = Tertiary
                    ),
                    shape = RoundedCornerShape(size = 4.dp),
                    modifier = Modifier
                        .width(210.dp)
                        .padding(top = 4.dp, bottom = 4.dp)
                )
                OutlinedTextField(
                    value = angle,
                    onValueChange = { newAngle -> angle = newAngle },
                    label = { Text("Takvinkel") },
                    supportingText = { Text("Hvordan mange grader heller taket?") },
                    keyboardOptions = KeyboardOptions(imeAction = androidx.compose.ui.text.input.ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Tertiary,
                        unfocusedIndicatorColor = Tertiary
                    ),
                    shape = RoundedCornerShape(size = 4.dp),
                    modifier = Modifier
                        .width(210.dp)
                        .padding(top = 4.dp, bottom = 4.dp)
                )
                OutlinedTextField(
                    value = direction,
                    onValueChange = { newDirection -> direction = newDirection },
                    label = { Text("Retning") },
                    supportingText = { Text("Hvilken retning peker taket? ") },
                    keyboardOptions = KeyboardOptions(imeAction = androidx.compose.ui.text.input.ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Tertiary,
                        unfocusedIndicatorColor = Tertiary
                    ),
                    shape = RoundedCornerShape(size = 4.dp),
                    modifier = Modifier
                        .width(210.dp)
                        .height(88.dp)
                        .padding(bottom = 4.dp)
                )

                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        val angleValue = angle.toDoubleOrNull() ?: 0.0
                        val areaValue = area.toDoubleOrNull() ?: 0.0
                        val azimuthValue = direction.toDoubleOrNull() ?: 0.0
                        onCalculateClicked(areaValue, angleValue, azimuthValue)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                    modifier = Modifier
                        .padding(19.dp)
                        .border(
                            width = 1.dp,
                            color = Color(0xFF000000),
                            shape = RoundedCornerShape(size = 100.dp)
                        )
                        .padding(0.5.dp)
                        .width(93.dp)
                        .height(40.dp)
                ) {
                    Text(
                        text = "Beregn",
                        style = TextStyle(
                            fontSize = Variables.LabelLargeSize,
                            lineHeight = Variables.LabelLargeLineHeight,
                            fontWeight = FontWeight(500),
                            color = Color(0xFF000000),
                            textAlign = TextAlign.Center,
                            letterSpacing = Variables.LabelLargeTracking,
                        )
                    )
                }
            }
        }
    }
}