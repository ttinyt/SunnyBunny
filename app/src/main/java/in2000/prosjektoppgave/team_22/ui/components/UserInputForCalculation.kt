package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary
import in2000.prosjektoppgave.team_22.ui.theme.customFontFamily
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor

@Composable
fun UserInputForCalculation(address: String, latitude: Double, longitude: Double, onCalculateClicked: (Double, Double, Double) -> Unit) {
    var area by remember { mutableStateOf("") }
    var angle by remember { mutableStateOf("") }
    var direction by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    // 🔹 Calculate scale factor based on screen width
    //val configuration = LocalConfiguration.current
    //val screenWidth = configuration.screenWidthDp.dp
    //val scaleFactor = screenWidth.value / 360f // Reference width (adjust as needed)
    val singleLine = true

    Box(
        Modifier.fillMaxSize()
            .padding(start = 35.dp, top = 150.dp, end = 35.dp, bottom = 20.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.8f)
                .background(color = MaterialTheme.colorScheme.background, shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(start = 50.dp, top = 26.dp, end = 50.dp, bottom = 19.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),// * scaleFactor).dp),
            horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    modifier = Modifier
                        .padding(bottom = 4.dp)
                        .fillMaxWidth(),
                    text = address,
                    style = TextStyle(
                        fontSize = (16.sp), //* scaleFactor).sp, // Scale font size
                        fontFamily = customFontFamily,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
                OutlinedTextField(
                    value = area,
                    onValueChange = { newArea -> area = newArea },
                    label = { Text("Areal takoverflate", fontSize = 16.sp, maxLines = 1, color = MaterialTheme.colorScheme.onBackground) },
                    //supportingText = { Text("Hvor mange kvm er flaten panelene skal installeres på?"},
                    singleLine = singleLine,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide()}),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Tertiary,
                        unfocusedIndicatorColor = Tertiary
                    ),
                    visualTransformation = VisualTransformation.None,
                    shape = RoundedCornerShape(size = 4.dp),
                    modifier = Modifier
                        .width(210.dp) // Scale width
                        //.defaultMinSize(minHeight = 25.dp) // Scale height
                        .height(IntrinsicSize.Min)
                )
                Text(
                    "Hvor mange kvm er flaten panelene skal installeres på?",
                    fontSize = 12.sp, // Controls supporting text size
                    lineHeight = 12.sp, // Keeps height fixed
                    modifier = Modifier
                        .height(30.dp) // Forces a fixed height
                        .padding(start = 10.dp, end = 10.dp)

                )
                OutlinedTextField(
                    value = angle,
                    onValueChange = { newAngle -> angle = newAngle },
                    label = { Text("Takvinkel", fontSize = 16.sp, maxLines = 1, color = MaterialTheme.colorScheme.onBackground) },
                    //supportingText = { Text("Hvordan mange grader heller taket?", fontSize = 12.sp) },
                    singleLine = singleLine,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide()}),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Tertiary,
                        unfocusedIndicatorColor = Tertiary
                    ),
                    shape = RoundedCornerShape(size = 4.dp),
                    modifier = Modifier
                        .width((210 ).dp) // Scale width
                        //.defaultMinSize(minHeight = 25.dp) // Scale height
                        .height(IntrinsicSize.Min)
                )
                Text(
                    "Hvor mange kvm er flaten panelene skal installeres på?",
                    fontSize = 12.sp, // Controls supporting text size
                    lineHeight = 12.sp, // Keeps height fixed
                    modifier = Modifier.height(30.dp), // Forces a fixed height
                    color = MaterialTheme.colorScheme.onBackground
                )
                OutlinedTextField(
                    value = direction,
                    onValueChange = { newDirection -> direction = newDirection },
                    label = { Text("Retning", fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground) },
                    //supportingText = { Text("Hvilken retning peker taket? ", fontSize = 12.sp) },
                    singleLine = singleLine,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { keyboardController?.hide()}),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Tertiary,
                        unfocusedIndicatorColor = Tertiary
                    ),
                    shape = RoundedCornerShape(size = 4.dp),
                    modifier = Modifier
                        .width((210 ).dp) // Scale width
                        //.defaultMinSize(minHeight = 25.dp) // Scale height
                        .height(IntrinsicSize.Min)
                )
                Text(
                    "Hvilken retning peker taket?",
                    fontSize = 12.sp, // Controls supporting text size
                    lineHeight = 12.sp, // Keeps height fixed
                    modifier = Modifier.height(30.dp), // Forces a fixed height
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = {
                        val angleValue = angle.toDoubleOrNull() ?: 0.0
                        val areaValue = area.toDoubleOrNull() ?: 0.0
                        val azimuthValue = direction.toDoubleOrNull() ?: 0.0
                        onCalculateClicked(areaValue, angleValue, azimuthValue)
                    },
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary),
                    modifier = Modifier
                        .padding(bottom = 19.dp)
                        .border(
                            width = 1.dp,
                            color = BorderColor,
                            shape = RoundedCornerShape(size = 100.dp)
                        )
                        .fillMaxWidth(0.9f)
                        .height(40.dp)
                ) {
                    Text(
                        text = "Beregn",
                        style = TextStyle(
                            fontSize = 16.sp,
                            lineHeight = Variables.LabelLargeLineHeight,
                            fontWeight = FontWeight(500),
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            letterSpacing = Variables.LabelLargeTracking,
                        )
                    )
                }
            }

    }
}