package com.example.composetutorialfromgoogle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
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
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    MessageCard(Message("Android", "JetpackCompose"))
                }
            }
        }

    }
}

@Composable
fun MessageCard(msg: Message) {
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
                color = MaterialTheme.colorScheme.primary
            ) {
                Text(
                    modifier = Modifier.padding(12.dp),
                    text = msg.msg,
                    style = MaterialTheme.typography.bodyMedium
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


