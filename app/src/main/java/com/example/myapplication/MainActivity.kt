package com.example.myGroceryapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GrocerySaleScreen()
        }
    }
}

@Composable
fun GrocerySaleScreen() {
    var compute by remember { mutableStateOf(true) }

    val bgColor = if (compute) Color(0xFFFFEBEE) else Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))



        Spacer(modifier = Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {



        }

        Spacer(modifier = Modifier.height(35.dp))

        // Item 1 - Apples
        Row(
            modifier = Modifier.padding(start = 40.dp)
        ) {


            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = "Fresh Apples",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                if (compute) {
                    Text(
                        text = "$2.99/lb",
                        fontSize = 19.sp,
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text(
                        text = "$4.99/lb",
                        fontSize = 19.sp,
                        color = Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Item 2 - Milk
        Row(
            modifier = Modifier.padding(end = 50.dp)
        ) {
            Column {
                Text(
                    text = "Whole Milk",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                if (compute) {
                    Text(
                        text = "$3.49",
                        fontSize = 18.sp,
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text(
                        text = "$4.79",
                        fontSize = 18.sp,
                        color = Color.Gray
                    )
                }
            }
            Spacer(modifier = Modifier.width(25.dp))

        }

        Spacer(modifier = Modifier.height(32.dp))

        // Item 3 - Bread
        Row(
            modifier = Modifier.padding(start = 30.dp)
        ) {


            Spacer(modifier = Modifier.width(18.dp))
            Column {
                Text(
                    text = "White Bread",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                if (compute) {
                    Text(
                        text = "$1.99",
                        fontSize = 17.sp,
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text(
                        text = "$2.99",
                        fontSize = 17.sp,
                        color = Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(50.dp))


        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = if (compute) "Taxed Prices" else "Show Regular Prices",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(end = 12.dp)
            )
            Switch(
                checked = compute,
                onCheckedChange = { compute = it }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))


            Text(
                text = "Subtotal: $8.47",
                fontSize = 16.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Total: $12.77",
                fontSize = 16.sp,
                color = Color.Blue,
                fontWeight = FontWeight.ExtraBold

            )



        }
    }



