package com.example.napirovas

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.ImageProvider
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

class RovasWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val letter = RovasData.todayLetter()
        val number = RovasData.todayNumber()

        provideContent {
            WidgetContent(letter = letter, number = number)
        }
    }
}

@Composable
private fun WidgetContent(letter: RovasEntry, number: RovasEntry) {
    Row(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(ImageProvider(R.drawable.rovas_bg))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
          modifier = GlanceModifier.defaultWeight().fillMaxHeight(),
  .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "BETŰ",
                style = TextStyle(color = GlanceColor("#C8A98E"), fontSize = 11.sp)
            )
            Text(
                text = letter.label,
                style = TextStyle(
                    color = GlanceColor("#F5E6D3"),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = letter.note,
                style = TextStyle(color = GlanceColor("#C8A98E"), fontSize = 12.sp)
            )
        }

        Box(
            modifier = GlanceModifier
                .width(1.dp)
                .fillMaxHeight()
                .background(GlanceColor("#5C4433"))
        ) {}

        Spacer(modifier = GlanceModifier.width(8.dp))

        Column(
           modifier = GlanceModifier.defaultWeight().fillMaxHeight(),
 .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SZÁM",
                style = TextStyle(color = GlanceColor("#C8A98E"), fontSize = 11.sp)
            )
            Text(
                text = number.label,
                style = TextStyle(
                    color = GlanceColor("#F5E6D3"),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = number.note,
                style = TextStyle(color = GlanceColor("#C8A98E"), fontSize = 12.sp)
            )
        }
    }
}

private fun GlanceColor(hex: String) =
    androidx.glance.unit.ColorProvider(Color(android.graphics.Color.parseColor(hex)))

class RovasWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = RovasWidget()
}
