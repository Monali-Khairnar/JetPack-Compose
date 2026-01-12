package com.example.demoprofileapplication

import android.graphics.fonts.FontStyle.FONT_WEIGHT_BOLD
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.demoprofileapplication.ui.theme.DemoProfileApplicationTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoProfileApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Profile()
                }
            }
        }
    }
}

@Preview
@Composable
fun Profile() {
    val followerList = listOf<Follower>(
        Follower(R.drawable.avatar_5, "Jayden"),
        Follower(R.drawable.avatar_2, "Hunter"),
        Follower(R.drawable.avatar_8, "Ethel"),
        Follower(R.drawable.avatar_5, "Bob"),
        Follower(R.drawable.avatar_2, "Ophelia"),
        Follower(R.drawable.avatar_8, "Scott"),
        Follower(R.drawable.avatar_5, "Dan"),
        Follower(R.drawable.avatar_8, "Jorden"),
    )
    val postList = listOf<Int>(
        R.drawable.post1,
        R.drawable.post2,
        R.drawable.post3,
        R.drawable.post4,
        R.drawable.post5,
        R.drawable.post6,
        R.drawable.post7
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column() {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.15f)
                    .background(Color.DarkGray)
                    .statusBarsPadding()
                    .padding(10.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_back),
                    contentDescription = "Back",
                    tint = Color.White
                )
                Icon(
                    painter = painterResource(R.drawable.ic_edit),
                    contentDescription = "Edit",
                    modifier = Modifier.align(Alignment.TopEnd),
                    tint = Color.White
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .background(Color.LightGray)
            )
        }

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 100.dp),
                    colors = CardDefaults.cardColors(Color.White),
                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(top = 120.dp, bottom = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Emma Phillips",
                            textAlign = TextAlign.Center,
                            fontSize = 20.sp,
                            color = Color.Black,
                            fontStyle = FontStyle.Normal,
                            fontFamily = FontFamily.Default,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(5.dp))

                        Text(
                            text = "Los Angeles, CA",
                            textAlign = TextAlign.Center,
                            fontSize = 14.sp,
                            fontStyle = FontStyle.Normal,
                            color = Color.DarkGray
                        )

                        Spacer(modifier = Modifier.height(5.dp))

                        Text(
                            text = "I am positive person. I love to travel and eat.\n Always available to chat",
                            textAlign = TextAlign.Center,
                            fontSize = 16.sp,
                            fontStyle = FontStyle.Normal,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(30.dp))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(R.drawable.ic_sms),
                                contentDescription = "Message",
                                tint = colorResource(R.color.blue),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .border(1.dp, color = Color.LightGray, shape = CircleShape)
                                    .padding(12.dp)
                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Button(
                                onClick = {},
                                colors = ButtonDefaults.buttonColors(colorResource(R.color.blue)),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier
                                    .padding(10.dp)
                                    .width(160.dp)
                                    .height(40.dp)
                            ) {
                                Text(text = "Follow", color = Color.White)
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            Icon(
                                painter = painterResource(R.drawable.ic_share),
                                contentDescription = "Share",
                                tint = colorResource(R.color.blue),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .border(1.dp, color = Color.LightGray, shape = CircleShape)
                                    .padding(10.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(30.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "870",
                                    fontSize = 16.sp,
                                    fontStyle = FontStyle.Normal,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Following",
                                    fontSize = 14.sp,
                                    fontStyle = FontStyle.Normal,
                                    color = Color.DarkGray
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .height(32.dp)
                                    .width(1.dp)
                                    .background(Color.LightGray)
                            )

                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "120K",
                                    fontSize = 16.sp,
                                    fontStyle = FontStyle.Normal,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Followers",
                                    fontSize = 14.sp,
                                    fontStyle = FontStyle.Normal,
                                    color = Color.DarkGray
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .height(32.dp)
                                    .width(1.dp)
                                    .background(Color.LightGray)
                            )

                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "354K",
                                    fontSize = 16.sp,
                                    fontStyle = FontStyle.Normal,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Likes",
                                    fontSize = 14.sp,
                                    fontStyle = FontStyle.Normal,
                                    color = Color.DarkGray
                                )
                            }
                        }

                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(Color.White),
                    elevation = CardDefaults.cardElevation(8.dp),
                    shape = RectangleShape
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Followers",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = Color.Black

                            )

                            Spacer(modifier = Modifier.weight(1f))

                            Text(
                                text = "View All",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = colorResource(R.color.blue),
                                textAlign = TextAlign.Right,
                            )
                        }

                        LazyRow(
                            contentPadding = PaddingValues(start = 0.dp, end = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(followerList) { follower ->
                                FollowerItem(follower)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(Color.White),
                    elevation = CardDefaults.cardElevation(8.dp),
                    shape = RectangleShape
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(10.dp)
                    ) {
                        Text(
                            text = "Posts",
                            fontWeight = FontWeight.Bold,
                            fontStyle = FontStyle.Normal,
                            fontSize = 14.sp,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            items(postList) { posts ->
                                Box(
                                    modifier = Modifier
                                        .aspectRatio(1f)
                                        .background(Color.LightGray),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(posts),
                                        contentDescription = "Post",
                                        contentScale = ContentScale.Crop
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Image(
                painter = painterResource(R.drawable.ic_user),
                contentDescription = "User",
                modifier = Modifier
                    .size(140.dp)
                    .offset(y = 30.dp)
                    .clip(CircleShape)
                    .zIndex(1f)
            )
        }
    }
}
