package com.example.printxpress.data

import android.content.Context
import android.net.Uri
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.firebase.FirebaseAuthHelper
import com.example.printxpress.firebase.FirebaseStorageHelper
import com.example.printxpress.models.Order
import com.example.printxpress.models.OrderStatus
import kotlinx.coroutines.flow.Flow

class PrintXpressRepository(context: Context) {
    private val database = AppDatabase.getInstance(context)
    private val auth = FirebaseAuthHelper()
    private val storage = FirebaseStorageHelper()

    fun currentUserId(): String = auth.currentUserId ?: "guest"
    fun observeProducts() = database.productDao().observeProducts()
    fun observeOrders(userId: String): Flow<List<Order>> = database.orderDao().observeOrders(userId)

    suspend fun seedCatalog() {
        database.productDao().upsertAll(ProductCatalog.seedProducts)
    }

    suspend fun getProduct(productId: String) = database.productDao().getProduct(productId)

    suspend fun createOrder(order: Order, artworkUri: Uri?): Order {
        val finalOrder = if (artworkUri != null && auth.currentUserId != null) {
            val url = storage.uploadArtwork(order.userId, order.id, artworkUri)
            order.copy(artworkUrl = url)
        } else {
            order
        }
        database.orderDao().upsert(finalOrder)
        return finalOrder
    }

    suspend fun cancelOrder(orderId: String) {
        database.orderDao().updateStatus(orderId, OrderStatus.CANCELLED)
    }
}
