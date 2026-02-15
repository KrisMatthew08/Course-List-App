package com.example.deximo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// 1. Data Model
data class Course(
    val title: String,
    val courseCode: String,
    @DrawableRes val imageResourceId: Int
)

// 2. Data Source
class CourseDataSource {
    fun loadCourses(): List<Course> {
        return listOf(
            Course("Engineering Management", "EMGT100", R.drawable.images1),
            Course("Environmental Science and Engineering", "EENV102", R.drawable.images2),
            Course("Mobile Application Development (Laboratory)", "CPE144L", R.drawable.images3),
            Course("Project Management (Lab)", "EMGT100L", R.drawable.images4),
            Course("Software Design", "CPE107-1", R.drawable.images5),
            Course("Software Design (Laboratory)", "CPE107L-1", R.drawable.images6),
            Course("Gender and Society", "SS086", R.drawable.images7),
            Course("CCNA Routing and Switching 1(Paired)", "NETA172P-1", R.drawable.images8)
        )
    }
}

// 3. Main Activity
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CourseApp()
                }
            }
        }
    }
}

// 4. UI Components
@Composable
fun CourseApp() {
    val courses = CourseDataSource().loadCourses()
    CourseList(courseList = courses)
}

@Composable
fun CourseList(courseList: List<Course>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(courseList) { course ->
            CourseCard(
                course = course,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun CourseCard(course: Course, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column {
            Image(
                painter = painterResource(course.imageResourceId),
                contentDescription = course.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = course.courseCode,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = course.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}