package com.example.soundin.models

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object PlaylistRepository {
    private val _playlists = MutableStateFlow(
        listOf(
            Playlist(1,  "V-Rock",              "Classic Rock",     70, "#E91E63", isFavorite = true),
            Playlist(2,  "Flash FM",            "Pop",              45, "#2196F3"),
            Playlist(3,  "Vice City Rap Radio", "Hip Hop",          25, "#FFC107"),
            Playlist(4,  "Stockyard FM",        "Indie / Dance",    37, "#4CAF50"),
            Playlist(5,  "Symphony FM",         "Classical",        16, "#9C27B0"),
            Playlist(6,  "The Chamber 106.6",   "Metal",            28, "#F44336"),
            Playlist(7,  "Vice City FM",        "80s Pop",          71, "#00BCD4"),
            Playlist(8,  "Cocoteo FM",          "Modern Latin",     32, "#FF9800"),
            Playlist(9,  "Radio La Ola",        "Salsa / Tropical", 25, "#009688"),
            Playlist(10, "Emotion 98.3",        "Soft Rock",        35, "#3F51B5"),
            Playlist(11, "Honey FM",            "90s R&B / Soul",   52, "#E040FB"),
            Playlist(12, "Back Country Radio",  "Country",          30, "#795548"),
            Playlist(13, "CircoLoco Records",   "House / Techno",   27, "#607D8B")
        )
    )
    val playlists: StateFlow<List<Playlist>> = _playlists.asStateFlow()

    private val _songs = MutableStateFlow(
        listOf(
            Song(1,  "Love Is a Long Road",   "Tom Petty",         247, 1),  // V-Rock
            Song(2,  "Houdini",               "Dua Lipa",          185, 2),  // Flash FM
            Song(3,  "RHYNO",                 "Travis Scott",      195, 3),  // Vice City Rap Radio
            Song(4,  "One Night/All Night",   "Justice",           276, 4),  // Stockyard FM
            Song(5,  "Symphony No. 5",        "Shostakovich",      645, 5),  // Symphony FM
            Song(6,  "The Trooper",           "Iron Maiden",       252, 6),  // The Chamber 106.6
            Song(7,  "Self Control",          "Laura Branigan",    248, 7),  // Vice City FM
            Song(8,  "MONACO",                "Bad Bunny",         267, 8),  // Cocoteo FM
            Song(9,  "Conga",                 "Miami Sound Machine", 255, 9), // Radio La Ola
            Song(10, "Africa",                "Toto",              295, 10), // Emotion 98.3
            Song(11, "No Scrubs",             "TLC",               214, 11), // Honey FM
            Song(12, "Fast Car",              "Luke Combs",        265, 12), // Back Country Radio
            Song(13, "Miracle",               "Calvin Harris",     186, 13)  // CircoLoco Records
        )
    )
    val songs: StateFlow<List<Song>> = _songs.asStateFlow()

    fun toggleFavorite(playlist: Playlist) {
        _playlists.value = _playlists.value.map{
            if(it.id == playlist.id) it.copy(isFavorite = !it.isFavorite) else it
        }
    }

    fun deletePlaylist(playlist: Playlist) {
        _playlists.value = _playlists.value.filter{it.id != playlist.id}
    }

}
