package com.mobiletest.response

import com.google.gson.annotations.SerializedName

data class BookingResponse(
    @SerializedName("shipReference") val shipReference: String,
    @SerializedName("shipToken") val shipToken: String,
    @SerializedName("canIssueTicketChecking") val canIssueTicketChecking: Boolean,
    @SerializedName("expiryTime") val expiryTime: Long, // Unix 时间戳
    @SerializedName("duration") val duration: Int,
    @SerializedName("segments") val segments: List<Segment>
)

data class Segment(
    @SerializedName("id") val id: Int,
    @SerializedName("originAndDestinationPair") val originAndDestinationPair: OriginDestinationPair
)

data class OriginDestinationPair(
    @SerializedName("destination") val destination: Location,
    @SerializedName("destinationCity") val destinationCity: String,
    @SerializedName("origin") val origin: Location,
    @SerializedName("originCity") val originCity: String
)

data class Location(
    @SerializedName("code") val code: String,
    @SerializedName("displayName") val displayName: String,
    @SerializedName("url") val url: String
)