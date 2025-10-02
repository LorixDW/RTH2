package com.lorix.rth2.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.io.OutputStream

class DBHelper(context: Context): SQLiteOpenHelper(context, name, null, 1) {
    private val contex: Context
    private val path: String
    init {
        this.contex = context
        this.path = context.getDatabasePath(name).path
    }

    override fun onCreate(db: SQLiteDatabase?) {}

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {}

    fun recreateDB(){
        var file: File = File(path)
        try {
            var input: InputStream = contex.assets.open(name)
            var output: OutputStream = FileOutputStream(path)
            var buffer: ByteArray = ByteArray(1024)
            var length: Int = input.read(buffer)
            while (length > 0){
                output.write(buffer, 0, length)
                length = input.read(buffer)
            }
            output.flush()
        }catch (e: Exception){
            Log.d("DBHelper", e.message?:"Some error")
        }
    }

    fun createDB(){
        var file: File = File(path)
        if(!file.exists()){
            try {
                var input: InputStream = contex.assets.open(name)
                var output: OutputStream = FileOutputStream(path)
                var buffer: ByteArray = ByteArray(1024)
                var length: Int = input.read(buffer)
                while (length > 0){
                    output.write(buffer, 0, length)
                    length = input.read(buffer)
                }
                output.flush()
            }catch (e: Exception){
                Log.d("DBHelper", e.message?:"Some error")
            }
        }
    }
    fun open(): SQLiteDatabase{
        return SQLiteDatabase.openDatabase(path, null, SQLiteDatabase.OPEN_READWRITE)
    }
    companion object {
        val name: String = "identifier.db"
    }
}
