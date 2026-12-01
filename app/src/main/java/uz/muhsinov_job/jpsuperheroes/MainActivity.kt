package uz.muhsinov_job.jpsuperheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import uz.muhsinov_job.jpsuperheroes.ui.theme.JpSuperheroesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JpSuperheroesTheme {
            HeroesApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroesTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Box(contentAlignment = Alignment.Center) {
                Text(text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge
                    )
            }
        }
    )
}

@Composable
fun HeroesApp(modifier: Modifier = Modifier) {
    Scaffold(topBar = {HeroesTopAppBar()}) { innerPadding ->
        val heroesScreen = HeroesScreen()
        heroesScreen.HeroesList(modifier = modifier.padding(innerPadding))
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JpSuperheroesTheme {
        val heroesScreen = HeroesScreen()
        heroesScreen.HeroesList()
    }
}