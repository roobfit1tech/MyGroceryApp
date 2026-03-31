package com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel



// ─────────────────────────────────────────────
// ViewModel — survives orientation changes
// ─────────────────────────────────────────────
class GroceryViewModel : ViewModel() {
    var item1     by mutableStateOf("")
    var item2     by mutableStateOf("")
    var item3     by mutableStateOf("")
    var subtotal  by mutableDoubleStateOf(0.0)
    var tax       by mutableDoubleStateOf(0.0)
    var total     by mutableDoubleStateOf(0.0)

    fun compute() {
        val p1 = item1.toDoubleOrNull() ?: 0.0
        val p2 = item2.toDoubleOrNull() ?: 0.0
        val p3 = item3.toDoubleOrNull() ?: 0.0
        subtotal = p1 + p2 + p3
        tax      = subtotal * 0.06
        total    = subtotal + tax
    }
}

// ─────────────────────────────────────────────
// Activity
// ─────────────────────────────────────────────
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GrocerySaleScreen()
                }
            }
        }
    }
}

// ─────────────────────────────────────────────
// Root composable — picks layout by orientation
// ─────────────────────────────────────────────
@Composable
fun GrocerySaleScreen(vm: GroceryViewModel = viewModel()) {
    val configuration = LocalConfiguration.current
    if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
        GroceryLandscape(vm)
    } else {
        GroceryPortrait(vm)
    }
}

// ─────────────────────────────────────────────
// Reusable: item input row
// ─────────────────────────────────────────────
@Composable
fun ItemRow(label: String, value: String, onValueChange: (String) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = label, fontSize = 28.sp, modifier = Modifier.width(130.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.width(160.dp)
        )
    }
}

// ─────────────────────────────────────────────
// Reusable: summary table
// ─────────────────────────────────────────────
@Composable
fun SummarySection(vm: GroceryViewModel) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Subtotal:", fontSize = 22.sp)
            Text("$${"%.2f".format(vm.subtotal)}", fontSize = 22.sp)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Tax (6%):", fontSize = 22.sp)
            Text("$${"%.2f".format(vm.tax)}", fontSize = 22.sp)
        }

        Spacer(Modifier.height(8.dp))
        HorizontalDivider()
        Spacer(Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Total:", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("$${"%.2f".format(vm.total)}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// ─────────────────────────────────────────────
// Portrait layout  (stacked, scrollable)
// ─────────────────────────────────────────────
@Composable
fun GroceryPortrait(vm: GroceryViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Grocery Sale", fontSize = 28.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(24.dp))

        ItemRow("Item #1:", vm.item1) { vm.item1 = it }
        Spacer(Modifier.height(16.dp))
        ItemRow("Item #2:", vm.item2) { vm.item2 = it }
        Spacer(Modifier.height(16.dp))
        ItemRow("Item #3:", vm.item3) { vm.item3 = it }

        Spacer(Modifier.height(32.dp))

        SummarySection(vm)

        Spacer(Modifier.height(32.dp))

        Button(
            onClick = { vm.compute() },
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .width(220.dp)
                .height(56.dp)
        ) {
            Text("Compute", fontSize = 20.sp)
        }
    }
}

// ─────────────────────────────────────────────
// Landscape layout  (two columns side-by-side)
// ─────────────────────────────────────────────
@Composable
fun GroceryLandscape(vm: GroceryViewModel) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(32.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left column — item inputs
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Grocery Sale", fontSize = 22.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(16.dp))

            ItemRow("Item #1:", vm.item1) { vm.item1 = it }
            Spacer(Modifier.height(12.dp))
            ItemRow("Item #2:", vm.item2) { vm.item2 = it }
            Spacer(Modifier.height(12.dp))
            ItemRow("Item #3:", vm.item3) { vm.item3 = it }
        }

        // Right column — summary + button
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SummarySection(vm)

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = { vm.compute() },
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Compute", fontSize = 18.sp)
            }
        }
    }
}