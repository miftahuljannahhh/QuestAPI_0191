package com.example.pertemuan11.uicontroller.route

import com.example.pertemuan11.R

object DestinasiEdit {

    object DestinasiDetail: DestinasiNavigasi {
        override val route = "item_edit"
        override val titleRes = "Edit Siswa"
        const val itemIdArg = "idSiswa"

        val routeWithArgs = "$route/{$itemIdArg}"
    }
}