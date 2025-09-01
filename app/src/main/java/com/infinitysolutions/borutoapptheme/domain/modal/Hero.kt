package com.infinitysolutions.borutoapptheme.domain.modal

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.infinitysolutions.borutoapptheme.util.Constants.HERO_TABLE_DATABASE
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = HERO_TABLE_DATABASE)
data class Hero(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val name: String,
    val image: String,
    val about: String,
    val rating: Double,
    val power: String,
    val month: String,
    val day: String,
    val family: List<String>,
    val abilities: List<String>,
    val natureTypos: List<String>,
)