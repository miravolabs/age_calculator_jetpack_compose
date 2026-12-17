package com.miravolabs.agecalculator.ui.screens

import android.app.DatePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AgeCalculatorTab(){

    val context = LocalContext.current

    var fromDate by rememberSaveable { mutableStateOf(LocalDate.now()) }
    var toDate by rememberSaveable { mutableStateOf(LocalDate.now()) }

    var resultText by rememberSaveable { mutableStateOf("") }

    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")

    val fromDatePicker = DatePickerDialog(
        context,
        { _, y, m, d -> fromDate = LocalDate.of(y, m + 1, d)},
        fromDate.year, fromDate.monthValue - 1, fromDate.dayOfMonth
    )

    val toDatePicker = DatePickerDialog(
        context,
        { _, y, m, d -> toDate = LocalDate.of(y, m + 1, d)},
        toDate.year , toDate.monthValue - 1 , toDate.dayOfMonth
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF2B3A4A)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "From (Date of Birth):" ,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
                Text(
                    text = fromDate.format(formatter),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable{ fromDatePicker.show() }
                        .padding(vertical = 8.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "To (Today's Date):",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                )
                Text(
                    text = toDate.format(formatter),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable{ toDatePicker.show() }
                        .padding(vertical = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if(fromDate.isAfter(toDate)){
                    resultText = "Invalid Input! From date must be before To date."
                } else if (fromDate == toDate){
                    resultText = "Invalid Input! From date and To date must be different."
                } else {
                    val period = Period.between(fromDate, toDate)
                    val totalDays = ChronoUnit.DAYS.between(fromDate, toDate)
                    resultText = "Your Age:\n${period.years} years, ${period.months} months, and ${period.days} days\n\n(Total days: $totalDays days)"
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Calculate Age",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        if(resultText.isNotEmpty()){
            SelectionContainer {
                Text(
                    text = resultText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}