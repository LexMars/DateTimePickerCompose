package com.example.datetimepickercompose

import android.os.Build
import android.os.Bundle
import android.util.ArrayMap
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.example.datetimepickercompose.ui.theme.DateTimePickerComposeTheme
import com.vanpra.composematerialdialogs.MaterialDialog
import com.vanpra.composematerialdialogs.datetime.date.datepicker
import com.vanpra.composematerialdialogs.datetime.time.timepicker
import com.vanpra.composematerialdialogs.rememberMaterialDialogState
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DateTimePickerComposeTheme {
                // #1. Declare states
                var pickerDate by remember{
                    mutableStateOf(LocalDate.now())// Default date-Import
                }
                var pickerTime by remember {
                    mutableStateOf(LocalTime.NOON)
                }

                // #2 When Time and Date changes
                val formattedDate by remember{
                    derivedStateOf{
                        DateTimeFormatter
                            .ofPattern("MMM dd yyyy")
                            .format(pickerDate)
                    }
                }
                val formattedTime by remember{
                    derivedStateOf{
                        DateTimeFormatter
                            .ofPattern("hh:mm")
                            .format(pickerTime)
                    }
                }
                //#4 show dialog (used in Buttons below)
                val dateDialogState = rememberMaterialDialogState()
                val timeDialogState = rememberMaterialDialogState()

                // #3 Sign them
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment =  Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Button( onClick= {  // 1st Open date Dialog
                        dateDialogState.show()
                    }){
                        Text( text = "Pick date")
                    }
                    Text(text = formattedDate)
                    Spacer(modifier = Modifier.height(16.dp))

                    Button( onClick= {  //2nd Open Time Dialog
                        timeDialogState.show()
                    }){
                        Text( text = "Pick time")
                    }
                    Text(text = formattedTime)
                }

                //#5 Customize: Specify something for your date dialog
                MaterialDialog( // bg, shape, corners, any customization
                    dialogState = dateDialogState,
                    properties = DialogProperties( // Click outside = Close
                        dismissOnClickOutside = true
                    ),
                    buttons = {
                        positiveButton( text = "Ok") {
                            Toast.makeText(
                                applicationContext,
                                "Clicked Ok",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        negativeButton(text= "Cancel")
                    }
                ) {
                    datepicker(
                        initialDate = LocalDate.now(),
                        title = "Pick a date",

                    ){
                        pickerDate = it // Get selected Date
                    }
                }

                //#5 Customize: Specify something for your time dialog. ctrl + edit of date
                MaterialDialog( // bg, shape, corners, any customization
                    dialogState = timeDialogState,
                    properties = DialogProperties( // Click outside = Close
                        dismissOnClickOutside = true
                    ),
                    buttons = {
                        positiveButton( text = "Ok") {
                            Toast.makeText(
                                applicationContext,
                                "Clicked Ok",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        negativeButton(text= "Cancel")
                    }
                ) {
                    timepicker(
                        initialTime = LocalTime.NOON,
                        title = "Pick a time",
                        timeRange = LocalTime.MIDNIGHT..LocalTime.NOON
                    ){
                        pickerTime = it // Get selected time
                    }
                }

            }
        }
    }
}

