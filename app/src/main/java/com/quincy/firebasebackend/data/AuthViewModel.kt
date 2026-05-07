package com.quincy.firebasebackend.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
//import com.google.firebase.firestore.auth.User
import com.quincy.firebasebackend.models.User
import com.quincy.firebasebackend.navigation.ROUTE_HOME
import com.quincy.firebasebackend.navigation.ROUTE_LOGIN

class AuthViewModel(var navController: NavHostController, var context: Context) {

    val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    fun signup(firstname: String, lastname: String, email: String, password: String) {
        if (firstname.isBlank() || lastname.isBlank() || email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
                if (it.isSuccessful) {
                    val userdata =
                        User(firstname, lastname, email, password, mAuth.currentUser!!.uid)
                    val regRef = FirebaseDatabase.getInstance().getReference()
                        .child("Users/" + mAuth.currentUser!!.uid)
                    regRef.setValue(userdata).addOnCompleteListener {
                        if (it.isSuccessful) {
                            Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show()
                            navController.navigate(ROUTE_LOGIN)
                        } else {
                            Toast.makeText(
                                context,
                                "Registration Failed" + it.exception!!.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            }
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        } else {
            mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                    navController.navigate(ROUTE_HOME)
                } else {
                    Toast.makeText(context, "Login Failed: " + it.exception!!.message, Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }

    fun isloggedIn(): Boolean {
        return mAuth.currentUser != null
    }

    fun signout() {}
}


@Preview
@Composable
private fun Signupprev() {
//    signup()
    AuthViewModel(NavHostController(LocalContext.current), LocalContext.current)
}
