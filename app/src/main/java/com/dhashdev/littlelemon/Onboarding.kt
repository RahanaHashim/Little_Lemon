package com.dhashdev.littlelemon

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dhashdev.littlelemon.ui.theme.LittleLemonDarkGray
import com.dhashdev.littlelemon.ui.theme.LittleLemonGreen
import com.dhashdev.littlelemon.ui.theme.LittleLemonWhite
import com.dhashdev.littlelemon.ui.theme.LittleLemonYellow

@Composable
fun Onboarding(onRegister:(firstName: String, lastName: String, email: String) -> Unit = { _,_,_ ->}) {

    val (firstName, setFirstName) = remember { mutableStateOf("") }
    val (lastName, setLastName) = remember { mutableStateOf("") }
    val (email, setEmail) = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LittleLemonWhite)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //------------------Header: Logo ---------------------------
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Little Lemon Logo",
                modifier = Modifier.height(50.dp)
            )
        }
        // ── Hero Banner ───────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(LittleLemonGreen)
                .padding(vertical = 40.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Let's get to know you",
                color = LittleLemonWhite,
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // ── Personal Information Section ──────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Personal information",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = LittleLemonDarkGray
            )

            // First Name
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "First name",
                    fontSize = 12.sp,
                    color = LittleLemonDarkGray
                )
                OutlinedTextField(
                    value = firstName,
                    onValueChange = { setFirstName(it) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LittleLemonGreen,
                        unfocusedBorderColor = LittleLemonDarkGray
                    )
                )
            }

            // Last Name
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Last name",
                    fontSize = 12.sp,
                    color = LittleLemonDarkGray
                )
                OutlinedTextField(
                    value = lastName,
                    onValueChange = { setLastName(it)},
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LittleLemonGreen,
                        unfocusedBorderColor = LittleLemonDarkGray
                    )
                )
            }

            // Email
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Email",
                    fontSize = 12.sp,
                    color = LittleLemonDarkGray
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = {setEmail(it)},
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LittleLemonGreen,
                        unfocusedBorderColor = LittleLemonDarkGray
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Register Button ───────────────────────────────────────
            Button(
                onClick = { onRegister(firstName, lastName, email) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LittleLemonYellow,
                    contentColor = LittleLemonDarkGray
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = "Register",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
// ── Preview ───────────────────────────────────────────────────────────────────
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OnboardingPreview() {
    MaterialTheme {
        Onboarding()
    }
}