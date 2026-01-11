package com.example.superheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.superheroes.data.AllHeroes
import com.example.superheroes.model.Hero
import com.example.superheroes.ui.theme.SuperHeroesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperHeroesTheme(){
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SuperHeroesApp(
                        AllHeroes.allHeroes,
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun SuperHeroesApp(heroeslist: List<Hero>, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = { AppBar() }
    ){it->
        LazyColumn(contentPadding = it) {
            items(heroeslist){hero->
                HeroItems(
                    hero,
                    modifier = modifier
                        .padding(dimensionResource(R.dimen.padding_small))
                        .clip(MaterialTheme.shapes.medium)
                )
            }
        }
    }


}

@Composable
fun HeroItems(hero: Hero, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row(modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)) {
            HeroDec(hero.nameRes, hero.descriptionRes, modifier = modifier.weight(1f))
            Spacer(modifier.size(16.dp))
            HeroIcon(hero.imageRes)
        }
    }


}

@Composable
fun HeroIcon(@DrawableRes heroIcon: Int, modifier: Modifier = Modifier) {
    Box {
        Image(
            painter = painterResource(heroIcon),
            contentDescription = null,
            modifier = modifier
                .size(90.dp)
                .padding(dimensionResource(R.dimen.padding_small))
                .clip(MaterialTheme.shapes.small),
            contentScale = ContentScale.Crop

        )
    }
}

@Composable
fun HeroDec(@StringRes heroName: Int, @StringRes heroDes: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(heroName),
            style = MaterialTheme.typography.displayMedium,
            maxLines = 2,
            softWrap = true
        )
        Text(
            text = stringResource(heroDes),
            style = MaterialTheme.typography.bodyLarge,
            softWrap = true,
            maxLines = 3
        )
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(modifier: Modifier = Modifier){
    CenterAlignedTopAppBar(
        title = {
            Card(modifier = modifier.fillMaxWidth(0.8f)){
                Text(
                    text = "Superheroes",
                    style = MaterialTheme.typography.displayLarge,
                    modifier = modifier.align(alignment = Alignment.CenterHorizontally)

                )
            }
        }
    )

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SuperHeroesTheme(darkTheme = true){
        SuperHeroesApp(AllHeroes.allHeroes,modifier = Modifier)
    }
}