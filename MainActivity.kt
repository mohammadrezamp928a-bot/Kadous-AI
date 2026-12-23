package com.kadousai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import android.net.Uri
import coil.compose.AsyncImage

private val Blue = Color(0xFF2878E8)
private val PaleBlue = Color(0xFFEAF3FF)
private val Ink = Color(0xFF14233B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KadousHome() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KadousHome() {
    var prompt by remember { mutableStateOf("") }
    var selectedImage by remember { mutableStateOf<Uri?>(null) }
    var notice by remember { mutableStateOf("برای شروع، عکس انتخاب کن یا توضیحت را بنویس.") }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) {
        selectedImage = it
        if (it != null) notice = "عکس انتخاب شد. اتصال هوش مصنوعی در مرحله بعد اضافه می‌شود."
    }

    MaterialTheme(
        colorScheme = lightColorScheme(primary = Blue, background = Color(0xFFF7FAFF))
    ) {
        Scaffold(
            containerColor = Color(0xFFF7FAFF),
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.AutoAwesome, null) }, label = { Text("خانه") })
                    NavigationBarItem(selected = false, onClick = { notice = "گالری در نسخه بعدی فعال می‌شود." }, icon = { Icon(Icons.Default.Collections, null) }, label = { Text("گالری") })
                    NavigationBarItem(selected = false, onClick = { notice = "حساب کاربری در نسخه بعدی فعال می‌شود." }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("حساب") })
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding)
                    .verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)
            ) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(48.dp).background(Blue, CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(27.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Kadous AI", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Ink)
                        Text("خلاقیتت را به تصویر تبدیل کن", color = Color(0xFF6D7B91), fontSize = 12.sp)
                    }
                    Spacer(Modifier.weight(1f))
                    Surface(color = PaleBlue, shape = RoundedCornerShape(50)) {
                        Text("نسخه ۰.۱", color = Blue, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.height(28.dp))
                Text("چه چیزی می‌خواهی بسازی؟", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(8.dp))
                Text("ایده‌ات را بنویس یا یک عکس برای ویرایش انتخاب کن.", color = Color(0xFF6D7B91), fontSize = 13.sp)
                Spacer(Modifier.height(18.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(22.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        OutlinedTextField(
                            value = prompt, onValueChange = { prompt = it },
                            modifier = Modifier.fillMaxWidth(), minLines = 3,
                            placeholder = { Text("مثلاً: یک منظره رویایی با نور طلایی بساز...") },
                            shape = RoundedCornerShape(16.dp)
                        )
                        Spacer(Modifier.height(12.dp))
                        if (selectedImage != null) {
                            AsyncImage(model = selectedImage, contentDescription = "تصویر انتخاب‌شده",
                                modifier = Modifier.fillMaxWidth().height(180.dp), contentScale = ContentScale.Crop)
                            Spacer(Modifier.height(10.dp))
                        }
                        OutlinedButton(onClick = { picker.launch("image/*") }, modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)) {
                            Icon(Icons.Default.AddPhotoAlternate, null)
                            Spacer(Modifier.width(8.dp))
                            Text(if (selectedImage == null) "انتخاب عکس از گوشی" else "تغییر عکس")
                        }
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = {
                            notice = when {
                                prompt.isBlank() && selectedImage == null -> "اول توضیحت را بنویس یا یک عکس انتخاب کن."
                                else -> "این نسخه، رابط اولیه است؛ برای تولید و ویرایش واقعی باید موتور هوش مصنوعی متصل شود."
                            }
                        }, modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(14.dp)) {
                            Icon(Icons.Default.AutoAwesome, null)
                            Spacer(Modifier.width(8.dp))
                            Text("شروع ساخت تصویر", fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text("ابزارهای سریع", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Ink)
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickTool("تغییر لباس", "✦", Modifier.weight(1f)) { notice = "ابزار تغییر لباس در مرحله اتصال هوش مصنوعی فعال می‌شود." }
                    QuickTool("پس‌زمینه", "▧", Modifier.weight(1f)) { notice = "ابزار تغییر پس‌زمینه در مرحله اتصال هوش مصنوعی فعال می‌شود." }
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickTool("حذف اشیا", "⌫", Modifier.weight(1f)) { notice = "حذف اشیا در مرحله اتصال هوش مصنوعی فعال می‌شود." }
                    QuickTool("افزودن اشیا", "+", Modifier.weight(1f)) { notice = "افزودن اشیا در مرحله اتصال هوش مصنوعی فعال می‌شود." }
                }
                Spacer(Modifier.height(18.dp))
                Surface(color = PaleBlue, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(notice, color = Color(0xFF245A9D), fontSize = 12.sp, modifier = Modifier.padding(14.dp))
                }
                Spacer(Modifier.height(22.dp))
                Text("ساخته‌شده با عشق برای خلاقیت ✨", color = Color(0xFF8794A8), fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(18.dp))
            }
        }
    }
}

@Composable
fun QuickTool(title: String, symbol: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(modifier = modifier.clickable { onClick() }, color = Color.White,
        shape = RoundedCornerShape(16.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE5EDF8))) {
        Column(Modifier.padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(symbol, fontSize = 23.sp, color = Blue, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(title, color = Ink, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}
