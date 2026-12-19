package com.d2dtracker

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class D2DTrackerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)
            
            val channel1 = NotificationChannel(
                "expense_alerts",
                "Expense Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for spending threshold alerts"
            }
            manager?.createNotificationChannel(channel1)

            val channel2 = NotificationChannel(
                "habit_reminders",
                "Habit Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Reminders for daily habits"
            }
            manager?.createNotificationChannel(channel2)

            val channel3 = NotificationChannel(
                "study_session",
                "Study Sessions",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Study session notifications"
            }
            manager?.createNotificationChannel(channel3)
        }
    }
}
