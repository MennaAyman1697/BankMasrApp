package com.example.bankmasr

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import java.util.Locale

@Composable
fun SetStatusBarColor(color: Color, darkIcons: Boolean = true) {
    val view = androidx.compose.ui.platform.LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = color.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkIcons
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                LoginScreen()
            }
        }
    }
}

@SuppressLint("LocalContextConfigurationRead")
@Composable
fun LoginScreen(
    isArabicState: MutableState<Boolean> = remember { mutableStateOf(false) },
    onLoginClick: (String, String) -> Unit = { _, _ -> }
) {
    val context = LocalContext.current
    var isArabic by isArabicState

    val locale = remember(isArabic) { Locale(if (isArabic) "ar" else "en") }
    val config = remember(locale) {
        Configuration(context.resources.configuration).apply {
            setLocale(locale)
            setLayoutDirection(locale)
        }
    }

    val localizedContext = remember(locale) {
        context.createConfigurationContext(config)
    }
    CompositionLocalProvider(
        LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
    ) {
        SetStatusBarColor(color = Color.White, darkIcons = true)

        var username by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }
        val isLoginEnabled = username.isNotBlank() && password.isNotBlank()



        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bm_icon),
                    contentDescription = null,
                    modifier = Modifier.size(120.dp)
                )

                Text(
                    text = if (isArabic) "EN" else "العربية",
                    modifier = Modifier
                        .clickable {
                            isArabic = !isArabic
                        },
                    color = Color.Red,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            val resources = localizedContext.resources

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text(resources.getString(R.string.username)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text(resources.getString(R.string.password)) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Image(
                            painter = painterResource(
                                id = if (passwordVisible) R.drawable.is_visible else R.drawable.invisable
                            ),
                            contentDescription = if (passwordVisible) "Hide password" else "Show password"
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = resources.getString(R.string.forgot_password),
                textDecoration = TextDecoration.Underline,
                color = Color.Black,
                fontSize = 13.sp,
                modifier = Modifier
                    .align(if (isArabic) Alignment.End else Alignment.Start)
                    .padding(top = 16.dp)
            )
            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { onLoginClick(username, password) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                enabled = isLoginEnabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isLoginEnabled) Color(0xFFEE7677) else Color(0xFFEDDADA),
                    disabledContainerColor = Color(0xFFEDDADA)
                )
            ) {
                Text(
                    text = resources.getString(R.string.login),
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }


            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 8.dp)
            ) {
                Text(
                    text = resources.getString(R.string.need_help),
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = resources.getString(R.string.contact_us),
                    fontSize = 12.sp,
                    color = Color.Red,
                    fontWeight = FontWeight.Bold,
                    textDecoration = TextDecoration.Underline
                )
            }

            Divider(
                color = Color.LightGray,
                thickness = 1.dp,
                modifier = Modifier.padding(top = 42.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                val items = listOf(
                    Pair(R.drawable.our_products, R.string.our_products),
                    Pair(R.drawable.exchange_rate, R.string.exchange_rate),
                    Pair(R.drawable.security_tips, R.string.security_tips),
                    Pair(R.drawable.nearest_branch_or_atm, R.string.nearest_branch_or_atm)
                )

                items.forEach { (icon, textRes) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = icon),
                            contentDescription = null,
                            modifier = Modifier.size(60.dp),
                            contentScale = ContentScale.Crop
                        )
                        Text(
                            resources.getString(textRes),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}
