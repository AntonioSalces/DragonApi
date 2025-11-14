package com.turingalan.pokemon.data.remote.model

data class CharacterListRemote(
    val results: List<CharacterListItemRemote>
)

data class CharacterRemote(
    val id: Long,
    val name: String,
    // val sprites: PokemonSprites,
    // val artwork: PokemonOfficialArtwork
)

data class CharacterListItemRemote (
    val name: String,
    val url: String
)

/*data class PokemonSprites (
    val front_default:String,
    val other: PokemonOtherSprites
)

data class PokemonOtherSprites(
    @SerializedName("official-artwork")
    val officialArtwork: PokemonOfficialArtwork,
)

data class PokemonOfficialArtwork(
    val front_default: String
)
*/