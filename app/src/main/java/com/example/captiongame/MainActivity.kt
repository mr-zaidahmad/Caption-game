package com.example.captiongame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.captiongame.ui.theme.CaptionGameTheme
import kotlin.random.Random

//dev

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CaptionGameTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CaptainGame()
                }
            }
        }
    }

@Composable
fun CaptainGame() {
   val treasureFound = remember { mutableStateOf(0) }


    //USE OF BY OPERATOR
    // val treasureFound by remember{ mutableStateOf(0) }
    // ye BY operator thora sa different hai =remember se or wo ye hai ke es mai value direct
    //save ho jate hai matlab har bar .value likhne ke zarrorat nahi pharege jaise hamne
    //line 47 mai kia hai jaha par hamai .value likhna zarrori hai par BY operator
    //ko istemal karne ke baad hamai .value likhne ki zarrorat nahi pharhe ge.


    val direction = remember { mutableStateOf("North") }
    val TreasureORstorm=remember{ mutableStateOf("") }
    Column {
        Text(text = "Treasure Found: ${treasureFound.value}")
        Text(text = "Current Direction: ${direction.value}")
        Text(text = "${TreasureORstorm.value}")
        Button(onClick = {
            direction.value = "East"
            if (Random.nextBoolean()) {
                treasureFound.value += 1
                TreasureORstorm.value="We found the treasure!!!"
            }
            else{
                TreasureORstorm.value="Storm ahead!!"
            }
        }) {
           Text("Sail East")
        }
        Button(onClick = { direction.value = "North"
            if (Random.nextBoolean()) {
                treasureFound.value += 1
                TreasureORstorm.value="We found the treasure!!!"
            }
            else{
                TreasureORstorm.value="Storm ahead!!"
            }
        }) {
            Text("Sail North")
        }
        Button(onClick = {
            direction.value = "West"
            if (Random.nextBoolean()) {
                treasureFound.value += 1
                TreasureORstorm.value="We found the treasure!!!"
            }
            else{
                TreasureORstorm.value="Storm ahead!!"
            }
        }) {
            Text("Sail West")
        }
        Button(onClick = {
            direction.value = "South"
            if (Random.nextBoolean()) {
                treasureFound.value += 1
                TreasureORstorm.value="We found the treasure!!!"
            }
            else{
                TreasureORstorm.value="Storm ahead!!"
            }
        }) {
            Text("Sail South")
        }

    }
}
}















