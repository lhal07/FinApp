package br.dev.stormborn.finapp
import android.os.Parcelable
import kotlinx.parcelize.Parcelize


@Parcelize
data class Cadastro(
    var description: String,
    var value: Double,
    var isCredit: Boolean
) : Parcelable
