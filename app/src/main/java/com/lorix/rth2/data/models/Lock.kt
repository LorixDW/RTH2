package com.lorix.rth2.data.models

class Lock constructor(
    var id: Int,
    var name: String,
    var received: Boolean
) {
    override fun toString(): String {
        return "$id - $name ($received)"
    }
}