package com.example.myGroceryapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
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

    var item1 by remember { mutableStateOf("") }
    var item2 by remember { mutableStateOf("") }
    var item3 by remember { mutableStateOf("") }

    var subtotal by remember { mutableStateOf(0.0) }
    var tax by remember { mutableStateOf(0.0) }
    var total by remember { mutableStateOf(0.0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF8AAED8)) // Changed from pink (0xFFD88A9A) to blue
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        // Item 1
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Item #1:",
                fontSize = 32.sp,
                modifier = Modifier.width(170.dp)
            )

            OutlinedTextField(
                value = item1,
                onValueChange = { item1 = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.width(160.dp)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Item 2
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Item #2:",
                fontSize = 32.sp,
                modifier = Modifier.width(170.dp)
            )

            OutlinedTextField(
                value = item2,
                onValueChange = { item2 = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.width(160.dp)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Item 3
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Item #3:",
                fontSize = 32.sp,
                modifier = Modifier.width(170.dp)
            )

            OutlinedTextField(
                value = item3,
                onValueChange = { item3 = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.width(160.dp)
            )
        }

        Spacer(modifier = Modifier.height(70.dp))

        // Subtotal
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Subtotal:", fontSize = 26.sp)
            Text(text = "$${"%.2f".format(subtotal)}", fontSize = 26.sp)
        }

        // Tax
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Tax (6%):", fontSize = 26.sp)
            Text(text = "$${"%.2f".format(tax)}", fontSize = 26.sp)
        }

        Spacer(modifier = Modifier.height(25.dp))

        // Total
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Total:",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$${"%.2f".format(total)}",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(60.dp))

        Button(
            onClick = {
                val price1 = item1.toDoubleOrNull() ?: 0.0
                val price2 = item2.toDoubleOrNull() ?: 0.0
                val price3 = item3.toDoubleOrNull() ?: 0.0

                subtotal = price1 + price2 + price3
                tax = subtotal * 0.06
                total = subtotal + tax
            },
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .width(220.dp)
                .height(60.dp)
        ) {
            Text(
                text = "Compute",
                fontSize = 22.sp
            )
        }
    }
}