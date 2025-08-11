package com.tanveer.firebasemediaapp.ui.theme

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.tanveer.firebasemediaapp.viewModel.MediaViewModel
import java.util.Calendar

@Composable
fun MediaUploadScreen(viewModel: MediaViewModel = viewModel()) {
    val context = LocalContext.current
    val imageUri by viewModel.imageUri.collectAsState()
    val date by viewModel.date.collectAsState()
    val time by viewModel.time.collectAsState()

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) {
        viewModel.setImageUri(it)
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { launcher.launch("image/*") }) {
            Text("Select Image")
        }

        Spacer(modifier = Modifier.height(16.dp))

        imageUri?.let {
            Image(
                painter = rememberAsyncImagePainter(model = it),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val calendar = Calendar.getInstance()
            DatePickerDialog(
                context,
                { _, y, m, d ->
                    viewModel.setDate("$d/${m + 1}/$y")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }) {
            Text("Pick Date: $date")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            val calendar = Calendar.getInstance()
            TimePickerDialog(
                context,
                { _, h, m ->
                    viewModel.setTime("$h:$m")
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false
            ).show()
        }) {
            Text("Pick Time: $time")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.uploadMediaToFirebase(context)
        }, enabled = imageUri != null && date.isNotEmpty() && time.isNotEmpty()) {
            Text("Upload to Firebase")
        }
    }
}

