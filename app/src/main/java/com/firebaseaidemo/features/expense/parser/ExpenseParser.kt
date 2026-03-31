package com.firebaseaidemo.features.expense.parser

import com.firebaseaidemo.domain.model.ExpenseData

object ExpenseParser {

    fun parse(text: String): ExpenseData {

        val amount = extractAmount(text)
        val date = extractDate(text)
        val store = extractStore(text)
        val category = detectCategory(store)

        return ExpenseData(
            store = store,
            amount = amount,
            date = date,
            category = category
        )
    }

    private fun extractAmount(text: String): String? {

        val lines = text.split("\n")

        val keywords = listOf("total", "amount", "paid", "price")

        for (i in lines.indices) {

            val line = lines[i]

            if (keywords.any { line.contains(it, true) }) {

                val nextLine =
                    lines.getOrNull(i + 1)

                val regex =
                    Regex("""\d+[.,]\d{2}""")

                regex.find(line)?.let {
                    return it.value
                }

                regex.find(nextLine ?: "")?.let {
                    return it.value
                }
            }
        }

        return null
    }

    private fun extractDate(text: String): String? {

        val regex = Regex(
            """(\d{1,2}[-/]\d{1,2}[-/]\d{2,4})|(\d{1,2}\s[A-Za-z]+\s\d{4})"""
        )

        return regex.find(text)?.value
    }

    private fun extractStore(text: String): String? {

        val stores = listOf(
            "Zomato",
            "Swiggy",
            "Uber",
            "Amazon",
            "Flipkart"
        )

        stores.forEach {
            if (text.contains(it, true)) {
                return it
            }
        }

        return "Unknown"
    }

    private fun detectCategory(store: String?): String {

        return when (store) {
            "Zomato", "Swiggy" -> "Food"
            "Uber", "Ola" -> "Travel"
            "Amazon", "Flipkart" -> "Shopping"
            else -> "Other"
        }
    }
}