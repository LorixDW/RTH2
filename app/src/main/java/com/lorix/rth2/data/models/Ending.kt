package com.lorix.rth2.data.models

class Ending constructor(
    var id: Int,
    var name: String,
    var description: String,
    var received: Boolean,
    var unlock: Lock?
) {
}