package com.example.jaysfuel.model

/**
 * Represents one reward item that can be redeemed with points.
 */
data class RewardItem(
    val id: Int,
    val name: String,
    val description: String,
    val pointsCost: Int,
    val category: String
)

// Demo reward data, ids are used to choose images in RewardsScreen
val demoRewards = listOf(
    RewardItem(
        id = 1,
        name = "€5 Fuel Coupon",
        description = "Save €5 on your next fuel purchase.",
        pointsCost = 500,
        category = "Fuel"
    ),
    RewardItem(
        id = 2,
        name = "Premium fuel upgrade",
        description = "Upgrade to premium fuel once.",
        pointsCost = 900,
        category = "Fuel"
    ),
    RewardItem(
        id = 3,
        name = "Free coffee",
        description = "One free coffee at the station shop.",
        pointsCost = 200,
        category = "Drink"
    ),
    RewardItem(
        id = 4,
        name = "Cold drink combo",
        description = "Cold drink and snack combo.",
        pointsCost = 350,
        category = "Drink"
    ),
    RewardItem(
        id = 5,
        name = "Snack pack",
        description = "Mixed snacks for your road trip.",
        pointsCost = 300,
        category = "Snack"
    ),
    RewardItem(
        id = 6,
        name = "Car wash voucher",
        description = "Standard car wash for your car.",
        pointsCost = 400,
        category = "Service"
    ),
    RewardItem(
        id = 7,
        name = "Energy drink",
        description = "Energy drink to keep you awake.",
        pointsCost = 250,
        category = "Drink"
    )
)

// Find the reward for a saved record. Room stores the name; null if the reward no longer exists.
fun RedeemedRewardEntity.toRewardItem(): RewardItem? =
    demoRewards.find { it.name == rewardName }
