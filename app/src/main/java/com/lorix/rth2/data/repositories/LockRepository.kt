package com.lorix.rth2.data.repositories

import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import com.lorix.rth2.data.DBHelper
import com.lorix.rth2.data.models.Lock

class LockRepository(private val dbHelper: DBHelper) {
    private val db: SQLiteDatabase = dbHelper.open()
    fun findByID(id: Int): Lock{
        val cursor: Cursor = db.rawQuery("SELECT l.id, l.name, l.received FROM lock l WHERE l.id = $id", null)
        cursor.moveToFirst()
        val lock: Lock = Lock(
            cursor.getInt(0),
            cursor.getString(1),
            cursor.getInt(2) == 1
        )
        cursor.close()
        return lock
    }
    fun findAll(): ArrayList<Lock>{
        val cursor: Cursor = db.rawQuery("SELECT l.id, l.name, l.received FROM lock l", null)
        val res: ArrayList<Lock> = ArrayList()
        while (cursor.moveToNext()){
            res.add(
                Lock(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2) == 1
            )
            )
        }
        cursor.close()
        return res
    }
    fun setReceived(lock: Lock): Lock{
        db.execSQL("UPDATE lock SET received = 1 WHERE id = ${lock.id}")
        return findByID(lock.id)
    }
    fun clear(){
        db.execSQL("UPDATE lock SET received = 0 WHERE received = 1")
    }
}