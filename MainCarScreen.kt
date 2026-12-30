package com.autodock.carhub

import android.content.Intent
import android.net.Uri
import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.GridItem
import androidx.car.app.model.GridTemplate
import androidx.car.app.model.ItemList
import androidx.car.app.model.Template

class MainCarScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {
        val listBuilder = ItemList.Builder()

        listBuilder.addItem(
            GridItem.Builder()
                .setTitle("Navigasyon")
                .setText("Haritayı Aç")
                .setOnClickListener {
                    val intent = Intent(CarContext.ACTION_NAVIGATE, Uri.parse("geo:41.0082,28.9784?q=Istanbul"))
                    carContext.startCarApp(intent)
                }
                .build()
        )

        listBuilder.addItem(
            GridItem.Builder()
                .setTitle("Müzik")
                .setText("Medya Çalar")
                .setOnClickListener {
                    val launch = Intent(carContext, MainActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    carContext.startActivity(launch)
                }
                .build()
        )

        listBuilder.addItem(
            GridItem.Builder()
                .setTitle("Canlı TV")
                .setText("Park Modu Gerekli")
                .setOnClickListener {
                    val launch = Intent(carContext, MainActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    carContext.startActivity(launch)
                }
                .build()
        )

        listBuilder.addItem(
            GridItem.Builder()
                .setTitle("YouTube & Video")
                .setText("Park Halinde İzle")
                .setOnClickListener {
                    val launch = Intent(carContext, MainActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    carContext.startActivity(launch)
                }
                .build()
        )

        return GridTemplate.Builder()
            .setSingleList(listBuilder.build())
            .setTitle("AutoDock")
            .setHeaderAction(Action.APP_ICON)
            .build()
    }
}
