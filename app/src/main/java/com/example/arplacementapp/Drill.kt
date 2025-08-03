package com.example.arplacementapp

data class Drill(
    val id: String,
    val name: String,
    val description: String,
    val tips: String,
    val imageUrl: String // Dummy image ke liye URL
)

// Dummy data
fun getDummyDrills(): List<Drill> {
    return listOf(
        Drill(
            id = "1",
            name = "Drill 1",
            description = "Yeh pehla drill hai. Iska istemal lakdi mein chhed karne ke liye hota hai.",
            tips = "Drill ko hamesha seedha rakhein. Suraksha ke liye chashma pehne.",
            imageUrl = "https://placehold.co/600x400/orange/white?text=Drill+1"
        ),
        Drill(
            id = "2",
            name = "Drill 2",
            description = "Yeh doosra drill hai. Yeh concrete ke liye behtar hai.",
            tips = "Concrete ke liye hammer mode ka istemal karein. Sahi drill bit chunein.",
            imageUrl = "https://placehold.co/600x400/blue/white?text=Drill+2"
        ),
        Drill(
            id = "3",
            name = "Drill 3",
            description = "Yeh teesra drill hai, chote aur naazuk kaamo ke liye.",
            tips = "Dheemi speed par shuru karein. Zyada dabab na dalein.",
            imageUrl = "https://placehold.co/600x400/green/white?text=Drill+3"
        )
    )
}
