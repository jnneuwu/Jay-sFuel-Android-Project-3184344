package com.example.jaysfuel.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Tests for redeeming and refilling points.
 * UserManager is a singleton, so each test compares with the balance it starts from.
 */
class UserManagerTest {

    private fun rewardCosting(points: Int) =
        RewardItem(id = 0, name = "Test reward", description = "", pointsCost = points, category = "")

    private fun recordFor(name: String) =
        RedeemedRewardEntity(rewardName = name, pointsCost = 0, redeemedAt = 0L)

    @Test
    fun redeem_withExactlyEnoughPoints_deductsCost() {
        UserManager.refillPoints(100)

        assertTrue(UserManager.redeem(rewardCosting(UserManager.points)))
        assertEquals(0, UserManager.points)
    }

    @Test
    fun redeem_withTooFewPoints_failsAndKeepsPoints() {
        val before = UserManager.points

        assertFalse(UserManager.redeem(rewardCosting(before + 1)))
        assertEquals(before, UserManager.points)
    }

    @Test
    fun refillPoints_addsToCurrentBalance() {
        val before = UserManager.points

        UserManager.refillPoints(300)
        UserManager.refillPoints(200)

        assertEquals(before + 500, UserManager.points)
    }

    @Test
    fun savedRecord_mapsBackToItsReward() {
        demoRewards.forEach { reward ->
            assertEquals(reward, recordFor(reward.name).toRewardItem())
        }
    }

    @Test
    fun savedRecord_ofUnknownReward_isIgnored() {
        assertNull(recordFor("Removed reward").toRewardItem())
    }
}
