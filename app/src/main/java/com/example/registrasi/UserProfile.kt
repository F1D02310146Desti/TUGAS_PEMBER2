package com.example.registrasi

import android.os.Parcel
import android.os.Parcelable

data class UserProfile(
    val namaLengkap: String,
    val nim: String,
    val programStudi: String,
    val jenisKelamin: String,
    val hobi: String
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(namaLengkap)
        parcel.writeString(nim)
        parcel.writeString(programStudi)
        parcel.writeString(jenisKelamin)
        parcel.writeString(hobi)
    }

    override fun describeContents(): Int = 0

    companion object CREATOR : Parcelable.Creator<UserProfile> {
        override fun createFromParcel(parcel: Parcel): UserProfile {
            return UserProfile(parcel)
        }

        override fun newArray(size: Int): Array<UserProfile?> {
            return arrayOfNulls(size)
        }
    }
}