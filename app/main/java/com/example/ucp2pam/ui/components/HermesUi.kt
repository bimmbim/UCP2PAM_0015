package com.example.ucp2pam.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Warna OutlinedTextField untuk tema grayscale gelap.
 * Hanya memakai palet: #000000, #0E0E0E, #262626, #4D4D4D, #8C8C8C, #FFFFFF.
 */
@Composable
fun hermesTextFieldColors(): TextFieldColors = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    disabledTextColor = Color(0xFF8C8C8C),
    cursorColor = Color.White,

    focusedContainerColor = Color(0xFF0E0E0E),
    unfocusedContainerColor = Color(0xFF0E0E0E),
    disabledContainerColor = Color(0xFF0E0E0E),
    errorContainerColor = Color(0xFF0E0E0E),

    focusedBorderColor = Color.White,
    unfocusedBorderColor = Color(0xFF7B7B7B),
    disabledBorderColor = Color(0xFF4D4D4D),
    errorBorderColor = Color(0xFF7B7B7B),

    focusedLabelColor = Color.White,
    unfocusedLabelColor = Color(0xFF8C8C8C),
    disabledLabelColor = Color(0xFF8C8C8C),
    errorLabelColor = Color(0xFF8C8C8C),

    focusedPlaceholderColor = Color(0xFF8C8C8C),
    unfocusedPlaceholderColor = Color(0xFF8C8C8C),

    focusedLeadingIconColor = Color.White,
    unfocusedLeadingIconColor = Color(0xFF8C8C8C),
    focusedTrailingIconColor = Color.White,
    unfocusedTrailingIconColor = Color(0xFF8C8C8C)
)

@Composable
fun GrayscaleOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: @Composable () -> Unit,
    placeholder: @Composable () -> Unit = {},
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        placeholder = placeholder,
        singleLine = singleLine,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        modifier = modifier,
        colors = hermesTextFieldColors()
    )
}

@Composable
fun GrayscalePasswordTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = modifier,
        colors = hermesTextFieldColors()
    )
}

@Composable
fun GrayscaleFilledButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    modifier: Modifier = Modifier,
    height: Dp = 52.dp,
    radius: Dp = 8.dp,
    containerColor: Color = Color.White,
    contentColor: Color = Color.Black,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(radius),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(height)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = contentColor
        )
    }
}

@Composable
fun GrayscaleOutlinedButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    modifier: Modifier = Modifier,
    height: Dp = 48.dp,
    radius: Dp = 8.dp,
    borderColor: Color = Color(0xFF7B7B7B),
    textColor: Color = Color.White,
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(radius),
        border = BorderStroke(1.dp, borderColor),
        colors = ButtonDefaults.buttonColors(
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            contentColor = textColor
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(height)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = textColor
        )
    }
}

/**
 * Status option control untuk Form.
 * Border 1dp #4D4D4D, radius 6dp.
 * Terpilih: latar putih, teks hitam. Tidak terpilih: transparan, teks putih.
 */
@Composable
fun StatusOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val background = if (selected) Color.White else Color.Transparent
    val textColor = if (selected) Color.Black else Color.White

    Box(
        modifier = modifier
            .height(48.dp)
            .border(
                width = 1.dp,
                color = Color(0xFF4D4D4D),
                shape = RoundedCornerShape(6.dp)
            )
            .background(background, RoundedCornerShape(6.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = textColor
        )
    }
}

/**
 * Banner error grayscale — latar #0E0E0E, border #4D4D4D, teks #FFFFFF.
 */
@Composable
fun ErrorBanner(
    message: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF0E0E0E), RoundedCornerShape(6.dp))
            .border(1.dp, Color(0xFF4D4D4D), RoundedCornerShape(6.dp))
            .padding(12.dp)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
}
