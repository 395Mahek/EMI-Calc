package com.example.fincalc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- EMI CALCULATOR LOGIC ---
        val etLoanAmount = findViewById<EditText>(R.id.etLoanAmount)
        val etInterestRate = findViewById<EditText>(R.id.etInterestRate)
        val etYears = findViewById<EditText>(R.id.etYears)
        val btnCalcEMI = findViewById<Button>(R.id.btnCalcEMI)
        val tvEMIResult = findViewById<TextView>(R.id.tvEMIResult)

        btnCalcEMI.setOnClickListener {
            val principal = etLoanAmount.text.toString().toDoubleOrNull()
            val rate = etInterestRate.text.toString().toDoubleOrNull()
            val years = etYears.text.toString().toDoubleOrNull()

            if (principal != null && rate != null && years != null) {
                // Formula: EMI = [P x R x (1+R)^N]/[(1+R)^N-1]
                val r = rate / 12 / 100
                val n = years * 12
                val emi = (principal * r * (1 + r).pow(n)) / ((1 + r).pow(n) - 1)
                tvEMIResult.text = "Monthly EMI: ₹${String.format("%.2f", emi)}"
            } else {
                Toast.makeText(this, "Please enter all Loan details", Toast.LENGTH_SHORT).show()
            }
        }

        // --- INCOME TAX LOGIC (New Regime) ---
        val etIncome = findViewById<EditText>(R.id.etIncome)
        val btnCalcTax = findViewById<Button>(R.id.btnCalcTax)
        val tvTaxResult = findViewById<TextView>(R.id.tvTaxResult)

        btnCalcTax.setOnClickListener {
            val income = etIncome.text.toString().toDoubleOrNull()

            if (income != null) {
                val tax = calculateTax(income)
                tvTaxResult.text = "Tax Payable: ₹${String.format("%.2f", tax)}"
            } else {
                Toast.makeText(this, "Enter Income first", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Tax Logic Function (India New Regime 2024-25 Slabs)
    private fun calculateTax(income: Double): Double {
        var tax = 0.0

        // Agar income 7 Lakh tak hai, toh Rebate milti hai (No Tax)
        if (income <= 700000) return 0.0

        // Calculation for income > 7 Lakh
        if (income > 300000) {
            if (income <= 600000) {
                tax += (income - 300000) * 0.05
            } else {
                tax += 15000 // 3L to 6L ka 5%

                if (income <= 900000) {
                    tax += (income - 600000) * 0.10
                } else {
                    tax += 30000 // 6L to 9L ka 10%

                    if (income <= 1200000) {
                        tax += (income - 900000) * 0.15
                    } else {
                        tax += 45000 // 9L to 12L ka 15%

                        if (income <= 1500000) {
                            tax += (income - 1200000) * 0.20
                        } else {
                            tax += 60000 // 12L to 15L ka 20%
                            tax += (income - 1500000) * 0.30
                        }
                    }
                }
            }
        }
        return tax
    }
}