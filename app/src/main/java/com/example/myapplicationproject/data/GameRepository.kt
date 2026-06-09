package com.example.myapplicationproject.data

import kotlinx.coroutines.flow.Flow

class GameRepository(private val gameDao: GameDao) {
    val allGames: Flow<List<Game>> = gameDao.getAllGames()

    fun searchGames(query: String): Flow<List<Game>> = gameDao.searchGames(query)

    suspend fun insertGame(game: Game) = gameDao.insertGame(game)

    suspend fun updateGame(game: Game) = gameDao.updateGame(game)

    suspend fun deleteGame(game: Game) = gameDao.deleteGame(game)

    suspend fun getGameById(id: Int): Game? = gameDao.getGameById(id)
}
