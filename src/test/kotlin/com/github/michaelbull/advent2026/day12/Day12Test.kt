package com.github.michaelbull.advent2026.day12

import com.github.michaelbull.advent2026.day12.Day12.part1
import kotlin.test.Test
import kotlin.test.assertEquals

class Day12Test {

    @Test
    fun `example 1`() {
        val input = """
            Room "T":

            92tt9
            2929t
            TTt2T
            ttt29
            99t9t

            ##.##
            ##..#
            ..#..
            #...#
            ##.##


            Room "t":

            t9tt9
            9t2tt
            t9t9t
            tt22t
            9tt29

            ##.##
            ##..#
            ..#..
            #..##
            ##.##


            Room "9":

            92229
            ttt9t
            t2ttt
            t9t29
            9tt9t

            ##.##
            ###.#
            ..#..
            #.###
            ##.##


            Room "2":

            92299
            222t2
            222t2
            9t222
            29229

            ##.##
            #..##
            ..#..
            ##..#
            ##.##
        """

        assertEquals(19472200, Day12.solve(::part1, input))
    }

    @Test
    fun `answer 1`() {
        assertEquals(975593185626494, Day12.solve(::part1))
    }
}
