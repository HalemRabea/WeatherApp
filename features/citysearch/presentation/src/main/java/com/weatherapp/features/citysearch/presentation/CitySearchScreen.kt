package com.weatherapp.features.citysearch.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.weatherapp.core.common.ApiState
import com.weatherapp.core.designsystem.component.LoadingState
import com.weatherapp.core.model.City

@Composable
fun CitySearchRoute(
    onCitySelected: (City) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CitySearchViewModel = hiltViewModel(),
) {
    val query by viewModel.query.collectAsState()
    val state by viewModel.state.collectAsState()

    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = query,
                onValueChange = viewModel::onQueryChange,
                label = { Text("Search for a city") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                singleLine = true,
            )

            when (val current = state) {
                is ApiState.Loading -> LoadingState()
                is ApiState.Success -> CityResultsList(current.data, onCitySelected)
                is ApiState.Failure -> Text(
                    text = "Couldn't search right now.",
                    modifier = Modifier.padding(16.dp),
                )
                is ApiState.Idle -> Unit
            }
        }
    }
}

@Composable
private fun CityResultsList(cities: List<City>, onCitySelected: (City) -> Unit) {
    LazyColumn {
        items(cities, key = { it.id }) { city ->
            ListItem(
                headlineContent = { Text(city.name) },
                supportingContent = {
                    val region = listOfNotNull(city.admin1, city.country).joinToString(", ")
                    Text(region, style = MaterialTheme.typography.bodyMedium)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCitySelected(city) },
            )
        }
    }
}
