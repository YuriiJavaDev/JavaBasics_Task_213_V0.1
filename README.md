# International Conference: Zoned Start Time (JavaBasics_Task_213_V0.1)

## 📖 Description
When organizing international events, local time is insufficient for global coordination. This project demonstrates how to anchor a floating `LocalDateTime` to a specific geographical region. By applying the "Europe/Minsk" timezone to a scheduled conference start, we create a precise `ZonedDateTime` that can be accurately translated across all global regions.

## 📋 Requirements Compliance
- **LocalDateTime Initialization**: Sets `conferenceStartLocal` to June 1, 2025, at 14:00.
- **Zoning**: Applies `ZoneId.of("Europe/Minsk")` to the local time.
- **Method Usage**: Uses the `atZone()` method to perform the conversion.
- **Variable Naming**: Implements `conferenceStartLocal` and `conferenceStartMinskZoned`.
- **Output**: Displays the fully qualified zoned date-time in the console.

## 🚀 Architectural Stack
- Java 8+ (java.time.ZonedDateTime, java.time.LocalDateTime, java.time.ZoneId)

## 🏗️ Implementation Details
The `atZone()` method is used to combine the date-time fields (Year, Month, Day, Hour, Minute) with a specific timezone. This process adds the necessary UTC offset and timezone rules (like Daylight Saving Time) to the object, turning a general time into a globally unique instant.

## 📋 Expected result
```text
Zoned Conference Start: 2025-06-01T14:00+03:00[Europe/Minsk]
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Solution {

    public static void main(String[] args) {

        LocalDateTime conferenceStartLocal = LocalDateTime.of(2025, 6, 1, 14, 0);
        ZoneId minskZone = ZoneId.of("Europe/Minsk");
        ZonedDateTime conferenceStartMinskZoned = conferenceStartLocal.atZone(minskZone);

        System.out.println("Zoned Conference Start: " + conferenceStartMinskZoned);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
