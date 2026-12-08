package com.example.ucp2pam.uicontroller.route

import com.example.ucp2pam.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_hewan"
    override val titleRes = R.string.edit_hewan

    // Argumen id hewan pada route
    const val itemIdArg = "idHewan"
    val routeWithArgs = "$route/{$itemIdArg}"
}