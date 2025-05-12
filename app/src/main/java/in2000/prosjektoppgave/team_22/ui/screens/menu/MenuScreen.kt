package in2000.prosjektoppgave.team_22.ui.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.FormatListNumbered
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.SolarPower
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.DarkModeItem
import in2000.prosjektoppgave.team_22.ui.screens.menu.components.SettingsItem
import in2000.prosjektoppgave.team_22.viewModel.MenuScreenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen (navController: NavController) {
    val viewModel: MenuScreenViewModel = hiltViewModel()

    //State for UI - used for switch
    val isDarkMode by viewModel.isDarkTheme.collectAsState()

    //The whole screen itself
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primary),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

            //Top bar - "Innstillinger"
            LargeTopAppBar(
                title = {
                    Box (
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ){
                        Text(
                            text = "Informasjon",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                },
                navigationIcon = {
                    null
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )

            Spacer(modifier = Modifier.height(16.dp))

            //Column with each setting.
            LazyColumn(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth()
            ) {

                item { SettingsItem(
                    Icons.Outlined.Info, "Strømstøtte",
                    onClick = { navController.navigate("ElectricitySubsidyScreen")}
                    )
                }

                item { MenuDivider() }

                item { SettingsItem(
                    Icons.Outlined.SolarPower, "Solceller",
                    onClick = { navController.navigate("SolarPanelInfoScreen")}
                    )
                }

                item { MenuDivider() }

                item { SettingsItem(
                    Icons.Outlined.Calculate, "Utregningen",
                    onClick = {navController.navigate("CalculationInfoScreen")}
                    )
                }

                item { MenuDivider() }

                item { SettingsItem(
                    Icons.Outlined.Info, "Om oss",
                    onClick = { navController.navigate("AboutUsScreen")}
                    )
                }
                item { MenuDivider() }

                item { SettingsItem(
                    Icons.Outlined.FormatListNumbered, "Onboarding",
                    onClick = {navController.navigate("OnBoardingScreen")}
                    )
                }
                item { MenuDivider() }

                item { DarkModeItem(isDarkMode, onDarkModeToggle = { viewModel.toggleDarkMode() }) }
            }
        }
    }


@Composable
fun MenuDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 4.dp),
        thickness = 0.5.dp,
        color = MaterialTheme.colorScheme.onBackground
    )
}


