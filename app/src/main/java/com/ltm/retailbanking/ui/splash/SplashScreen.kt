package com.ltm.retailbanking.ui.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ltm.retailbanking.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
  onFinished: () -> Unit
) {
  val alpha = remember { Animatable(0f) }
  val scale = remember { Animatable(0.85f) }

  LaunchedEffect(Unit) {
    alpha.animateTo(1f, animationSpec = tween(durationMillis = 550))
    scale.animateTo(
      targetValue = 1f,
      animationSpec = tween(durationMillis = 500, easing = FastOutSlowInEasing)
    )
    delay(850)
    onFinished()
  }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(Color(0xFF0F3D5E))
      .semantics { contentDescription = "Sterling Crest Bank Splash Screen" },
    contentAlignment = Alignment.Center
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
      modifier = Modifier
        .alpha(alpha.value)
        .scale(scale.value)
    ) {
      Icon(
        painter = painterResource(id = R.drawable.ic_bank_logo),
        contentDescription = "Retail Banking App Logo",
        tint = Color.White,
        modifier = Modifier.size(96.dp)
      )
      Spacer(modifier = Modifier.height(16.dp))
      Text(
        text = "Retail Banking",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.Bold,
        color = Color.White
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = "Everyday Retail Banking",
        style = MaterialTheme.typography.bodyMedium,
        color = Color.White.copy(alpha = 0.8f)
      )
    }
  }
}