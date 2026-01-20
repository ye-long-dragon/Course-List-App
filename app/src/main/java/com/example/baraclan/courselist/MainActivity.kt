package com.example.baraclan.courselist

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.example.baraclan.courselist.R
import com.example.baraclan.courselist.models.Topic
import com.example.baraclan.courselist.data.Datasource
import com.example.baraclan.courselist.ui.theme.*

import androidx.activity.enableEdgeToEdge
import androidx.annotation.IntegerRes
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            CourseTheme{
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    CourseListApp()
                }

            }

        }
    }
}

@Composable
fun CourseListApp(){
    val layoutDirection = LocalLayoutDirection.current
    Surface(
        modifier = Modifier // <--- FIXED: Parameter name changed from 'Modifier' to 'modifier'
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection),
            ),
    ) {
        CourseList(
            topicList = Datasource.loadTopics()
        )
    }
}

@Composable
fun CourseList(topicList: List<Topic>, modifier: Modifier = Modifier){
    LazyVerticalGrid(
        // Define the number of columns. GridCells.Fixed(2) means exactly two columns.
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        // Add content padding around the entire grid
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        // Add spacing between the grid items (cards)
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Iterate over your list of topics and create a CourseCard for each
        items(topicList) { topic ->
            CourseCard(topic) // Your CourseCard Composable goes here
        }
    }
}

@Composable
fun CourseCard(topic:Topic, modifier: Modifier = Modifier){
   Card(modifier = modifier){
       Row{
           Image(
               painter = painterResource(topic.imageResourceId),
               contentDescription = stringResource(topic.stringResourceId),
               modifier = Modifier
               .height(68.dp)
               .width(68.dp),
               contentScale = ContentScale.Crop
           )
           Column(
               modifier = Modifier
                   .padding(
                       start = 16.dp,
                       top = 16.dp,
                       end = 16.dp
                   )
           ) {
               Text(
                   text = stringResource(topic.stringResourceId),
                   modifier = Modifier
                   .padding(
                       top = 8.dp
                   ),
                   textAlign = TextAlign.Center,
                   fontSize = 14.sp
               )
               Row {
                   Image(
                        painter = painterResource(R.drawable.dots),
                       contentDescription = stringResource(topic.stringResourceId),
                       modifier = Modifier
                           .padding(
                               end = 16.dp
                           )
                           .height(20.dp)
                           .width(20.dp)
                       )

                   Text(
                       text = topic.intCardId.toString(),
                       modifier = Modifier.padding(start = 8.dp),
                       style = MaterialTheme.typography.labelSmall
                   )
               }

           }
       }
   }
}

@Preview
@Composable
private fun CourseCardPreview(){
    CourseCard(Topic(R.string.architecture,16,R.drawable.architecture))
}