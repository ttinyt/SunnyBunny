package in2000.prosjektoppgave.team_22.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowBackIos
import androidx.compose.material.icons.automirrored.outlined.ArrowForwardIos
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import in2000.prosjektoppgave.team_22.ui.theme.Tertiary
import in2000.prosjektoppgave.team_22.ui.theme.customFontFamily
import in2000.prosjektoppgave.team_22.ui.theme.BorderColor

@Composable
fun AltUserInputForCalculation(address: String, latitude: Double, longitude: Double, onCalculateClicked: (Double, Double, Double) -> Unit) {
    var roofName by remember { mutableStateOf("")}
    var area by remember { mutableStateOf("") }
    var angle by remember { mutableStateOf("") }
    var direction by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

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
                .background(color = Color(0xFFFFFFFF), shape = RoundedCornerShape(size = 28.dp))
                .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(28.dp))
                .padding(start = 20.dp, top = 26.dp, end = 20.dp, bottom = 19.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),// * scaleFactor).dp),
            horizontalAlignment = Alignment.CenterHorizontally
            ) {

            // Row for back-icon and close-icon
            Row {
                IconButton(onClick = { /* Handle back action */ }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "BackArrow", tint = Color.Black,
                    )
                }
                Spacer(Modifier.weight(1f)) // For proper spacing
                IconButton(onClick = { /* Handle close action */ }) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close", tint = Color.Black,
                    )
                }
            }

            // Row for editing roof name
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextField(
                    value = roofName,
                    onValueChange = { roofName = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Navn på tak") },
                    textStyle = LocalTextStyle.current.copy(fontSize = 6.sp)
                )
                IconButton(onClick = { /* Handle icon click */ }) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Edit",
                        tint = Color.Black
                    )
                }
            }

            Text(
                "Takvinkel",
                fontSize = 12.sp, // Controls supporting text size
                lineHeight = 12.sp, // Keeps height fixed
                modifier = Modifier.height(30.dp) // Forces a fixed height
            )

            // Row for area of roof
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)// Sørg for at Raden fyller bredden
            ) {
                OutlinedTextField(
                    value = area,
                    onValueChange = { newArea -> area = newArea },
                    label = { Text("Areal tak", fontSize = 14.sp) },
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
                        .weight(1f)
                        .height(50.dp)
                )
                Spacer(Modifier.weight(0.2f))
                Button(
                    onClick = {
                        val angleValue = angle.toDoubleOrNull() ?: 0.0
                        val areaValue = area.toDoubleOrNull() ?: 0.0
                        val azimuthValue = direction.toDoubleOrNull() ?: 0.0
                        onCalculateClicked(areaValue, angleValue, azimuthValue)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Variables.Secondary),
                    modifier = Modifier
                        .border(width = 1.dp, color = BorderColor, shape = RoundedCornerShape(size = 4.dp))
                        .padding(top = 1.dp)
                        .height(50.dp)
                        .weight(1f)
                        .background(color = Color(0xFFFFECB3), shape = RoundedCornerShape(size = 4.dp))
                ) {
                    Text(
                        text = "Tegn inn \npå kart",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight(500),
                            color = Color(0xFF000000),
                        )
                    )
                }
            }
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
                label = { Text("Takvinkel", fontSize = 16.sp, maxLines = 1) },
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

            OutlinedTextField(
                value = direction,
                onValueChange = { newDirection -> direction = newDirection },
                label = { Text("Retning", fontSize = 16.sp) },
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
                modifier = Modifier.height(30.dp) // Forces a fixed height
            )

            Spacer(modifier = Modifier.weight(1f))

        }
    }
}

@Preview
@Composable
fun AltUserInputForCalculationPreview() {
    AltUserInputForCalculation(
        address = "Knud Graahs Gate 5",
        latitude = 0.0,
        longitude = 0.0,
        onCalculateClicked = { _, _, _ -> })
}

