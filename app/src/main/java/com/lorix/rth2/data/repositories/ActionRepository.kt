package com.lorix.rth2.data.repositories


import android.database.Cursor
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.models.Action
import com.lorix.rth2.data.models.ActionType
import com.lorix.rth2.data.models.Level
import com.lorix.rth2.data.models.Stage

class ActionRepository(private val dbHelper: DBHelper) {
    private val db = dbHelper.open()
    private val stageRepository = StageRepository(dbHelper)
    private val endingRepository = EndingRepository(dbHelper)
    private val lockRepository = LockRepository(dbHelper)
    fun findByID(id: Int): Action{
        val cursor: Cursor = db.rawQuery("SELECT a.id, a.name, a.description, a.level, a.next_stage, a.action_type, a.ending_id, a.lock, a.unlock, l.id, l.stage, l.description, l.lock, l.chance, s.id, s.code, s.name FROM action a JOIN level l on l.id = a.level JOIN stage s on s.id = l.stage WHERE a.id = $id", null)
        cursor.moveToFirst()
        val action = Action(
            cursor.getInt(0),
            cursor.getString(1),
            cursor.getString(2),
            Level(
                cursor.getInt(9),
                Stage(
                    cursor.getInt(14),
                    cursor.getString(15),
                    cursor.getString(16)
                ),
                cursor.getString(11),
                if (cursor.getInt(12) == 0) true else lockRepository.findByID(cursor.getInt(12)).received,
                cursor.getInt(13)
            ),
            if (cursor.getInt(4) == 0) null else stageRepository.findByID(cursor.getInt(4)),
            if (cursor.getInt(6) == 0) null else endingRepository.findByID(cursor.getInt(6)),
            if (cursor.getInt(5) == 1) ActionType.STAGE else ActionType.ENDING,
            if (cursor.getInt(7) == 0) true else lockRepository.findByID(cursor.getInt(7)).received,
            if (cursor.getInt(8) == 0) null else lockRepository.findByID(cursor.getInt(8))
        )
        cursor.close()
        return action
    }
    fun findAll(): ArrayList<Action>{
        val cursor: Cursor = db.rawQuery("SELECT a.id, a.name, a.description, a.level, a.next_stage, a.action_type, a.ending_id, a.lock, a.unlock, l.id, l.stage, l.description, l.lock, l.chance, s.id, s.code, s.name FROM action a JOIN level l on l.id = a.level JOIN stage s on s.id = l.stage", null)
        val res: ArrayList<Action> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Action(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    Level(
                        cursor.getInt(9),
                        Stage(
                            cursor.getInt(14),
                            cursor.getString(15),
                            cursor.getString(16)
                        ),
                        cursor.getString(11),
                        if (cursor.getInt(12) == 0) true else lockRepository.findByID(cursor.getInt(12)).received,
                        cursor.getInt(13)
                    ),
                    if (cursor.getInt(4) == 0) null else stageRepository.findByID(cursor.getInt(4)),
                    if (cursor.getInt(6) == 0) null else endingRepository.findByID(cursor.getInt(6)),
                    if (cursor.getInt(5) == 1) ActionType.STAGE else ActionType.ENDING,
                    if (cursor.getInt(7) == 0) true else lockRepository.findByID(cursor.getInt(7)).received,
                    if (cursor.getInt(8) == 0) null else lockRepository.findByID(cursor.getInt(8))
            )
            )
        }
        cursor.close()
        return res
    }
    fun findByLevel(level: Level): ArrayList<Action>{
        val cursor: Cursor = db.rawQuery("SELECT a.id, a.name, a.description, a.level, a.next_stage, a.action_type, a.ending_id, a.lock, a.unlock, l.id, l.stage, l.description, l.lock, l.chance, s.id, s.code, s.name FROM action a JOIN level l on l.id = a.level JOIN stage s on s.id = l.stage WHERE l.id = ${level.id}", null)
        val res: ArrayList<Action> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Action(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    Level(
                        cursor.getInt(9),
                        Stage(
                            cursor.getInt(14),
                            cursor.getString(15),
                            cursor.getString(16)
                        ),
                        cursor.getString(11),
                        if (cursor.getInt(12) == 0) true else lockRepository.findByID(cursor.getInt(12)).received,
                        cursor.getInt(13)
                    ),
                    if (cursor.getInt(4) == 0) null else stageRepository.findByID(cursor.getInt(4)),
                    if (cursor.getInt(6) == 0) null else endingRepository.findByID(cursor.getInt(6)),
                    if (cursor.getInt(5) == 1) ActionType.STAGE else ActionType.ENDING,
                    if (cursor.getInt(7) == 0) true else lockRepository.findByID(cursor.getInt(7)).received,
                    if (cursor.getInt(8) == 0) null else lockRepository.findByID(cursor.getInt(8))
                )
            )
        }
        cursor.close()
        return res
    }
}