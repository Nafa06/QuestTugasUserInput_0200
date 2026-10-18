package com.example.tugaspertemuan5

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormDataDiri(modifier: Modifier = Modifier) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var birth by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var isAndroidChecked by remember { mutableStateOf(false) }
    var isUiUxChecked by remember { mutableStateOf(false) }
    var isWebChecked by remember { mutableStateOf(false) }
    var isDropdownExpanded by remember { mutableStateOf(false) }
    var isSubmitted by remember { mutableStateOf(false) }
    var submittedData by remember { mutableStateOf(listOf<String>()) }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    val isFormValid = firstName.isNotBlank() && lastName.isNotBlank() && email.isNotBlank() && birth.isNotBlank() && experience.isNotBlank() && (isAndroidChecked || isUiUxChecked || isWebChecked)

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.bg),
                contentDescription = stringResource(id = R.string.cd_bg_image),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().height(dimensionResource(id = R.dimen.header_height))
            )
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimensionResource(id = R.dimen.card_top_padding)),
                shape = RoundedCornerShape(
                    topStart = dimensionResource(id = R.dimen.corner_radius),
                    topEnd = dimensionResource(id = R.dimen.corner_radius),
                    bottomStart = 24.dp,
                    bottomEnd = 24.dp
                ),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = colorResource(id = R.color.white)
                )
            ) {
                Column(
                    modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_medium)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacing_small))
                ) {
                    Text(
                        text = stringResource(id = R.string.form_title),
                        fontSize = dimensionResource(id = R.dimen.font_title).value.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(id = R.color.purple_title)
                    )
                    Text(
                        text = stringResource(id = R.string.form_subtitle),
                        fontSize = dimensionResource(id = R.dimen.font_subtitle).value.sp,
                        color = colorResource(id = R.color.gray_subtitle)
                    )
                    Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacing_small)))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacing_small))
                    ) {
                        OutlinedTextField(
                            value = firstName,
                            onValueChange = { firstName = it; isSubmitted = false },
                            label = { Text(stringResource(id = R.string.label_first_name)) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius))
                        )
                        OutlinedTextField(
                            value = lastName,
                            onValueChange = { lastName = it; isSubmitted = false },
                            label = { Text(stringResource(id = R.string.label_last_name)) },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius))
                        )
                    }
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it; isSubmitted = false },
                        label = { Text(stringResource(id = R.string.label_email)) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius))
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacing_small))
                    ) {
                        OutlinedTextField(
                            value = birth,
                            onValueChange = { birth = it; isSubmitted = false },
                            label = { Text(stringResource(id = R.string.label_birth)) },
                            trailingIcon = {
                                IconButton(onClick = { showDatePicker = true }) {
                                    Icon(imageVector = Icons.Default.DateRange, contentDescription = null)
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius))
                        )
                        ExposedDropdownMenuBox(
                            expanded = isDropdownExpanded,
                            onExpandedChange = { isDropdownExpanded = !isDropdownExpanded },
                            modifier = Modifier.weight(1f)
                        ) {
                            OutlinedTextField(
                                value = experience,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text(stringResource(id = R.string.label_experience)) },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isDropdownExpanded) },
                                modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true).fillMaxWidth(),
                                shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius))
                            )
                            ExposedDropdownMenu(
                                expanded = isDropdownExpanded,
                                onDismissRequest = { isDropdownExpanded = false }
                            ) {
                                DropdownMenuItem(text = { Text(stringResource(id = R.string.exp_beginner)) }, onClick = { experience = "Beginner"; isDropdownExpanded = false; isSubmitted = false })
                                DropdownMenuItem(text = { Text(stringResource(id = R.string.exp_intermediate)) }, onClick = { experience = "Intermediate"; isDropdownExpanded = false; isSubmitted = false })
                                DropdownMenuItem(text = { Text(stringResource(id = R.string.exp_advanced)) }, onClick = { experience = "Advanced"; isDropdownExpanded = false; isSubmitted = false })
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacing_small)))
                    Text(
                        text = stringResource(id = R.string.label_skills_title),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth(),
                        color = colorResource(id = R.color.black)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = isAndroidChecked, onCheckedChange = { isAndroidChecked = it; isSubmitted = false })
                            Text(text = stringResource(id = R.string.skill_android))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = isUiUxChecked, onCheckedChange = { isUiUxChecked = it; isSubmitted = false })
                            Text(text = stringResource(id = R.string.skill_uiux))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = isWebChecked, onCheckedChange = { isWebChecked = it; isSubmitted = false })
                            Text(text = stringResource(id = R.string.skill_web))
                        }
                    }
                    Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacing_medium)))
                    Button(
                        enabled = isFormValid,
                        onClick = {
                            val skills = mutableListOf<String>()
                            if (isAndroidChecked) skills.add("Android")
                            if (isUiUxChecked) skills.add("UI/UX")
                            if (isWebChecked) skills.add("Web")
                            submittedData = listOf("$firstName $lastName", email, birth, experience, skills.joinToString(", "))
                            isSubmitted = true
                        },
                        modifier = Modifier.fillMaxWidth().height(dimensionResource(id = R.dimen.button_height)),
                        shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius)),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(id = R.color.btn_enabled_bg),
                            disabledContainerColor = colorResource(id = R.color.btn_disabled_bg),
                            contentColor = colorResource(id = R.color.btn_enabled_text),
                            disabledContentColor = colorResource(id = R.color.btn_disabled_text)
                        )
                    ) {
                        Text(text = stringResource(id = R.string.btn_proceed))
                    }
                }
            }
        }
        if (isSubmitted) {
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacing_medium)))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = dimensionResource(id = R.dimen.padding_medium)),
                shape = RoundedCornerShape(dimensionResource(id = R.dimen.field_corner_radius)),
                colors = CardDefaults.cardColors(
                    containerColor = colorResource(id = R.color.result_box_bg)
                )
            ) {
                Column(
                    modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_small)),
                    verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.spacing_small))
                ) {
                    Text(text = stringResource(id = R.string.result_name, submittedData[0]), color = colorResource(id = R.color.result_box_text))
                    Text(text = stringResource(id = R.string.result_email, submittedData[1]), color = colorResource(id = R.color.result_box_text))
                    Text(text = stringResource(id = R.string.result_dob, submittedData[2]), color = colorResource(id = R.color.result_box_text))
                    Text(text = stringResource(id = R.string.result_experience, submittedData[3]), color = colorResource(id = R.color.result_box_text))
                    Text(text = stringResource(id = R.string.result_skill, submittedData[4]), color = colorResource(id = R.color.result_box_text))
                }
            }
        }
        Spacer(modifier = Modifier.height(60.dp))
    }
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            val calendar = Calendar.getInstance()
                            calendar.timeInMillis = millis
                            calendar.add(Calendar.MILLISECOND, calendar.timeZone.getOffset(calendar.timeInMillis))
                            birth = formatter.format(calendar.time)
                            isSubmitted = false
                        }
                    }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Batal") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}