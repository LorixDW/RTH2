package com.lorix.rth2.data.models

class Action constructor(
    var id: Int,
    var name: String,
    var description: String?,
    var level: Level,
    var nextStage: Stage?,
    var ending: Ending?,
    var type: ActionType,
    var lock: Boolean,
    var unlock: Lock?
){
}