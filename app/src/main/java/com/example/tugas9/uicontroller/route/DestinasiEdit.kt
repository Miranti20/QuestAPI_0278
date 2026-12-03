package com.example.tugas9.uicontroller.route

import com.example.tugas9.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes: Int = R.string.edit_siswa

    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}