package com.shivang.bodystats

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shivang.bodystats.ui.theme.BodyStatsTheme

/*
created by  Shivang Yadav on 26-04-2026
gitHub: https://github.com/Iamshivang
project: BodyStats
description:
*/


@Composable
fun HomeScreen(){
    val bgColor = Color(0xFFF5FAF9)
    val cardColor = Color.White

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = bgColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "<", fontSize = 24.sp, color = Color(0xFFB4A8DA))
                Text(text = "Insights", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.width(24.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))
            SectionTitle("Stability Summary")
            Spacer(modifier = Modifier.height(8.dp))
            StabilitySummaryCard(cardColor)

            Spacer(modifier = Modifier.height(20.dp))
            SectionTitle("Cycle Trends")
            Spacer(modifier = Modifier.height(8.dp))
            CycleTrendsCard(cardColor)

            Spacer(modifier = Modifier.height(20.dp))
            SectionTitle("Body & Metabolic Trends")
            Spacer(modifier = Modifier.height(8.dp))
            BodyMetabolicCard(cardColor)

            Spacer(modifier = Modifier.height(20.dp))
            SectionTitle("Body Signals")
            Spacer(modifier = Modifier.height(8.dp))
            BodySignalsCard(cardColor)

            Spacer(modifier = Modifier.height(20.dp))
            SectionTitle("Lifestyle Impact")
            Spacer(modifier = Modifier.height(8.dp))
            LifestyleImpactCard(cardColor)

            Spacer(modifier = Modifier.height(16.dp))
            BottomNav()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
private fun StabilitySummaryCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Based on your recent logs and symptom patterns.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF696772)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text("83%", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Text("Cycle stability", color = Color(0xFF696772), style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFEADFFC))
                    .padding(10.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val points = listOf(
                        Offset(0f, size.height * 0.80f),
                        Offset(size.width * 0.2f, size.height * 0.55f),
                        Offset(size.width * 0.45f, size.height * 0.62f),
                        Offset(size.width * 0.68f, size.height * 0.30f),
                        Offset(size.width, size.height * 0.45f)
                    )
                    for (i in 0 until points.lastIndex) {
                        drawLine(
                            color = Color(0xFFDD90A2),
                            start = points[i],
                            end = points[i + 1],
                            strokeWidth = 4f,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CycleTrendsCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Cycle Length", fontWeight = FontWeight.SemiBold)
                Text("Mar", color = Color(0xFF696772))
            }
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                val bars = listOf(140.dp, 165.dp, 150.dp, 170.dp, 150.dp, 145.dp)
                val labels = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
                bars.forEachIndexed { index, height ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = if (index == 3) "32" else "28", style = MaterialTheme.typography.bodySmall)
                        Spacer(modifier = Modifier.height(4.dp))
                        Box(
                            modifier = Modifier
                                .width(14.dp)
                                .height(height / 10)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (index == 2) Color(0xFF6E8C82)
                                    else if (index % 2 == 0) Color(0xFFB4A8DA)
                                    else Color(0xFFE99798)
                                )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(labels[index], style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun BodyMetabolicCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Your weight", fontWeight = FontWeight.SemiBold)
                    Text("in kg", style = MaterialTheme.typography.bodySmall, color = Color(0xFF696772))
                }
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF4F4F4))
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("Monthly", color = Color.White, fontSize = 11.sp)
                    }
                    Box(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                        Text("Weekly", color = Color(0xFF696772), fontSize = 11.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .border(1.dp, Color(0xFFE6E0E0), RoundedCornerShape(10.dp))
                    .padding(8.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val points = listOf(
                        Offset(size.width * 0.05f, size.height * 0.75f),
                        Offset(size.width * 0.25f, size.height * 0.55f),
                        Offset(size.width * 0.45f, size.height * 0.63f),
                        Offset(size.width * 0.70f, size.height * 0.20f),
                        Offset(size.width * 0.92f, size.height * 0.40f)
                    )

                    for (i in 0 until points.lastIndex) {
                        drawLine(
                            color = Color(0xFFE99798),
                            start = points[i],
                            end = points[i + 1],
                            strokeWidth = 5f,
                            cap = StrokeCap.Round
                        )
                    }

                    points.forEach {
                        drawCircle(Color.White, radius = 8f, center = it)
                        drawCircle(Color(0xFFE99798), radius = 4f, center = it)
                    }
                }
            }
        }
    }
}

@Composable
private fun BodySignalsCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("Cycle Hormone Mix", fontWeight = FontWeight.SemiBold)
                Text("Current profile", style = MaterialTheme.typography.bodySmall, color = Color(0xFF696772))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(220.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = Stroke(width = 30f, cap = StrokeCap.Butt)
                    drawArc(
                        color = Color(0xFFB4A8DA),
                        startAngle = -90f,
                        sweepAngle = 105f,
                        useCenter = false,
                        style = stroke
                    )
                    drawArc(
                        color = Color(0xFFE99798),
                        startAngle = 15f,
                        sweepAngle = 95f,
                        useCenter = false,
                        style = stroke
                    )
                    drawArc(
                        color = Color(0xFF6E8C82),
                        startAngle = 110f,
                        sweepAngle = 80f,
                        useCenter = false,
                        style = stroke
                    )
                    drawArc(
                        color = Color(0xFFF4C4C6),
                        startAngle = 190f,
                        sweepAngle = 80f,
                        useCenter = false,
                        style = stroke
                    )
                }
                Text("100%", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            }
        }
    }
}

@Composable
private fun LifestyleImpactCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Correlation Strength", fontWeight = FontWeight.SemiBold)
                Text("4 months", color = Color(0xFF696772), style = MaterialTheme.typography.bodySmall)
            }

            CorrelationRow("Sleep", 8, Color(0xFFB4A8DA))
            CorrelationRow("Hydrate", 4, Color(0xFFE99798))
            CorrelationRow("Caffeine", 6, Color(0xFF6E8C82))
            CorrelationRow("Exercise", 5, Color(0xFFF4C4C6))
        }
    }
}

@Composable
private fun CorrelationRow(label: String, strength: Int, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, modifier = Modifier.width(64.dp), style = MaterialTheme.typography.bodySmall)
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            repeat(10) { index ->
                Box(
                    modifier = Modifier
                        .size(width = 22.dp, height = 14.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (index < strength) {
                                Brush.verticalGradient(
                                    listOf(color, color.copy(alpha = 0.35f))
                                )
                            } else {
                                Color(0xFFEDEBEB)
                            }
                        )
                )
            }
        }
    }
}

@Composable
private fun BottomNav() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .height(60.dp)
                .clip(RoundedCornerShape(100.dp))
                .background(Color.White.copy(alpha = 0.5f))
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem("Home", false)
            BottomNavItem("Track", false)
            BottomNavItem("Insights", true)
        }

        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center
        ) {
            Text("+", fontSize = 24.sp, color = Color.Black.copy(alpha = 0.5f))
        }
    }
}

@Composable
private fun BottomNavItem(label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(CircleShape)
                .background(if (selected) Color.Black else Color.Black.copy(alpha = 0.35f))
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            color = if (selected) Color.Black else Color.Black.copy(alpha = 0.4f)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    BodyStatsTheme {
        HomeScreen()
    }
}
