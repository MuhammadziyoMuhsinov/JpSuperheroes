package uz.muhsinov_job.jpsuperheroes

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import uz.muhsinov_job.jpsuperheroes.model.Hero
import uz.muhsinov_job.jpsuperheroes.model.HeroesRepository

class HeroesScreen {
    @Composable
    fun HeroItem(
        hero: Hero,
        modifier: Modifier = Modifier
    ) {
        Card(
            modifier = modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.padding_medium))
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = dimensionResource(R.dimen.padding_medium))
                ) {
                    Text(
                        text = stringResource(hero.nameRes),
                        style = MaterialTheme.typography.displayMedium,
                    )
                    Text(
                        style = MaterialTheme.typography.bodyLarge,
                        text = stringResource(hero.descriptionRes),
                    )
                }
                Box(
                    modifier = Modifier
                        .height(72.dp)
                        .width(72.dp)
                        .clip(MaterialTheme.shapes.small)
                ) {
                    Image(
                        painter = painterResource(hero.imageRes),
                        contentDescription = stringResource(hero.descriptionRes),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
    @Composable
    fun HeroesList(modifier: Modifier= Modifier){
        LazyColumn(modifier = modifier) {
            items(HeroesRepository.heroes){
                HeroItem(hero = it,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
                    )
            }
        }
    }

}