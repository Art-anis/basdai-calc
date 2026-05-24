package com.example.basdai

internal fun calculateBasdai(scores: List<Float>): Float {
    val morningStiffness = (scores[4] + scores[5]) / 2f
    return (scores[0] + scores[1] + scores[2] + scores[3] + morningStiffness) / 5f
}
