package com.yurii.pavlenko;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/**
 * International conference scheduling utility.
 * Description: Converts a local date and time into a specific zoned time for Europe/Minsk.
 */
public class Solution {

    public static void main(String[] args) {
        // Define the local conference start time: June 1, 2025, at 14:00
        LocalDateTime conferenceStartLocal = LocalDateTime.of(2025, 6, 1, 14, 0);

        // Define the target timezone
        ZoneId minskZone = ZoneId.of("Europe/Minsk");

        // Convert the local time to a zoned time by applying the Minsk timezone
        ZonedDateTime conferenceStartMinskZoned = conferenceStartLocal.atZone(minskZone);

        // Output the result to confirm the zoned time is correctly defined
        System.out.println("Zoned Conference Start: " + conferenceStartMinskZoned);
    }
}