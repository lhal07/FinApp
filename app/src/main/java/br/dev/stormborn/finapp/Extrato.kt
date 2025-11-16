package br.dev.stormborn.finapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Extrato(
    val cadastros: MutableList<Cadastro> = mutableListOf()
) : Parcelable
