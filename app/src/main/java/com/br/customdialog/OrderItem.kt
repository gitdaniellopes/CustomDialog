package com.br.customdialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.br.customdialog.ui.theme.CustomDialogTheme

@Composable
fun OrderItem(
    modifier: Modifier = Modifier,
    name: String,
    quantity: Int,
    price: Double
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Text(
                text = "$quantity",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.width(30.dp)
            )
            Text(
                text = name,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Text(
            text = "R$ %.2f".format(price),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OrderItemPreview() {
    CustomDialogTheme {
        OrderItem(
            name = "Produto x",
            price = 34.50,
            quantity = 30
        )
    }
}