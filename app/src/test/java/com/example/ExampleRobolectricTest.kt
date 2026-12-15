package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Belajar Iqro", appName)
  }

  @Test
  fun `iqro curriculum has 6 jilids and 28 hijaiyah letters`() {
    assertEquals(28, com.example.data.local.IqroCurriculumPart1.hijaiyahLetters.size)
    assertEquals(6, com.example.data.local.IqroCurriculumPart2.allJilids.size)
  }
}
