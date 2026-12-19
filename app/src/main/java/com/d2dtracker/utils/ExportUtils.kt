package com.d2dtracker.utils

import android.content.Context
import java.io.File
import java.io.FileWriter
import org.apache.commons.csv.CSVFormat
import org.apache.commons.csv.CSVPrinter

object ExportUtils {
    fun exportTransactionsToCsv(
        context: Context,
        fileName: String,
        data: List<Map<String, String>>
    ): File? {
        return try {
            val file = File(context.getExternalFilesDir(null), fileName)
            val writer = FileWriter(file)
            val csvPrinter = CSVPrinter(writer, CSVFormat.DEFAULT)

            if (data.isNotEmpty()) {
                csvPrinter.printRecord(data[0].keys)
                data.forEach { row ->
                    csvPrinter.printRecord(row.values)
                }
            }

            csvPrinter.flush()
            csvPrinter.close()
            writer.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun exportHabitsToCsv(
        context: Context,
        fileName: String,
        data: List<Map<String, String>>
    ): File? {
        return try {
            val file = File(context.getExternalFilesDir(null), fileName)
            val writer = FileWriter(file)
            val csvPrinter = CSVPrinter(writer, CSVFormat.DEFAULT)

            if (data.isNotEmpty()) {
                csvPrinter.printRecord(data[0].keys)
                data.forEach { row ->
                    csvPrinter.printRecord(row.values)
                }
            }

            csvPrinter.flush()
            csvPrinter.close()
            writer.close()
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
