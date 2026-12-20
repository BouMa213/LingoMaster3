package com.lingomaster3.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class Lang { AR, FR, EN }
private data class Lesson(val title: String, val level: String, val detail: String, val example: String)

private val lessons = mapOf(
    Lang.AR to listOf(
        Lesson("أقسام الكلام", "مبتدئ", "الكلمة في العربية اسم أو فعل أو حرف. الاسم يدل على إنسان أو شيء أو معنى، والفعل يدل على حدث مرتبط بزمن، والحرف يربط بين الكلمات.", "الطالبُ مجتهدٌ • كتبَ • في المدرسة"),
        Lesson("الجملة الاسمية", "مبتدئ", "تبدأ الجملة الاسمية غالباً باسم، وتتكوّن أساساً من مبتدأ وخبر، وكلاهما مرفوع في الأصل.", "العلمُ نورٌ."),
        Lesson("الفعل الماضي والمضارع والأمر", "مبتدئ", "الماضي يدل على حدث وقع، والمضارع يدل على الحاضر أو المستقبل، والأمر طلب القيام بالفعل.", "كتبَ • يكتبُ • اكتبْ"),
        Lesson("المثنى والجمع", "متوسط", "المثنى يدل على اثنين أو اثنتين، وجمع المذكر السالم وجمع المؤنث السالم وجمع التكسير تدل على أكثر من اثنين.", "طالبان • معلّمون • كتب")
    ),
    Lang.FR to listOf(
        Lesson("Les articles", "Débutant", "Les articles définis sont le, la, l’ et les. Les articles indéfinis sont un, une et des.", "le livre • une maison • les élèves"),
        Lesson("Le présent", "Débutant", "Le présent exprime une action actuelle, une habitude ou une vérité générale. Pour les verbes réguliers en -er, on utilise : e, es, e, ons, ez, ent.", "Je parle, tu parles, il parle, nous parlons."),
        Lesson("Le passé composé", "Intermédiaire", "Le passé composé se forme avec avoir ou être au présent, suivi du participe passé. L’accord dépend notamment de l’auxiliaire et du contexte.", "J’ai fini. Elle est arrivée."),
        Lesson("Les pronoms", "Intermédiaire", "Les pronoms remplacent un nom ou un groupe nominal. Leur forme dépend de leur fonction dans la phrase.", "Je la vois. Nous leur parlons.")
    ),
    Lang.EN to listOf(
        Lesson("Parts of speech", "Beginner", "Words have grammatical roles: nouns name people or things, verbs express actions or states, and adjectives describe nouns.", "The curious student reads a useful book."),
        Lesson("Present simple", "Beginner", "Use the present simple for habits, routines and general facts. Add -s or -es with he, she and it.", "I study English. She studies every day."),
        Lesson("Past simple", "Beginner", "Use the past simple for completed actions in the past. Regular verbs usually take -ed; irregular verbs have special forms.", "We visited London. He went home."),
        Lesson("Present perfect", "Intermediate", "Form it with have or has plus the past participle. It often connects a past action to the present.", "I have finished. She has lived here for years.")
    )
)

private val labels = mapOf(
    Lang.AR to listOf("الرئيسية", "الدروس", "اختبار", "قاموس", "التقدم", "تعلّم ثلاث لغات بثقة", "اختر لغة التعلّم", "ابدأ التعلّم", "دروس مقترحة", "بدون إنترنت: الدروس الأساسية متاحة على جهازك."),
    Lang.FR to listOf("Accueil", "Cours", "Quiz", "Dictionnaire", "Progrès", "Apprenez trois langues avec confiance", "Choisissez une langue", "Commencer", "Leçons recommandées", "Hors ligne : les leçons de base sont disponibles sur l’appareil."),
    Lang.EN to listOf("Home", "Lessons", "Quiz", "Dictionary", "Progress", "Learn three languages with confidence", "Choose a learning language", "Start learning", "Recommended lessons", "Offline: core lessons are available on your device.")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LingoApp() }
    }
}

@Composable
private fun LingoApp() {
    var uiLang by remember { mutableStateOf(Lang.AR) }
    var studyLang by remember { mutableStateOf(Lang.EN) }
    var tab by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Lesson?>(null) }
    var answer by remember { mutableIntStateOf(-1) }
    var completed by remember { mutableIntStateOf(0) }
    val t = labels[uiLang]!!
    val rtl = uiLang == Lang.AR

    MaterialTheme(colorScheme = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFF3457D5), secondary = androidx.compose.ui.graphics.Color(0xFF13A58A))) {
        CompositionLocalProvider(androidx.compose.ui.platform.LocalLayoutDirection provides if (rtl) androidx.compose.ui.unit.LayoutDirection.Rtl else androidx.compose.ui.unit.LayoutDirection.Ltr) {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        val icons = listOf(Icons.Default.Home, Icons.Default.MenuBook, Icons.Default.Quiz, Icons.Default.Translate, Icons.Default.Insights)
                        for (i in 0..4) NavigationBarItem(
                            selected = tab == i, onClick = { tab = i; selected = null },
                            icon = { Icon(icons[i], contentDescription = t[i]) },
                            label = { Text(t[i], fontSize = 10.sp) }
                        )
                    }
                }
            ) { padding ->
                LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    item {
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Column {
                                Text("LINGO MASTER 3", fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary, letterSpacing = 1.sp)
                                Text(t[5], fontSize = 14.sp)
                            }
                            LanguageMenu(uiLang) { uiLang = it }
                        }
                    }
                    if (selected != null) {
                        item {
                            TextButton(onClick = { selected = null }) { Text("←  ${t[1]}") }
                            Text(selected!!.title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            AssistChip(onClick = {}, label = { Text(selected!!.level) })
                            Text(selected!!.detail, fontSize = 17.sp, lineHeight = 27.sp)
                            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer), modifier = Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(16.dp)) { Text(if (uiLang == Lang.AR) "مثال" else if (uiLang == Lang.FR) "Exemple" else "Example", fontWeight = FontWeight.Bold); Text(selected!!.example, fontSize = 18.sp) }
                            }
                            Button(onClick = { completed++; selected = null }) { Text(if (uiLang == Lang.AR) "أكملت الدرس" else if (uiLang == Lang.FR) "Leçon terminée" else "Mark as completed") }
                        }
                    } else when (tab) {
                        0 -> {
                            item {
                                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer), modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
                                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(t[6], fontWeight = FontWeight.Bold)
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            LanguageChip("العربية", studyLang == Lang.AR) { studyLang = Lang.AR }
                                            LanguageChip("Français", studyLang == Lang.FR) { studyLang = Lang.FR }
                                            LanguageChip("English", studyLang == Lang.EN) { studyLang = Lang.EN }
                                        }
                                        Text(if (uiLang == Lang.AR) "قواعد • تصريف • مفردات • محادثة" else if (uiLang == Lang.FR) "Grammaire • Conjugaison • Vocabulaire" else "Grammar • Conjugation • Vocabulary", fontSize = 13.sp)
                                        Button(onClick = { tab = 1 }) { Text(t[7]) }
                                    }
                                }
                            }
                            item { Text(t[8], fontSize = 20.sp, fontWeight = FontWeight.Bold) }
                            items(lessons[studyLang]!!.take(3)) { lesson -> LessonCard(lesson) { selected = lesson } }
                            item {
                                Card(modifier = Modifier.fillMaxWidth()) {
                                    Column(Modifier.padding(16.dp)) {
                                        Text(if (uiLang == Lang.AR) "تقدّمك" else if (uiLang == Lang.FR) "Votre progression" else "Your progress", fontWeight = FontWeight.Bold)
                                        Text("$completed ${if (uiLang == Lang.AR) "دروس مكتملة" else if (uiLang == Lang.FR) "leçons terminées" else "lessons completed"}")
                                        LinearProgressIndicator(progress = { (completed / 20f).coerceAtMost(1f) }, modifier = Modifier.fillMaxWidth())
                                    }
                                }
                            }
                        }
                        1 -> {
                            item { Text(t[1], fontSize = 24.sp, fontWeight = FontWeight.Bold); Text(t[6]) }
                            item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { LanguageChip("العربية", studyLang == Lang.AR) { studyLang = Lang.AR }; LanguageChip("Français", studyLang == Lang.FR) { studyLang = Lang.FR }; LanguageChip("English", studyLang == Lang.EN) { studyLang = Lang.EN } } }
                            items(lessons[studyLang]!!) { lesson -> LessonCard(lesson) { selected = lesson } }
                        }
                        2 -> {
                            item {
                                Text(t[2], fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                Text(if (uiLang == Lang.AR) "اختر الإجابة الصحيحة" else if (uiLang == Lang.FR) "Choisissez la bonne réponse" else "Choose the correct answer")
                                Text(if (studyLang == Lang.EN) "She ___ to school every day." else if (studyLang == Lang.FR) "Elle ___ français chaque jour." else "هو ___ إلى المدرسة كل يوم.")
                                listOf("go", "goes", "going").forEachIndexed { i, s ->
                                    OutlinedButton(onClick = { answer = i }, modifier = Modifier.fillMaxWidth()) { Text(s) }
                                }
                                if (answer >= 0) Text(if (answer == 1) (if (uiLang == Lang.AR) "أحسنت! إجابة صحيحة." else "Correct! Well done.") else (if (uiLang == Lang.AR) "حاول مرة أخرى. الإجابة الصحيحة: goes." else "Try again. Correct answer: goes."), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                        }
                        3 -> {
                            item { Text(t[3], fontSize = 24.sp, fontWeight = FontWeight.Bold); Text(if (uiLang == Lang.AR) "قاموس مصغّر — أمثلة أساسية" else "Mini dictionary — basic examples") }
                            val words = listOf("book — كتاب — livre", "learn — يتعلّم — apprendre", "school — مدرسة — école", "friend — صديق — ami", "beautiful — جميل — beau / belle")
                            items(words) { word -> Card(Modifier.fillMaxWidth()) { Text(word, Modifier.padding(16.dp), fontWeight = FontWeight.Medium) } }
                        }
                        else -> {
                            item { Text(t[4], fontSize = 24.sp, fontWeight = FontWeight.Bold); Text("$completed / 20"); LinearProgressIndicator(progress = { (completed / 20f).coerceAtMost(1f) }, modifier = Modifier.fillMaxWidth()); Text(if (uiLang == Lang.AR) "واصل التعلّم يومياً لإتقان اللغات الثلاث." else "Keep learning every day to master all three languages.") }
                        }
                    }
                    item { Text(t[9], fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant); Spacer(Modifier.height(10.dp)) }
                }
            }
        }
    }
}

@Composable
private fun LanguageMenu(current: Lang, onChange: (Lang) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }, contentPadding = PaddingValues(horizontal = 10.dp)) { Text(when(current) { Lang.AR -> "العربية"; Lang.FR -> "FR"; Lang.EN -> "EN" }) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            listOf(Lang.AR, Lang.FR, Lang.EN).forEach { lang ->
                DropdownMenuItem(text = { Text(when(lang) { Lang.AR -> "العربية"; Lang.FR -> "Français"; Lang.EN -> "English" }) }, onClick = { onChange(lang); expanded = false })
            }
        }
    }
}

@Composable
private fun LanguageChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(selected = selected, onClick = onClick, label = { Text(label, fontSize = 11.sp) })
}

@Composable
private fun LessonCard(lesson: Lesson, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text(lesson.title, fontWeight = FontWeight.Bold, fontSize = 17.sp); Text(lesson.level, color = MaterialTheme.colorScheme.primary, fontSize = 12.sp) }
            Icon(Icons.Default.ChevronRight, contentDescription = null)
        }
    }
}
