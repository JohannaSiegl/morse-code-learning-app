package com.example.morsecode.componentView

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import com.example.morsecode.R
import com.example.morsecode.ui.theme.ButtonTextColor
import com.example.morsecode.ui.theme.SpeechBubbleColor


@Composable
fun Title0Pad(titleText: String) {
    Text(
        text = titleText,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun Title32Pad(titleText: String) {
    Text(
        text = titleText,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 32.dp)
    )
}

@Composable
fun MyDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        color = Color.LightGray,
        thickness = 1.dp,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}

@Composable
fun SpeechBubbleAndBird(bubbleText: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = SpeechBubbleColor,
                    shape = SpeechBubbleRightShape()
                )
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = bubbleText,
                color = ButtonTextColor,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.width(0.dp))

        Image(
            painter = painterResource(id = R.drawable.bird_ready_cutout),
            contentDescription = "Bird",
            modifier = Modifier.size(95.dp)
        )
    }
}

class SpeechBubbleRightShape(
    private val arrowWidthDp: Float = 12f,
    private val arrowHeightDp: Float = 12f,
    private val cornerRadiusDp: Float = 8f
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ) = with(density) {
        val arrowWidth = arrowWidthDp.dp.toPx()
        val arrowHeight = arrowHeightDp.dp.toPx()
        val cornerRadius = cornerRadiusDp.dp.toPx()
        val path = Path()

        val w = size.width
        val h = size.height

        path.moveTo(cornerRadius, 0f)

        // Top right (before arrow)
        path.lineTo(w - arrowWidth - cornerRadius, 0f)
        path.quadraticTo(w - arrowWidth, 0f, w - arrowWidth, cornerRadius)

        // Arrow
        path.lineTo(w - arrowWidth, h / 2 - arrowHeight / 2)
        path.lineTo(w, h / 2) // arrow tip
        path.lineTo(w - arrowWidth, h / 2 + arrowHeight / 2)

        // Bottom right corner
        path.lineTo(w - arrowWidth, h - cornerRadius)
        path.quadraticTo(w - arrowWidth, h, w - arrowWidth - cornerRadius, h)

        // Bottom left
        path.lineTo(cornerRadius, h)
        path.quadraticTo(0f, h, 0f, h - cornerRadius)

        // Top left
        path.lineTo(0f, cornerRadius)
        path.quadraticTo(0f, 0f, cornerRadius, 0f)

        path.close()
        androidx.compose.ui.graphics.Outline.Generic(path)
    }
}
