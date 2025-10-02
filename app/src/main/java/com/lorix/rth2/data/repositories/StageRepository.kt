package com.lorix.rth2.data.repositories

import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.models.Stage

class StageRepository(private val dbHelper: DBHelper) {
    private val db: SQLiteDatabase = dbHelper.open()
    fun findByID(id: Int): Stage{
        val cursor: Cursor = db.rawQuery("SELECT s.id, s.code, s.name FROM stage s WHERE s.id = ${id}", null)
        cursor.moveToFirst()
        val stage: Stage = Stage(
            cursor.getInt(0),
            cursor.getString(1),
            cursor.getString(2)
        )
        cursor.close()
        return stage
    }

    fun findAll(): ArrayList<Stage>{
        val cursor: Cursor = db.rawQuery("SELECT s.id, s.code, s.name FROM stage s", null)
        val res: ArrayList<Stage> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Stage(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2)
            )
            )
        }
        cursor.close()
        return res
    }
}