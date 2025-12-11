package com.sregfenterprises.corruptchairman.ui.mainscreen.clubactivities.leaguetables

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sregfenterprises.corruptchairman.data.ClubRepository
import kotlinx.coroutines.flow.collectLatest

@Composable
fun LeagueSelectionScreen(
    clubRepository: ClubRepository,
    onLeagueSelected: (String) -> Unit,
    onBack: () -> Unit
) {
    var page by remember { mutableStateOf(1) }
    var allCountryLeagues by remember { mutableStateOf<List<String>>(emptyList()) }

    // UPDATED continental leagues list with alphabetical sorting
    val continentalLeagues = listOf(
        "Asian Super League",
        "CAF Super League",
        "CONMEBOL Super League",
        "European Super League",
        "North American Super League",
        "Oceania Super League"
    ).sorted()

    // Load all remaining leagues from the DB
    LaunchedEffect(Unit) {
        clubRepository.getAllClubs().collectLatest { clubs ->
            allCountryLeagues = clubs.map { it.league }
                .distinct()
                .filter { league ->
                    league !in continentalLeagues &&
                            league != "World Super League"
                }
                .sorted()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Select a League",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // PAGE CONTENT
        when (page) {

            // PAGE 1 — WORLD SUPER LEAGUE
            1 -> {
                Text("World Super League", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = { onLeagueSelected("World Super League") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("World Super League")
                }
            }

            // PAGE 2 — CONTINENTAL LEAGUES
            2 -> {
                Text("Continental Leagues", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(16.dp))

                continentalLeagues.forEach { league ->
                    Button(
                        onClick = { onLeagueSelected(league) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Text(league)
                    }
                }
            }

            // PAGE 3 — ALL REMAINING COUNTRY LEAGUES
            3 -> {
                Text("Country Leagues", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(16.dp))

                allCountryLeagues.forEach { league ->
                    Button(
                        onClick = { onLeagueSelected(league) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Text(league)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // PAGE NAVIGATION
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (page > 1) {
                Button(onClick = { page-- }) {
                    Text("Previous")
                }
            } else {
                Spacer(modifier = Modifier.width(1.dp))
            }

            if (page < 3) {
                Button(onClick = { page++ }) {
                    Text("Next")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
