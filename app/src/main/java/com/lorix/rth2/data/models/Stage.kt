package com.lorix.rth2.data.models

class Stage constructor(
    var id: Int,
    var code: String,
    var name: String
){
    override fun toString(): String {
        return "$code - $name"
    }
}