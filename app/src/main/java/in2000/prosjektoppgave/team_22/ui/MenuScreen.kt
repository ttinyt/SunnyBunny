package in2000.prosjektoppgave.team_22.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForwardIos
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.outlined.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.ui.theme.Team_22Theme
import in2000.prosjektoppgave.team_22.ui.test.IkonRad

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen (navController: NavController) {

    //Er dette korrekt bruk av Hilt?
    //val viewModel: MenuScreenViewModel = hiltViewModel()

    //Used for switch
    var isDarkMode: Boolean by remember { mutableStateOf(false) }

    //The whole screen itself
    Team_22Theme (darkTheme = isDarkMode) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            //Top bar - "Innstillinger"
            LargeTopAppBar(
                title = {
                    Text(
                        text = "Innstillinger",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                },

                navigationIcon = {
                    IconButton(onClick = {/* Gå tilbake funksjon? */ }) {
                        Icon(
                            imageVector = Icons.Outlined.ArrowBackIosNew,
                            contentDescription = "Arrow Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )

            //Column with each setting.
            LazyColumn() {

                item { SettingsCategory(title = "GENERELLE INNSTILLINGER") }
                item { DarkModeItem(isDarkMode, onDarkModeToggle = { isDarkMode = it }) }

                item { SettingsCategory(title = "INFORMASJON") }
                item { SettingsItem(
                    Icons.Outlined.Bolt, "Om strømstøtten",
                    onClick = { navController.navigate("ElectricitySubsidyScreen")}
                    ) }
                item { SettingsItem(
                    Icons.Outlined.Info, "Om oss",
                    onClick = { navController.navigate("AboutUsScreen")}
                ) }
            }

            Spacer(modifier = Modifier.weight(1f))

            IkonRad()
        }
    }
}

@Composable
fun SettingsCategory(title: String) {
    Text(
        text = title,
        fontSize = 14.sp,
        color = Color.Gray,
        modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 4.dp)
    )
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    text: String,
    iconColor: Color = MaterialTheme.colorScheme.tertiary,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
    onClick: () -> Unit
    )
    {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = text,
            tint = iconColor,
            modifier = Modifier.size(35.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = text,
            fontSize = 20.sp,
            modifier = Modifier.weight(1f),
            color = textColor
        )

        Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowForwardIos,
            contentDescription = "Arrow", tint = Color.Gray,
        )
    }
    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
}

@Composable
fun DarkModeItem(
    isDarkMode: Boolean,
    onDarkModeToggle: (Boolean) -> Unit,
    textColor: Color = MaterialTheme.colorScheme.onBackground,
    iconColor: Color = MaterialTheme.colorScheme.tertiary)

    {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(
            imageVector = if (isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode,
            contentDescription = "Dark Mode Icon",
            tint = iconColor,
            modifier = Modifier.size(35.dp)
        )
        Spacer(modifier = Modifier.weight(0.85f))

        Text(
            text = "Dark Mode",
            color = textColor,
            fontSize = 20.sp,
            modifier = Modifier.weight(0.72f))

        Switch(
            checked = isDarkMode,
            onCheckedChange = onDarkModeToggle,
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colorScheme.tertiary,
                checkedTrackColor = MaterialTheme.colorScheme.secondary,
                uncheckedThumbColor = MaterialTheme.colorScheme.tertiary,
                uncheckedTrackColor = MaterialTheme.colorScheme.secondary
            )
        )
    }
}

/*
@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    Team_22Theme {
        MenuScreen()
    }
}

 */