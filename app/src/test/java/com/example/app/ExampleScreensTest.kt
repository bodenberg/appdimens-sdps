package com.example.app

import android.util.TypedValue
import android.widget.TextView
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import com.example.app.compose.ExampleActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import com.example.app.java.ExampleActivity as JavaActivity
import com.example.app.kotlin.ExampleActivity as KotlinActivity

private const val PHONE = "sw360dp-w360dp-h740dp-port-mdpi"
private const val PHONE_LANDSCAPE = "sw360dp-w740dp-h360dp-land-mdpi"
private const val TABLET = "sw600dp-w600dp-h960dp-port-mdpi"

/** Opens the three example screens on several devices and checks the values that they show. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = PHONE)
class ExampleScreensTest {
    @get:Rule
    val compose = createAndroidComposeRule<ExampleActivity>()

    /** The text of the results box, opened in a new screen under the current configuration. */
    private fun results(kotlin: Boolean): String {
        val type = if (kotlin) KotlinActivity::class.java else JavaActivity::class.java
        val activity = Robolectric.buildActivity(type).setup().get()
        return activity.findViewById<TextView>(R.id.results).text.toString()
    }

    private fun check(expected: Double, name: String) {
        for (kotlin in listOf(true, false)) {
            val text = results(kotlin)
            val value = Regex(Regex.escape(name) + "=([0-9.]+)px").find(text)
            assertTrue("$name is not shown in: $text", value != null)
            assertEquals("$name, Kotlin screen: $kotlin", expected, value!!.groupValues[1].toDouble(), 0.05)
        }
    }

    @Test
    fun phone() {
        check(16 * 1.2, "sdp(16)")
        check(30 * 1.2, "sdpRotate(30, 45)")
        check(16 * 1.2, "ssp(16)")
    }

    @Test
    @Config(qualifiers = PHONE_LANDSCAPE)
    fun landscape() {
        check(16 * 1.2, "sdp(16)")
        check(45 * 1.2, "sdpRotate(30, 45)")
    }

    @Test
    @Config(qualifiers = TABLET)
    fun tablet() {
        check(16 * 2.0, "sdp(16)")
        check(80 * 2.0, "sdpQualifier(30, 80, SW, 600)")
    }

    @Test
    @Config(fontScale = 1.5f)
    fun fontScale() {
        val metrics = RuntimeEnvironment.getApplication().resources.displayMetrics
        // Above 100 %, Android 14 and later enlarge small text more than large text.
        val large = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 16 * 1.2f, metrics)
        assertTrue("The font scale is not applied: $large", large > 24)
        check(large.toDouble(), "ssp(16)")
        check(16 * 1.2, "sem(16)")
    }

    @Test
    fun composeScreen() {
        compose.onNodeWithText("360 × 740 dp", substring = true).performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("7. Physical Units").performScrollTo().assertIsDisplayed()
        compose.onNodeWithText("1 inch = 160.0 dp").performScrollTo().assertIsDisplayed()
    }
}
