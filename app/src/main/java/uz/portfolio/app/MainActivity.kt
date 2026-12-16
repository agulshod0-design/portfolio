package uz.portfolio.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101827)
private val SurfaceDark = Color(0xFF1B2638)
private val Accent = Color(0xFF67E8C4)
private val Muted = Color(0xFF9AA8BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PortfolioApp() }
    }
}

data class Project(
    val title: String,
    val description: String,
    val tech: String
)

private val projects = listOf(
    Project("Task Manager", "Vazifalarni yaratish, tahrirlash va bajarilishini kuzatish uchun mobil ilova.", "Kotlin · Jetpack Compose · Room"),
    Project("Weather App", "Shahar bo‘yicha ob-havo va kunlik prognozni ko‘rsatadigan ilova.", "Kotlin · REST API · Compose"),
    Project("E-commerce UI", "Mahsulotlar katalogi, savatcha va buyurtma sahifalaridan iborat UI loyiha.", "Kotlin · Material 3 · Compose")
)

@Composable
fun PortfolioApp() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Navy,
            surface = SurfaceDark,
            onPrimary = Navy,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Navy) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 28.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                item { HeaderSection() }
                item { AboutSection() }
                item { SkillsSection() }
                item { SectionTitle("Loyihalar", "Amalga oshirilgan ishlar") }
                items(projects) { ProjectCard(it) }
                item { ContactSection() }
                item {
                    Text(
                        "© 2026 Your Name. Barcha huquqlar himoyalangan.",
                        color = Muted,
                        fontSize = 12.sp,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderSection() {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
            .background(SurfaceDark).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(104.dp).clip(CircleShape).background(Accent),
            contentAlignment = Alignment.Center
        ) {
            Text("YN", color = Navy, fontSize = 34.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.height(18.dp))
        Text("Salom, men", color = Muted, fontSize = 15.sp)
        Text("Your Name", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Android Developer", color = Accent, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(12.dp))
        Text(
            "Kotlin va Jetpack Compose yordamida zamonaviy, qulay va chiroyli mobil ilovalar yarataman.",
            color = Muted, textAlign = TextAlign.Center, lineHeight = 22.sp
        )
        Spacer(Modifier.height(18.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Tag("Kotlin")
            Tag("Jetpack Compose")
        }
    }
}

@Composable
private fun AboutSection() {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionTitle("Men haqimda", "Qisqacha tanishuv")
        Text(
            "Men Android dasturlashga qiziqadigan dasturchiman. Clean code, zamonaviy UI va foydalanuvchi tajribasiga e’tibor beraman. Har bir loyihada yangi texnologiyalarni o‘rganib, amaliy tajribamni oshirib boraman.",
            color = Muted, lineHeight = 23.sp
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.LocationOn, contentDescription = null, tint = Accent)
            Spacer(Modifier.width(7.dp))
            Text("Toshkent, O‘zbekiston", color = Muted, fontSize = 14.sp)
        }
    }
}

@Composable
private fun SkillsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionTitle("Ko‘nikmalar", "Ishlatadigan texnologiyalar")
        val skills = listOf("Kotlin", "Jetpack Compose", "Android SDK", "Material 3", "Room Database", "REST API", "Git & GitHub", "MVVM")
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            skills.chunked(2).forEach { rowSkills ->
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    rowSkills.forEach { skill ->
                        Box(Modifier.weight(1f)) { Tag(skill, Modifier.fillMaxWidth()) }
                    }
                    if (rowSkills.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ProjectCard(project: Project) {
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(SurfaceDark).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Work, contentDescription = null, tint = Accent)
            Spacer(Modifier.width(9.dp))
            Text(project.title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Text(project.description, color = Muted, lineHeight = 21.sp)
        Text(project.tech, color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ContactSection() {
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
            .background(SurfaceDark).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SectionTitle("Bog‘lanish", "Hamkorlikka tayyorman")
        ContactRow(Icons.Default.Email, "Email", "hello@example.com") {
            context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:hello@example.com")))
        }
        ContactRow(Icons.Default.Language, "Portfolio / Website", "yourwebsite.com") {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://yourwebsite.com")))
        }
        ContactRow(Icons.Default.Link, "GitHub", "github.com/yourusername") {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/yourusername")))
        }
    }
}

@Composable
private fun ContactRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    value: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick).padding(vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Accent)
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, color = Muted, fontSize = 12.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun Tag(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.clip(RoundedCornerShape(50)).background(Color(0xFF26364A))
            .padding(horizontal = 13.dp, vertical = 9.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Accent, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}
