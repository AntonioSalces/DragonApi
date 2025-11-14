package com.turingalan.pokemon.data.remote

import com.turingalan.pokemon.data.model.Character
import com.turingalan.pokemon.data.remote.model.CharacterRemote
import javax.inject.Inject

class CharacterRemoteDataSource
@Inject constructor(
    private val api: CharacterApi
): CharacterDataSource {

    override suspend fun readAll(): List<Character> {
        val response = api.readAll()
        val finalList = mutableListOf<Character>()
        return if (response.isSuccessful) {
            val body = response.body()!!
            for (result in body.results) {
                val remotePokemon = readOne(result.name)
                remotePokemon?.let {
                    finalList.add(it)
                }
            }
            finalList
        } else {
            listOf<Character>()
        }
    }

    private suspend fun readOne(name: String): Character? {
        val response = api.readOne(name)
        return if (response.isSuccessful) {
            response.body()!!.toExternal()
        }
        else{
            null
        }
    }

    override suspend fun readOne(id: Long): Character? {
        val response = api.readOne(id)
        return if (response.isSuccessful) {
            response.body()!!.toExternal()
        }
        else{
            null
        }
    }
}

fun CharacterRemote.toExternal(): Character{
    return Character(
        id = this.id,
        name=this.name,
 //       spriteId = this.sprites.front_default,
   //     artworkId = this.sprites.other.officialArtwork.front_default
    )
}