package com.android.jansaya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomePage()

        }
    }
}

@Composable
fun HomePage() {
    val scope = rememberCoroutineScope()
    var counter by remember { mutableStateOf(60) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Code sent to +998-97-658-25-04")
        Button(onClick = {
            scope.launch {
                while (counter > 0) {
                    delay(100L)
                    counter--
                }
            }
            counter = 60
        },
            enabled = counter == 60 || counter == 0
        ) {
            Text("Resent after  $counter seconds")
        }

    }
}

/*@Composable
fun Details(id: Int) {
    val home = houseList.find {
        it.id == id
    }
    if (home != null)
        Column(modifier = Modifier.padding(16.dp)) {
            AsyncImage(
                home.image,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Crop
            )
            Text(home.title)
        }
}

@kotlinx.serialization.Serializable
object House

@Serializable
data class DetailsHousePages(val id: Int)

data class HouseModel(
    val id: Int,
    val image: String,
    val title: String,
    val location: String,
    val price: Double
)

val houseList = List(50) { index ->
    HouseModel(
        id = index,
        image = "https://picsum.photos/id/${index +111}/400/500",
        title = "Grand Royal Hotel $index",
        location = "Barselona, Spain",
        price = 180.9 + (index * 6.66)
    )
}
@Composable
fun HouseCard(houseModel: HouseModel, navController: NavController) {
    Card(
        modifier = Modifier
            .padding(15.dp)
            .clickable { navController.navigate(DetailsHousePages(id = houseModel.id)) }
    ) {
        Row() {
            AsyncImage(houseModel.image, contentDescription = null)
            Spacer(modifier = Modifier.padding(5.dp))
            Column() {
                Spacer(modifier = Modifier.padding(10.dp))
                Text(houseModel.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(houseModel.location, fontSize = 10.sp)
                Spacer(modifier = Modifier.padding(30.dp))
                Row() {
                    Column() {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AddLocation, contentDescription = null)
                            Text("2 km to city")
                        }
                        Row() {
                            Icon(Icons.Default.Star, contentDescription = null)
                            Icon(Icons.Default.Star, contentDescription = null)
                            Icon(Icons.Default.Star, contentDescription = null)
                            Icon(Icons.Default.Star, contentDescription = null)
                            Icon(Icons.Default.StarOutline, contentDescription = null)
                        }
                    }
                    Spacer(modifier = Modifier.padding(20.dp))
                    Column(modifier = Modifier.padding(end = 15.dp)) {
                        Text("$" + houseModel.price.toString(), fontWeight = FontWeight.Bold)
                        Text("/per night", fontSize = 10.sp)
                    }
                }
            }
        }
    }

}

@Composable
fun AsyncImage(
    x0: String,
    contentDescription: Nothing?,
    modifier: Modifier,
    contentScale: ContentScale
) {

}

@Composable
fun DetailPage(id: Int) {
    val home = houseList.find {
        it.id == id
    }
    if (home != null)
        Column(modifier = Modifier.padding(16.dp)) {
            AsyncImage(
                home.image,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.padding(10.dp))
            Text(home.title)
            Text(home.location)
            Text("$" + home.price.toString(), fontWeight = FontWeight.Bold)
        }
}

@Composable
fun HousePage(navController: NavController) {
    LazyColumn() {
        items(items = houseList) {
            HouseCard(it, navController)
        }
    }
}

@Composable
fun AppHouse() {
    val navController = rememberNavController()
    androidx.navigation.NavHost(
        navController = navController,
        startDestination = House
    ) {
        composable<House> {
            HousePage(navController)
        }
        composable<DetailsHousePages> { backStackEntry ->
            val id = backStackEntry.toRoute.id
            DetailPage(id)
        }
    }
}*/







