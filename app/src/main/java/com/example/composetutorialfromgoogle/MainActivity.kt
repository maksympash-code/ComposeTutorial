package com.example.composetutorialfromgoogle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composetutorialfromgoogle.ui.theme.ComposeTutorialFromGoogleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ComposeTutorialFromGoogleTheme {
                Conversation(SampleData.conversationSample)
            }
        }

    }
}

@Composable
fun MessageCard(msg: Message) {

    var isExpanded by remember { mutableStateOf(false) }

    val surfaceColor by animateColorAsState (
        targetValue = if (isExpanded)
            MaterialTheme.colorScheme.primary
        else
            MaterialTheme.colorScheme.surface,
        label = "surfaceColor"
    )

    Row(modifier = Modifier.padding(16.dp)) {
        Image(
            painter = painterResource(R.drawable.img),
            contentDescription = "My avatar",
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                )
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = msg.author,
                color = MaterialTheme.colorScheme.tertiary,
                style = MaterialTheme.typography.titleMedium,
            )

            Surface(
                shape = MaterialTheme.shapes.medium,
                tonalElevation = 2.dp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .clickable { isExpanded = !isExpanded }
                    .animateContentSize()
            ) {
                Text(
                    modifier = Modifier.padding(12.dp),
                    text = msg.msg,
                    style = MaterialTheme.typography.bodyMedium,

                    maxLines = if (isExpanded) Int.MAX_VALUE else 1
                )
            }


        }
    }


}

@Preview
@Composable
fun PreviewMessageCard() {
    ComposeTutorialFromGoogleTheme {
        Surface {
            MessageCard(Message("Android", "JetpackCompose"))
        }
    }

}

@Preview
@Composable
fun PreviewDarkThemeMessageCard() {
    ComposeTutorialFromGoogleTheme(darkTheme = true){
        Surface {
            MessageCard(Message("Android", "JetpackCompose"))
        }
    }
}

@Composable
fun Conversation(messages: List<Message>){
    LazyColumn {
        items(messages) {message ->
            MessageCard(message)
        }
    }
}

@Preview
@Composable
fun PreviewConversation() {
    ComposeTutorialFromGoogleTheme {
        Conversation(SampleData.conversationSample)
    }
}




