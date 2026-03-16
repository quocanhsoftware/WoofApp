package com.quocanh.woofapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.quocanh.woofapp.ui.theme.WoofAppTheme
import com.quocanh.woofapp.data.Dog
import com.quocanh.woofapp.data.DogsData


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            WoofAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column {
                        WoofTopBar()
                        DogList(DogsData.dogs)
                    }
                }
            }
        }
    }
}
@Composable
fun DogList(dogs: List<Dog>) {
    LazyColumn {
        items(dogs) { dog ->
            DogItem(dog)
        }
    }
}
@Composable
fun WoofTopBar(){
    Row (
        modifier = Modifier.
        padding(36.dp).
        fillMaxWidth() ,
        horizontalArrangement = Arrangement.Center,

    ){
        Image(
            painter = painterResource(R.drawable.woof),
            contentDescription = "image woof",
            modifier = Modifier.width(32.dp)
        )
        Text(
            text = "Woof",
            style = MaterialTheme.typography.headlineMedium
        )

    }
}

@Composable
fun DogItem(dog: Dog) {
    Row(
        modifier = Modifier.padding(8.dp)
    ) {
        Image(
            painter = painterResource(dog.imageResourceID),
            contentDescription = dog.name,
            modifier = Modifier.size(64.dp).clip(MaterialTheme.shapes.small)
        )

        Column(
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text(text = dog.name)
            Text(
                text = "${dog.age} years old",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}