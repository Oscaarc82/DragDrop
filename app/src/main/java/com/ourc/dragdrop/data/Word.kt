package com.ourc.dragdrop.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class Word(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val text: String,           // Ejemplo: "MAMÁ"
    val category: String,       // Ejemplo: "familia", "animales", "colores"
    val imageUrl: String,       // URL o nombre del recurso drawable
    val difficulty: Int = 1     // 1=fácil, 2=medio, 3=difícil
)