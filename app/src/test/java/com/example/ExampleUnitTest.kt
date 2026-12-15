package com.example

import com.example.data.local.IqroCurriculumPart1
import com.example.data.local.IqroCurriculumPart2
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun hijaiyahAndJilids_areCompleteAndColorCoded() {
    assertEquals(28, IqroCurriculumPart1.hijaiyahLetters.size)
    assertEquals(6, IqroCurriculumPart2.allJilids.size)
    IqroCurriculumPart2.allJilids.forEach { jilid ->
      assertTrue(jilid.lessons.isNotEmpty())
      jilid.lessons.forEach { lesson ->
        assertTrue(lesson.tiles.isNotEmpty())
        lesson.tiles.forEach { tile ->
          assertTrue(tile.segments.isNotEmpty())
        }
      }
    }
  }
}
