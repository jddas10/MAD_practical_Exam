package com.example.mad_viva   // 🔥 IMPORTANT: same as namespace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.core.tween

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- Colors (Video ke hisaab se) ---
val PrimaryPurple = Color(0xFF673AB7)
val LightPurple = Color(0xFFEFE9F7)
val ActiveDotColor = Color(0xFF4CAF50)
val InactiveDotColor = Color(0xFFF44336)
val StarColor = Color(0xFFFFC107)

// --- Data Models ---

enum class EventType(val label: String) {
    ALL("ALL"),
    KEYNOTE("KEYNOTE"),
    WORKSHOP("WORKSHOP"),
    NETWORKING("NETWORKING")
}

data class Speaker(
    val name: String,
    val title: String,
    val imageResId: Int
)

data class Event(
    val time: String,
    val title: String,
    val type: EventType,
    val detail: String,
    val room: String
)

data class Review(
    val name: String,
    val comment: String,
    val rating: Int,
    val imageResId: Int
)

// --- Helper avatar ---

@Composable
fun PlaceholderAvatar(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(Color(name.hashCode()).copy(alpha = 0.5f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name.first().toString(),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

// --- Sample Data ---

val sampleSpeakers = listOf(
    Speaker("Dr. Emily Chen", "AI Researcher", R.drawable.ic_launcher_foreground),
    Speaker("Jake Wharton", "Android GDE", R.drawable.ic_launcher_foreground),
    Speaker("Sarah Connor", "Security Expert", R.drawable.ic_launcher_foreground),
    Speaker("Alex Smith", "Cloud Architect", R.drawable.ic_launcher_foreground),
)

val sampleEvents = listOf(
    Event("9:00 AM", "Opening Ceremony", EventType.ALL, "Kick-off event with a welcoming speech.", "Room 304 - East Wing"),
    Event("10:00 AM", "The Future of AI", EventType.KEYNOTE, "Keynote by Dr. Emily Chen on Generative AI trends.", "Room 304 - East Wing"),
    Event("11:30 AM", "Kotlin Multiplatform", EventType.WORKSHOP, "Hands-on workshop for mobile developers.", "Room 304 - East Wing"),
    Event("1:00 PM", "Lunch & Connect", EventType.NETWORKING, "Gourmet lunch provided for all attendees.", "Room 304 - East Wing"),
    Event("2:30 PM", "Cloud Scalability", EventType.WORKSHOP, "Scaling your infrastructure on modern cloud providers.", "Room 304 - East Wing"),
    Event("4:00 PM", "Closing Remarks", EventType.ALL, "Summary of the day and future vision.", "Room 304 - East Wing")
)

val sampleReviews = listOf(
    Review("Alice Johnson", "Great event! Well-organized.", 5, R.drawable.ic_launcher_foreground),
    Review("Bob Smith", "Loved the keynote!", 4, R.drawable.ic_launcher_foreground),
    Review("Charlie Davis", "Workshops were crowded.", 3, R.drawable.ic_launcher_foreground),
)

// --- UI Composables ---

@Composable
fun ConferenceHeader() {
    Column(modifier = Modifier.fillMaxWidth()) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(Color.Gray)
        ) {
            // Example if you later add real image:
            // Image(
            //     painter = painterResource(id = R.drawable.conference_stage),
            //     contentDescription = "Conference Stage",
            //     contentScale = ContentScale.Crop,
            //     modifier = Modifier.fillMaxSize()
            // )
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Tech Conference 2025",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Mehsana, Gujarat | 2.5 km away",
                fontSize = 16.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Join us for a deep dive into the future of technology.",
                fontSize = 16.sp,
                color = Color.DarkGray
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(ActiveDotColor)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Live Updates Active",
                    color = ActiveDotColor,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun FeaturedSpeakersSection(speakers: List<Speaker>) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Text(
            text = "Featured Speakers",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(speakers.size) { index ->
                val speaker = speakers[index]
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    PlaceholderAvatar(speaker.name)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = speaker.name,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp
                    )
                    Text(
                        text = speaker.title,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

@Composable
fun EventFilterTab(
    currentType: EventType,
    onTypeSelected: (EventType) -> Unit
) {
    val scrollState = rememberScrollState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EventType.values().forEach { type ->
            val isSelected = type == currentType
            Button(
                onClick = { onTypeSelected(type) },
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = if (isSelected) PrimaryPurple else Color.LightGray.copy(alpha = 0.5f),
                    contentColor = if (isSelected) Color.White else Color.DarkGray
                ),
                shape = RoundedCornerShape(20.dp),
                elevation = ButtonDefaults.elevation(0.dp)
            ) {
                Text(text = type.label, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun ScheduleItem(event: Event) {
    var isExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Divider(color = Color.LightGray, thickness = 1.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.width(70.dp)) {
                Text(
                    text = event.time,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = PrimaryPurple
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = event.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
                Text(
                    text = event.type.label,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            IconButton(onClick = { isExpanded = !isExpanded }) {
                Icon(
                    imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = PrimaryPurple
                )
            }
        }

        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically(animationSpec = tween(300)),
            exit = shrinkVertically(animationSpec = tween(300))
        ) {
            Column(modifier = Modifier.padding(start = 70.dp, bottom = 12.dp)) {
                Text(
                    text = "Detailed Info: ${event.detail}",
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
                Text(
                    text = "Room: ${event.room}",
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
fun ScheduleSection(allEvents: List<Event>) {
    var selectedType by remember { mutableStateOf(EventType.ALL) }

    val filteredEvents = remember(selectedType, allEvents) {
        if (selectedType == EventType.ALL) allEvents
        else allEvents.filter { it.type == selectedType }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Schedule",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
        )

        EventFilterTab(selectedType) { type -> selectedType = type }

        filteredEvents.forEach { event ->
            ScheduleItem(event)
        }
        Divider(color = Color.LightGray, thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
    }
}

@Composable
fun ReviewCard(review: Review) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = 4.dp,
        backgroundColor = Color.White
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PlaceholderAvatar(review.name, modifier = Modifier.size(48.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = review.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Row(modifier = Modifier.padding(vertical = 2.dp)) {
                    repeat(5) { index ->
                        Icon(
                            painter = painterResource(id = android.R.drawable.star_on),
                            contentDescription = null,
                            tint = if (index < review.rating) StarColor else Color.Gray,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(text = review.comment, fontSize = 14.sp, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun ReviewsSection(reviews: List<Review>) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Reviews",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            reviews.forEach { review ->
                ReviewCard(review)
            }
        }
    }
}

@Composable
fun MAD_VIVAApp() {
    val scrollState = rememberScrollState()

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            ConferenceHeader()
            FeaturedSpeakersSection(speakers = sampleSpeakers)
            ScheduleSection(allEvents = sampleEvents)
            ReviewsSection(reviews = sampleReviews)
            Spacer(modifier = Modifier.height(80.dp))
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 24.dp, start = 16.dp, end = 16.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(PrimaryPurple)
                .height(60.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Buy Tickets", color = Color.White, fontWeight = FontWeight.Bold)
            Text(text = "Calendar", color = Color.White.copy(alpha = 0.7f))
        }
    }
}

// --- Activity ---

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colors = MaterialTheme.colors.copy(primary = PrimaryPurple)
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White
                ) {
                    MAD_VIVAApp()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MAD_VIVAAppPreview() {
    MaterialTheme(
        colors = MaterialTheme.colors.copy(primary = PrimaryPurple)
    ) {
        MAD_VIVAApp()
    }
}