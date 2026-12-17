package com.miravolabs.agecalculator.ui.screens

import android.app.DatePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import kotlin.math.abs

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AgeCompareTab(){

    val context = LocalContext.current

    var firstPersonName by rememberSaveable { mutableStateOf("") }
    var firstPersonAge by rememberSaveable { mutableStateOf(LocalDate.now()) }
    var secondPersonName by rememberSaveable { mutableStateOf("") }
    var secondPersonAge by rememberSaveable { mutableStateOf(LocalDate.now()) }

    var resultText by rememberSaveable { mutableStateOf("") }

    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")

    val firstDatePicker = DatePickerDialog(
        context,
        { _, y, m, d -> firstPersonAge = LocalDate.of(y, m + 1, d)},
        firstPersonAge.year, firstPersonAge.monthValue - 1, firstPersonAge.dayOfMonth
    )

    val secondDatePicker = DatePickerDialog(
        context,
        { _, y, m, d -> secondPersonAge = LocalDate.of(y, m + 1, d)},
        secondPersonAge.year, secondPersonAge.monthValue - 1, secondPersonAge.dayOfMonth
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF2B3A4A)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                TextField(
                    value = firstPersonName,
                    onValueChange = { firstPersonName = it },
                    label = { Text("First Person's Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedContainerColor = Color(0xFF1E2B38),
                        unfocusedContainerColor = Color(0xFF1E2B38)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Date of Birth: ${firstPersonAge.format(formatter)}",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Button(
                        onClick = { firstDatePicker.show() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Text(
                            text = "Date"
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF2B3A4A)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier =   Modifier.padding(12.dp)) {
                TextField(
                    value = secondPersonName,
                    onValueChange = { secondPersonName = it },
                    label = { Text("Second Person's Name") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedContainerColor = Color(0xFF1E2B38),
                        unfocusedContainerColor = Color(0xFF1E2B38)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Date of Birth: ${secondPersonAge.format(formatter)}",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Button(
                        onClick = { secondDatePicker.show() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Text(
                            text = "Date"
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val name1 = firstPersonName.ifEmpty { "First Person" }
                val name2 = secondPersonName.ifEmpty { "Second Person" }

                if(firstPersonAge.isEqual(secondPersonAge)){
                    resultText = "$name1 and $name2 are exactly the same age!"
                } else {
                    val daysDiff = ChronoUnit.DAYS.between(firstPersonAge, secondPersonAge)
                    if(daysDiff > 0){
                        val yearsDiff = daysDiff / 365
                        resultText = "👑 $name1 is older and $name2 is younger.\n\n$name1 is about $yearsDiff years or $daysDiff days older."
                    } else {
                        val absDiff = abs(daysDiff)
                        val yearsDiff = absDiff / 365
                        resultText = "👑 $name2 is older and $name1 is younger.\n\n$name2 is about $yearsDiff years or $absDiff days older."
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onPrimary,
                containerColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Compare Who is Older",
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if(resultText.isNotEmpty()){
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF152238)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                SelectionContainer {
                    Text(
                        text = resultText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}