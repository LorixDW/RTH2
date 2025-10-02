package com.lorix.rth2.data.repositories

import android.database.Cursor
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.models.Ending
import com.lorix.rth2.data.models.Lock

class EndingRepository(private val dbHelper: DBHelper) {
    private val db = dbHelper.open()
    private val lockRepository = LockRepository(dbHelper)
    fun findByID(id: Int): Ending{
        val cursor: Cursor = db.rawQuery("SELECT e.id, e.name, e.description, e.received, e.unlock FROM ending e WHERE e.id = $id", null)
        cursor.moveToFirst()
        val ending = Ending(
            cursor.getInt(0),
            cursor.getString(1),
            cursor.getString(2),
            cursor.getInt(3) == 1,
            if (cursor.getInt(4) == 0) null else lockRepository.findByID(cursor.getInt(4))
        )
        cursor.close()
        return ending
    }
    fun findAll(): ArrayList<Ending>{
        val cursor: Cursor = db.rawQuery("SELECT e.id, e.name, e.description, e.received, e.unlock FROM ending e", null)
        val res: ArrayList<Ending> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Ending(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getInt(3) == 1,
                    if (cursor.getInt(4) == 0) null else lockRepository.findByID(cursor.getInt(4))
                )
            )
        }
        cursor.close()
        return res
    }
    fun setReceived(ending: Ending): Ending{
        db.execSQL("UPDATE ending SET received = 1 WHERE id = ${ending.id}")
        return findByID(ending.id)
    }
    fun clear(){
        db.execSQL("UPDATE ending SET received = 0 WHERE received = 1")
    }
}