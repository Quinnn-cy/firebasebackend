package com.quincy.firebasebackend.ui.theme.screens.products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.quincy.firebasebackend.data.ProductViewModel
import com.quincy.firebasebackend.models.Product
import com.quincy.firebasebackend.navigation.ROUTE_UPDATE_PRODUCTS

@Composable
fun ViewProductsScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val context = LocalContext.current
        val productViewModel = ProductViewModel(navController, context)
        val emptyProductListState = remember { mutableStateListOf<Product>() }
        val products = productViewModel.viewProducts(emptyProductListState)

        Text(
            text = "All Products",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(20.dp)
        )

        LazyColumn {
            items(products) { product ->
                ProductItem(
                    product = product,
                    navController = navController,
                    productViewModel = productViewModel
                )
            }
        }
    }
}

@Composable
fun ProductItem(
    product: Product,
    navController: NavController,
    productViewModel: ProductViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(text = "Name: ${product.name}", fontWeight = FontWeight.Bold)
            Text(text = "Quantity: ${product.quantity}")
            Text(text = "Price: ${product.price}")
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(onClick = { productViewModel.deleteProduct(product.id) }) {
                    Text(text = "Delete")
                }
                Button(onClick = { 
                    navController.navigate("$ROUTE_UPDATE_PRODUCTS/${product.id}") 
                }) {
                    Text(text = "Update")
                }
            }
        }
    }
}

@Preview
@Composable
private fun Prodprev() {
//    ProductItem()
    ViewProductsScreen(rememberNavController())
    
}
