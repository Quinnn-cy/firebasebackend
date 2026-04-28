package com.quincy.firebasebackend.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavController
import com.quincy.firebasebackend.models.Product
import com.quincy.firebasebackend.navigation.ROUTE_LOGIN

class ProductViewModel(var navController: NavController, var context: Context) {

    fun addProduct(name: String, quantity: String, price: String, filePath: Uri?) {
        if (name.isBlank() || quantity.isBlank() || price.isBlank() || filePath == null) {
            Toast.makeText(context, "Please fill all fields and select an image", Toast.LENGTH_SHORT).show()
            return
        }
        // Logic to upload product would go here
        Toast.makeText(context, "Product Added Successfully", Toast.LENGTH_SHORT).show()
    }

    fun viewProducts(products: SnapshotStateList<Product>): SnapshotStateList<Product> {
        // Logic to fetch products from database would go here
        // products.add(Product("Sample", "10", "100", "", "id"))
        return products
    }

    fun deleteProduct(id: String) {
        // Logic to delete product would go here
        Toast.makeText(context, "Product Deleted", Toast.LENGTH_SHORT).show()
    }

    fun updateProduct(name: String, quantity: String, price: String, id: String) {
        // Logic to update product would go here
        Toast.makeText(context, "Product Updated", Toast.LENGTH_SHORT).show()
    }
}
