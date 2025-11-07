package com.enso.angry_vote.model

data class VoteItem(
    val uid: String = "",
    val id: String = "",
    val nickname: String = "",
    val reason: String = "",
    val timestamp: Long = System.currentTimeMillis()
)