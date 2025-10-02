package com.lorix.rth2.data.models

class Level constructor(
    var id: Int,
    var stage: Stage,
    var description: String,
    var lock: Boolean,
    var chance: Int
) {
}