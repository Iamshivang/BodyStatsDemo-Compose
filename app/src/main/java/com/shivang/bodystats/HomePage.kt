package com.shivang.bodystats

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shivang.bodystats.ui.theme.BodyStatsTheme
import com.shivang.bodystats.R

/*
created by  Shivang Yadav on 26-04-2026
gitHub: https://github.com/Iamshivang
project: BodyStats
description:
*/


@Composable
fun HomeScreen(){
    val bgColor = Color(0xFFF5F8F7)
    val cardColor = Color.White
    Surface(modifier = Modifier.fillMaxSize(), color = bgColor) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp)
                    .padding(bottom = 96.dp)
            ) {
                Spacer(modifier = Modifier.height(10.dp))
                TopBar()
                Spacer(modifier = Modifier.height(12.dp))

                SectionTitle("Stability Summary")
                Spacer(modifier = Modifier.height(8.dp))
                StabilitySummaryCard(cardColor)
                Spacer(modifier = Modifier.height(10.dp))

                SectionTitle("Cycle Trends")
                Spacer(modifier = Modifier.height(8.dp))
                CycleTrendsCard(cardColor)
                Spacer(modifier = Modifier.height(10.dp))

                SectionTitle("Body & Metabolic Trends")
                Spacer(modifier = Modifier.height(8.dp))
                BodyMetabolicCard(cardColor)
                Spacer(modifier = Modifier.height(10.dp))

                SectionTitle("Body Signals")
                Spacer(modifier = Modifier.height(8.dp))
                BodySignalsCard(cardColor)
                Spacer(modifier = Modifier.height(10.dp))

                SectionTitle("Lifestyle Impact")
                Spacer(modifier = Modifier.height(8.dp))
                LifestyleImpactCard(cardColor)
            }

            BottomNav(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(start = 2.dp)
    )
}

@Composable
private fun StabilitySummaryCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Based on your recent logs and symptom patterns.",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF696772)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Stability Score", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Text("78%", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth().height(140.dp)) {
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(bottom = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(26.dp)
                ) {
                    Text("Jan", fontSize = 10.sp, color = Color(0xFF8E8C96))
                    Text("Feb", fontSize = 10.sp, color = Color(0xFF8E8C96))
                    Text("Mar", fontSize = 10.sp, color = Color(0xFF15131E), fontWeight = FontWeight.Medium)
                    Text("Apr", fontSize = 10.sp, color = Color(0xFF8E8C96))
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(28.dp)
                ) {
                    Text("32d", fontSize = 10.sp)
                    Text("28d", fontSize = 10.sp)
                    Text("24d", fontSize = 10.sp)
                }

                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 26.dp, bottom = 22.dp, end = 8.dp, top = 10.dp)
                ) {
                    val p1 = Offset(0f, size.height * 0.92f)
                    val p2 = Offset(size.width * 0.28f, size.height * 0.84f)
                    val p3 = Offset(size.width * 0.57f, size.height * 0.52f)
                    val p4 = Offset(size.width * 0.88f, size.height * 0.62f)

                    val area = Path().apply {
                        moveTo(p1.x, size.height)
                        lineTo(p1.x, p1.y)
                        cubicTo(size.width * 0.18f, size.height * 0.95f, size.width * 0.34f, size.height * 0.78f, p2.x, p2.y)
                        cubicTo(size.width * 0.45f, size.height * 0.74f, size.width * 0.53f, size.height * 0.60f, p3.x, p3.y)
                        cubicTo(size.width * 0.70f, size.height * 0.56f, size.width * 0.83f, size.height * 0.60f, p4.x, p4.y)
                        lineTo(p4.x, size.height)
                        close()
                    }
                    drawPath(
                        path = area,
                        brush = Brush.verticalGradient(
                            0f to Color(0xFFB5A8DC),
                            1f to Color(0x4CB5A8DC)
                        )
                    )
                    val line = Path().apply {
                        moveTo(p1.x, p1.y)
                        cubicTo(size.width * 0.18f, size.height * 0.95f, size.width * 0.34f, size.height * 0.78f, p2.x, p2.y)
                        cubicTo(size.width * 0.45f, size.height * 0.74f, size.width * 0.53f, size.height * 0.60f, p3.x, p3.y)
                        cubicTo(size.width * 0.70f, size.height * 0.56f, size.width * 0.83f, size.height * 0.60f, p4.x, p4.y)
                    }
                    drawPath(path = line, color = Color(0xFFA997D8), style = Stroke(width = 3f, cap = StrokeCap.Round))
                    drawCircle(color = Color.White, radius = 8f, center = p3)
                    drawCircle(color = Color(0xFF6E8C82), radius = 4.5f, center = p3)
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 24.dp, start = 32.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black)
                        .padding(horizontal = 8.dp, vertical = 5.dp)
                ) {
                    Text("Stability\nImproving", color = Color.White, fontSize = 9.sp, lineHeight = 10.sp)
                }
                Text(
                    text = "66%",
                    fontSize = 10.sp,
                    color = Color(0xFF6E8C82),
                    modifier = Modifier.align(Alignment.Center).padding(top = 10.dp, start = 38.dp)
                )
            }
        }
    }
}

@Composable
private fun CycleTrendsCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("◌", color = Color(0xFFAAA7B1), fontSize = 11.sp)
                Row(
                    modifier = Modifier.fillMaxWidth(0.88f),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val labels = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
                    val values = listOf(28, 30, 28, 32, 28, 28)
                    values.forEachIndexed { idx, value ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(value.toString(), fontSize = 9.sp, color = Color(0xFF35333B), fontWeight = FontWeight.Medium)
                            Spacer(modifier = Modifier.height(4.dp))
                            CapsuleBar(totalHeight = if (value == 30 || value == 32) 96.dp else 90.dp)
                            Spacer(modifier = Modifier.height(5.dp))
                            Text(labels[idx], fontSize = 9.sp, color = Color(0xFF8E8C96))
                        }
                    }
                }
                Text("◌", color = Color(0xFFAAA7B1), fontSize = 11.sp)
            }
        }
    }
}

@Composable
private fun CapsuleBar(totalHeight: androidx.compose.ui.unit.Dp) {
    Box(
        modifier = Modifier
            .width(10.dp)
            .height(totalHeight)
            .clip(RoundedCornerShape(100.dp))
            .background(Color(0xFFDDD8EE))
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(18.dp)
                .background(Color(0xFFE79A9D))
        )
        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(10.dp)
                .clip(CircleShape)
                .background(Color(0xFF6F8E84))
                .border(1.5.dp, Color.White, CircleShape)
        )
    }
}

@Composable
private fun BodyMetabolicCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("Your weight", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    Text("in kg", fontSize = 9.sp, color = Color(0xFF8E8C96))
                }
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(7.dp))
                        .background(Color(0xFFF2F0F0))
                        .padding(2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color.Black)
                            .padding(horizontal = 7.dp, vertical = 4.dp)
                    ) {
                        Text("Monthly", fontSize = 9.sp, color = Color.White)
                    }
                    Box(modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)) {
                        Text("Weekly", fontSize = 9.sp, color = Color(0xFF97939D))
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                Column(
                    modifier = Modifier.align(Alignment.CenterStart),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("75", fontSize = 9.sp, color = Color(0xFF77737C))
                    Text("50", fontSize = 9.sp, color = Color(0xFF77737C))
                    Text("24", fontSize = 9.sp, color = Color(0xFF77737C))
                }

                Canvas(modifier = Modifier.fillMaxSize().padding(start = 20.dp, bottom = 16.dp)) {
                    val p1 = Offset(size.width * 0.02f, size.height * 0.88f)
                    val p2 = Offset(size.width * 0.22f, size.height * 0.56f)
                    val p3 = Offset(size.width * 0.45f, size.height * 0.64f)
                    val p4 = Offset(size.width * 0.66f, size.height * 0.14f)
                    val p5 = Offset(size.width * 0.88f, size.height * 0.36f)
                    val p6 = Offset(size.width * 0.98f, size.height * 0.44f)

                    val area = Path().apply {
                        moveTo(p1.x, size.height)
                        lineTo(p1.x, p1.y)
                        cubicTo(size.width * 0.11f, size.height * 0.78f, size.width * 0.16f, size.height * 0.58f, p2.x, p2.y)
                        cubicTo(size.width * 0.29f, size.height * 0.46f, size.width * 0.38f, size.height * 0.72f, p3.x, p3.y)
                        cubicTo(size.width * 0.54f, size.height * 0.70f, size.width * 0.60f, size.height * 0.18f, p4.x, p4.y)
                        cubicTo(size.width * 0.74f, size.height * 0.06f, size.width * 0.82f, size.height * 0.34f, p5.x, p5.y)
                        quadraticBezierTo(size.width * 0.93f, size.height * 0.48f, p6.x, p6.y)
                        lineTo(p6.x, size.height)
                        close()
                    }

                    drawPath(
                        path = area,
                        brush = Brush.verticalGradient(
                            0f to Color(0x66E59498),
                            1f to Color(0x0DE59498)
                        )
                    )
                    val curve = Path().apply {
                        moveTo(p1.x, p1.y)
                        cubicTo(size.width * 0.11f, size.height * 0.78f, size.width * 0.16f, size.height * 0.58f, p2.x, p2.y)
                        cubicTo(size.width * 0.29f, size.height * 0.46f, size.width * 0.38f, size.height * 0.72f, p3.x, p3.y)
                        cubicTo(size.width * 0.54f, size.height * 0.70f, size.width * 0.60f, size.height * 0.18f, p4.x, p4.y)
                        cubicTo(size.width * 0.74f, size.height * 0.06f, size.width * 0.82f, size.height * 0.34f, p5.x, p5.y)
                        quadraticBezierTo(size.width * 0.93f, size.height * 0.48f, p6.x, p6.y)
                    }
                    drawPath(curve, color = Color(0xFFE4989D), style = Stroke(width = 3f, cap = StrokeCap.Round))
                    listOf(p2, p4, p5).forEach {
                        drawCircle(Color.White, radius = 6f, center = it)
                        drawCircle(Color(0xFFE4989D), radius = 3f, center = it)
                    }
                }

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("Jan", "Feb", "Mar", "Apr", "May").forEach {
                        Text(it, fontSize = 9.sp, color = Color(0xFF8E8C96))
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
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text("Symptom Trends", fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.labelLarge)
            Text("Compared to last cycle", fontSize = 10.sp, color = Color(0xFF908E98))
            Spacer(modifier = Modifier.height(10.dp))
            BoxWithConstraints(modifier = Modifier.fillMaxWidth().height(185.dp)) {
                val circleSize = maxWidth * 0.66f
                Box(
                    modifier = Modifier
                        .size(circleSize)
                        .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val stroke = Stroke(width = 44f, cap = StrokeCap.Butt)
                        drawArc(Color(0xFFB5AADF), -72f, 118f, false, style = stroke)
                        drawArc(Color(0xFFF0C3C9), 56f, 78f, false, style = stroke)
                        drawArc(Color(0xFFB1C8C0), 140f, 54f, false, style = stroke)
                        drawArc(Color(0xFFF2D2D8), 198f, 74f, false, style = stroke)
                    }
                    Box(modifier = Modifier.size(84.dp).clip(CircleShape).background(cardColor))
                }
                SignalTag("30%\nMood", Modifier.align(Alignment.TopStart).padding(top = 12.dp))
                SignalTag("33%\nBloating", Modifier.align(Alignment.TopEnd).padding(top = 14.dp))
                SignalTag("17%\nAcne", Modifier.align(Alignment.BottomStart).padding(bottom = 20.dp))
                SignalTag("21%\nFatigue", Modifier.align(Alignment.BottomEnd).padding(bottom = 18.dp))
            }
        }
    }
}

@Composable
private fun SignalTag(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .shadow(2.dp, RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(text, fontSize = 9.sp, color = Color(0xFF2F2D36), lineHeight = 10.sp)
    }
}

@Composable
private fun LifestyleImpactCard(cardColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Correlation Strength", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                Text("4 months v", color = Color(0xFF696772), fontSize = 10.sp)
            }
            CorrelationRow("Sleep", 7, Color(0xFFB4A8DA))
            CorrelationRow("Hydrate", 4, Color(0xFFE99798))
            CorrelationRow("Caffeine", 6, Color(0xFF8DB0A6))
            CorrelationRow("Exercise", 4, Color(0xFFF1C0C7))
        }
    }
}

@Composable
private fun CorrelationRow(label: String, strength: Int, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, modifier = Modifier.width(56.dp), fontSize = 9.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            repeat(10) { index ->
                Box(
                    modifier = Modifier
                        .size(width = 18.dp, height = 12.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            brush = if (index < strength) {
                                Brush.verticalGradient(
                                    listOf(color, color.copy(alpha = 0.35f))
                                )
                            }else {
                                Brush.verticalGradient(
                                    listOf(Color(0xFFEDEBEB), Color(0xFFEDEBEB))
                                )
                            }
                        )
                )
            }
        }
    }
}

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(30.dp)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Image(painter = painterResource(R.drawable.ic_four_dots), contentDescription = null)
        Spacer(modifier = Modifier.weight(1f))
        Text("Insights", fontSize = 13.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.width(14.dp))
    }
}

@Composable
private fun BottomNav(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth()
            .padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .height(60.dp)
                .clip(RoundedCornerShape(100.dp))
                .background(Color.White)
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem(R.drawable.ic_home, "Home", false)
            BottomNavItem(R.drawable.ic_track, "Track", false)
            BottomNavItem(R.drawable.ic_insights , "Insights", true)
        }

        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Text("+", fontSize = 24.sp, color = Color.Black.copy(alpha = 0.5f))
        }
    }
}

@Composable
private fun BottomNavItem(icon: Int, label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(18.dp)
        ){
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = if (selected) Color.Black else Color.Black.copy(alpha = 0.35f)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 10.sp,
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
