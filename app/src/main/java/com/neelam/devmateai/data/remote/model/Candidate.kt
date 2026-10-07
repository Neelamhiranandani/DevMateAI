package com.neelam.devmateai.data.remote.model

data class Candidate(val content: Content?)

// we can do this also
//data class Candidate(
//    @SerializedName("content")
//    val contents: Content?
//)