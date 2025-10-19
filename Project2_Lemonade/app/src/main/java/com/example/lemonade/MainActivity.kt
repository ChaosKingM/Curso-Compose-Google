package com.example.lemonade

import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Lemonade()
            }
        }
    }
}

@Composable
fun ImageAndText(modifier: Modifier = Modifier) {
    var number by remember { mutableStateOf(0) }
    var squeeze by remember { mutableStateOf(0) }
    var randomNumber by remember { mutableStateOf(0) }

    fun change() {
        if (number == 4) number = 0
        if (number == 1 && randomNumber == 0) randomNumber = (2..4).random()

        if (number != 1) {
            number ++
        } else if (squeeze == randomNumber) {
            squeeze = 0
            number ++
        } else {
            squeeze ++
        }
        Log.d("change", "number: $number, squeeze: $squeeze, randNum: $randomNumber")
    }

    val (screen, text, descriptiveText) = when(number) {
        0 -> Triple(
            R.drawable.lemon_tree,
            R.string.lemon_tree,
            R.string.img_lemon_tree
                )
        1 ->Triple(
            R.drawable.lemon_squeeze,
            R.string.lemon,
            R.string.img_lemon_tree
        )
        2 -> Triple(
            R.drawable.lemon_drink,
            R.string.lemonade,
            R.string.img_lemonade
        )
        else -> Triple(
            R.drawable.lemon_restart,
            R.string.empty_glass,
            R.string.img_empty_glass
        )
    }


    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clickable(onClick = {change()})
    ) {

        Box(
            modifier = Modifier
                .background(Color(195,236,210), shape = RoundedCornerShape(16.dp))
                .border(width = 2.dp, brush = SolidColor(Color(105, 205, 216)), shape = RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Image(
                painter = painterResource(screen),
                contentDescription =  stringResource(descriptiveText),
            )
        }


        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(text),
            fontSize = 18.sp)
    }
}

@Composable
fun TopLabel(modifier: Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .background(Color(249,228,76))
            .padding(16.dp)
            .padding(top = 16.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun Lemonade() {
    LemonadeTheme {
        TopLabel(modifier = Modifier.fillMaxWidth())
        ImageAndText(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(Alignment.Center)
        )
    }
}