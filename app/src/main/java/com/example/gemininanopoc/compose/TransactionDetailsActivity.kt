package com.example.gemininanopoc.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gemininanopoc.compose.ui.theme.GeminiNanoPOCTheme

data class Transaction(val title: String, val amount: String, val date: String)

class TransactionDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeminiNanoPOCTheme {
             TransactionScreen(
                 transaction = listOf(
                     Transaction("Groceries", "₹1200","2025-07-30"),
                     Transaction("Electric bill", "₹800", "2025-07-29"),
                     Transaction("Shopping", "₹500", "2025-07-28"),
                     Transaction("Edible oil", "₹400", "2025-07-27"),
                     Transaction("Rent house", "₹30000", "2025-07-26"),
                     Transaction("Utils Soap", "₹200", "2025-07-25"),
                     Transaction("Car Washing", "₹300", "2025-07-24"),
                     Transaction("Petroleum", "₹6000", "2025-07-23"),
                     Transaction("Cooking Gas", "₹1500", "2025-07-22")
                 )
             )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(transaction: List<Transaction>) {
    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text(text = "Transactions history") },
                colors = TopAppBarDefaults.topAppBarColors()
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize()
                .padding(padding)
        ){
            items(transaction.size) { index ->
                TransactionItem(transaction = transaction[index])

            }
        }

    }
}

@Composable
fun TransactionItem(transaction: Transaction){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)){
            Text(
                text = transaction.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.weight(1f))
            Text(text = " ${transaction. date}")
            Spacer(Modifier.weight(1f))
            Text(text = " ${transaction.amount}")
        }
    }
}




