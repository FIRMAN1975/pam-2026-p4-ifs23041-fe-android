package org.delcom.pam_p4_ifs23041.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23041.R
import org.delcom.pam_p4_ifs23041.helper.AlertHelper
import org.delcom.pam_p4_ifs23041.helper.AlertState
import org.delcom.pam_p4_ifs23041.helper.AlertType
import org.delcom.pam_p4_ifs23041.helper.ConstHelper
import org.delcom.pam_p4_ifs23041.helper.RouteHelper
import org.delcom.pam_p4_ifs23041.helper.SuspendHelper
import org.delcom.pam_p4_ifs23041.helper.SuspendHelper.SnackBarType
import org.delcom.pam_p4_ifs23041.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs23041.helper.ToolsHelper.uriToMultipart
import org.delcom.pam_p4_ifs23041.network.fruits.data.ResponseFruitData
import org.delcom.pam_p4_ifs23041.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23041.ui.components.LoadingUI
import org.delcom.pam_p4_ifs23041.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23041.ui.viewmodels.FruitActionUIState
import org.delcom.pam_p4_ifs23041.ui.viewmodels.FruitViewModel

@Composable
fun FruitsAddScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    fruitViewModel: FruitViewModel
) {
    // Ambil data dari viewmodel
    val uiStateFruit by fruitViewModel.uiState.collectAsState()

    var isLoading by remember { mutableStateOf(false) }
    var tmpFruit by remember { mutableStateOf<ResponseFruitData?>(null) }

    LaunchedEffect(Unit) {
        // Reset status fruit action
        uiStateFruit.fruitAction = FruitActionUIState.Loading
    }

    // Simpan data
    fun onSave(
        context: Context,
        nama: String,
        nama_latin : String,
        deskripsi: String,
        warna: String,
        musim_panen: String,
        file: Uri
    ) {
        isLoading = true

        tmpFruit = ResponseFruitData(
            nama = nama,
            nama_latin = nama_latin,
            deskripsi = deskripsi,
            warna = warna,
            musim_panen = musim_panen,
            id = "",
            createdAt = "",
            updatedAt = ""
        )

        val namaBody = nama.toRequestBodyText()
        val namaLatinBody = nama_latin.toRequestBodyText()
        val deskripsiBody = deskripsi.toRequestBodyText()
        val warnaBody = warna.toRequestBodyText()
        val musimPanenBody = musim_panen.toRequestBodyText()

        val filePart = uriToMultipart(context, file, "file")

        fruitViewModel.postFruit(
            nama = namaBody,
            nama_latin = namaLatinBody,
            deskripsi = deskripsiBody,
            warna = warnaBody,
            musim_panen = musimPanenBody,
            file = filePart,
        )
    }

    LaunchedEffect(uiStateFruit.fruitAction) {
        when (val state = uiStateFruit.fruitAction) {
            is FruitActionUIState.Success -> {
                SuspendHelper.showSnackBar(
                    snackbarHost = snackbarHost,
                    type = SnackBarType.SUCCESS,
                    message = state.message
                )
                RouteHelper.to(
                    navController,
                    ConstHelper.RouteNames.Fruits.path,
                    true
                )
                isLoading = false
            }
            is FruitActionUIState.Error -> {
                SuspendHelper.showSnackBar(
                    snackbarHost = snackbarHost,
                    type = SnackBarType.ERROR,
                    message = state.message
                )
                isLoading = false
            }
            else -> {}
        }
    }

    // Tampilkan halaman loading
    if (isLoading) {
        LoadingUI()
        return
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar
        TopAppBarComponent(
            navController = navController,
            title = "Tambah Data",
            showBackButton = true,
        )
        // Content
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            FruitsAddUI(
                tmpFruit = tmpFruit,
                onSave = ::onSave
            )
        }
        // Bottom Nav
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun FruitsAddUI(
    tmpFruit: ResponseFruitData?,
    onSave: (
        Context,
        String,
        String,
        String,
        String,
        String,
        Uri
    ) -> Unit
) {
    val alertState = remember { mutableStateOf(AlertState()) }

    var dataFile by remember { mutableStateOf<Uri?>(null) }
    var dataNama by remember { mutableStateOf(tmpFruit?.nama ?: "") }
    var dataNamaLatin by remember { mutableStateOf(tmpFruit?.nama_latin ?: "") }
    var dataDeskripsi by remember { mutableStateOf(tmpFruit?.deskripsi ?: "") }
    var dataWarna by remember { mutableStateOf(tmpFruit?.warna ?: "") }
    var dataMusimPanen by remember { mutableStateOf(tmpFruit?.musim_panen ?: "") }
    val context = LocalContext.current


    // Focus manager
    val focusManager = LocalFocusManager.current

    val deskripsiFocus = remember { FocusRequester() }
    val manfaatFocus = remember { FocusRequester() }
    val efekFocus = remember { FocusRequester() }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        dataFile = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // File Gambar
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .clickable {
                        imagePicker.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                if (dataFile != null) {
                    AsyncImage(
                        model = dataFile,
                        contentDescription = "Pratinjau Gambar",
                        placeholder = painterResource(R.drawable.img_placeholder),
                        error = painterResource(R.drawable.img_placeholder),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = "Pilih Gambar",
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Tap untuk mengganti gambar",
                style = MaterialTheme.typography.bodySmall
            )
        }

        // Nama
        OutlinedTextField(
            value = dataNama,
            onValueChange = { dataNama = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                cursorColor = MaterialTheme.colorScheme.primaryContainer,
                unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            label = {
                Text(
                    text = "Nama",
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            },
            modifier = Modifier
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { deskripsiFocus.requestFocus() }
            ),
        )

        // Nama Latin
        OutlinedTextField(
            value = dataNamaLatin,
            onValueChange = { dataNamaLatin = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                cursorColor = MaterialTheme.colorScheme.primaryContainer,
                unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            label = {
                Text(
                    text = "Nama Latin",
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            },
            modifier = Modifier
                .fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { deskripsiFocus.requestFocus() }
            ),
        )

        // Deskripsi
        OutlinedTextField(
            value = dataDeskripsi,
            onValueChange = { dataDeskripsi = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                cursorColor = MaterialTheme.colorScheme.primaryContainer,
                unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            label = {
                Text(
                    text = "Deskripsi",
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .focusRequester(deskripsiFocus),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { manfaatFocus.requestFocus() }
            ),
            maxLines = 5,
            minLines = 3
        )

        // Warna
        OutlinedTextField(
            value = dataWarna,
            onValueChange = { dataWarna = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                cursorColor = MaterialTheme.colorScheme.primaryContainer,
                unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            label = {
                Text(
                    text = "Warna Buah",
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .focusRequester(manfaatFocus),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { efekFocus.requestFocus() }
            ),
            maxLines = 5,
            minLines = 3
        )

        // Musim Panen
        OutlinedTextField(
            value = dataMusimPanen,
            onValueChange = { dataMusimPanen = it },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                unfocusedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                focusedBorderColor = MaterialTheme.colorScheme.primaryContainer,
                cursorColor = MaterialTheme.colorScheme.primaryContainer,
                unfocusedBorderColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            label = {
                Text(
                    text = "Musim Panen",
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .focusRequester(efekFocus),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus() // menutup keyboard
                }
            ),
            maxLines = 5,
            minLines = 3
        )

        Spacer(modifier = Modifier.height(64.dp))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Floating Action Button
        FloatingActionButton(
            onClick = {
                if (dataFile != null) {

                    if(dataNama.isEmpty()) {
                        AlertHelper.show(
                            alertState,
                            AlertType.ERROR,
                            "Nama tidak boleh kosong!"
                        )
                        return@FloatingActionButton
                    }

                    if(dataNamaLatin.isEmpty()) {
                        AlertHelper.show(
                            alertState,
                            AlertType.ERROR,
                            "Nama Latin tidak boleh kosong!"
                        )
                        return@FloatingActionButton
                    }

                    if(dataDeskripsi.isEmpty()) {
                        AlertHelper.show(
                            alertState,
                            AlertType.ERROR,
                            "Deskripsi tidak boleh kosong!"
                        )
                        return@FloatingActionButton
                    }

                    if(dataWarna.isEmpty()) {
                        AlertHelper.show(
                            alertState,
                            AlertType.ERROR,
                            "Informasi warna tidak boleh kosong!"
                        )
                        return@FloatingActionButton
                    }

                    if(dataMusimPanen.isEmpty()) {
                        AlertHelper.show(
                            alertState,
                            AlertType.ERROR,
                            "Informasi musimPanen samping tidak boleh kosong!"
                        )
                        return@FloatingActionButton
                    }

                    onSave(
                        context,
                        dataNama,
                        dataNamaLatin,
                        dataDeskripsi,
                        dataWarna,
                        dataMusimPanen,
                        dataFile!!
                    )
                } else {
                    AlertHelper.show(
                        alertState,
                        AlertType.ERROR,
                        "Gambar tidak boleh kosong!"
                    )
                    return@FloatingActionButton
                }

            },
            modifier = Modifier
                .align(Alignment.BottomEnd) // pojok kanan bawah
                .padding(16.dp) // jarak dari tepi
            ,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) {
            Icon(
                imageVector = Icons.Default.Save,
                contentDescription = "Simpan Data"
            )
        }
    }

    if (alertState.value.isVisible) {
        AlertDialog(
            onDismissRequest = {
                AlertHelper.dismiss(alertState)
            },
            title = {
                Text(alertState.value.type.title)
            },
            text = {
                Text(alertState.value.message)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        AlertHelper.dismiss(alertState)
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun PreviewFruitsAddUI() {
//    DelcomTheme {
//        FruitsAddUI(
//            fruits = DummyData.getFruitsAddData(),
//            onOpen = {}
//        )
//    }
}