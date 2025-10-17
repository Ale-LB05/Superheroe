package com.example.superheroes.model

import com.example.superheroes.R

object HeroesRepository {
    val heroes = listOf(
        Hero(
            nameRes = R.string.hero1,
            descriptionRes = R.string.description1,
            imageRes = R.drawable.scarletwitch
        ),
        Hero(
            nameRes = R.string.hero2,
            descriptionRes = R.string.description2,
            imageRes = R.drawable.vision
        ),
        Hero(
            nameRes = R.string.hero3,
            descriptionRes = R.string.description3,
            imageRes = R.drawable.ladydead
        ),
        Hero(
            nameRes = R.string.hero4,
            descriptionRes = R.string.description4,
            imageRes = R.drawable.jean
        ),
        Hero(
            nameRes = R.string.hero5,
            descriptionRes = R.string.description5,
            imageRes = R.drawable.ironman
        ),
        Hero(
            nameRes = R.string.hero6,
            descriptionRes = R.string.description6,
            imageRes = R.drawable.doctor_strange
        ),
        Hero(
            nameRes = R.string.hero7,
            descriptionRes = R.string.description7,
            imageRes = R.drawable.agahta
        ),
        Hero(
            nameRes = R.string.hero8,
            descriptionRes = R.string.description8,
            imageRes = R.drawable.magneto
        ),
        Hero(
            nameRes = R.string.hero9,
            descriptionRes = R.string.description9,
            imageRes = R.drawable.black_widow
        ),
        Hero(
            nameRes = R.string.hero10,
            descriptionRes = R.string.description10,
            imageRes = R.drawable.susan
        ),
        Hero(
            nameRes = R.string.hero11,
            descriptionRes = R.string.description11,
            imageRes = R.drawable.spiderman
        )
    )
}