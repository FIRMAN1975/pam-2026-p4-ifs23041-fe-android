package org.delcom.pam_p4_ifs23041

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import dagger.hilt.android.AndroidEntryPoint
import org.delcom.pam_p4_ifs23041.ui.UIApp
import org.delcom.pam_p4_ifs23041.ui.theme.DelcomTheme
import org.delcom.pam_p4_ifs23041.ui.viewmodels.FruitViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val fruitViewModel: FruitViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DelcomTheme {
                UIApp(
                    fruitViewModel = fruitViewModel
                )
            }
        }
    }
}