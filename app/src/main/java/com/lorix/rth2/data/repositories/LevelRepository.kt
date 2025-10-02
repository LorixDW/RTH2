package com.lorix.rth2.data.repositories

import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.models.Level
import com.lorix.rth2.data.models.Stage

class LevelRepository(private val dbHelper: DBHelper) {
    private val db: SQLiteDatabase = dbHelper.open()
    private val lockRepository = LockRepository(dbHelper)
    fun findByID(id: Int): Level{
        val cursor: Cursor = db.rawQuery("SELECT l.id, l.stage, l.description, l.lock, l.chance, s.id, s.code, s.name FROM level l JOIN stage s ON l.id = s.id WHERE l.id = $id", null)
        cursor.moveToFirst()
        val level = Level(
            cursor.getInt(0),
            Stage(
                cursor.getInt(5),
                cursor.getString(6),
                cursor.getString(7)
            ),
            cursor.getString(2),
            if (cursor.getInt(3) == 0) true else lockRepository.findByID(cursor.getInt(3)).received,
            cursor.getInt(4)
        )
        cursor.close()
        return level
    }
    fun findAll(): ArrayList<Level>{
        val cursor: Cursor = db.rawQuery("SELECT l.id, l.stage, l.description, l.lock, l.chance, s.id, s.code, s.name FROM level l JOIN stage s ON l.id = s.id", null)
        val res: ArrayList<Level> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Level(
                    cursor.getInt(0),
                    Stage(
                        cursor.getInt(5),
                        cursor.getString(6),
                        cursor.getString(7)
                    ),
                    cursor.getString(2),
                    if (cursor.getInt(3) == 0) true else lockRepository.findByID(cursor.getInt(3)).received,
                    cursor.getInt(4)
                )
            )
        }
        cursor.close()
        return res
    }
    fun findByStage(stage: Stage): ArrayList<Level>{
        val cursor: Cursor = db.rawQuery("SELECT l.id, l.stage, l.description, l.lock, l.chance FROM level l JOIN stage s ON l.stage = s.id WHERE l.stage = ${stage.id}", null)
        val res: ArrayList<Level> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Level(
                    cursor.getInt(0),
                    stage,
                    cursor.getString(2),
                    if (cursor.getInt(3) == 0) true else lockRepository.findByID(cursor.getInt(3)).received,
                    cursor.getInt(4)
                )
            )
        }
        cursor.close()
        return res
    }
    fun chooseByStage(stage: Stage): Level {
        val levels: ArrayList<Level> = findByStage(stage)
        val ids: ArrayList<Int> = ArrayList()
        for(i in 0 until levels.size){
            for(j in 0 until levels[i].chance){
                ids.add(i)
            }
        }
        return levels[ids.random()]
    }
}