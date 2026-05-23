package com.example.printxpress.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.example.printxpress.models.Address
import com.example.printxpress.models.Order
import com.example.printxpress.models.OrderStatus
import com.example.printxpress.models.Product
import com.example.printxpress.models.User

class PrintXpressConverters {
    @TypeConverter fun fromOrderStatus(value: OrderStatus): String = value.name
    @TypeConverter fun toOrderStatus(value: String): OrderStatus = OrderStatus.valueOf(value)
}

@Database(
    entities = [User::class, Address::class, Product::class, Order::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(PrintXpressConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "printxpress.db"
                ).build().also { INSTANCE = it }
            }
    }
}
