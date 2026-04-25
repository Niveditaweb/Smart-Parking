package com.example.smart_parking.util;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeUtil {

    public static long calculateHours(LocalDateTime in, LocalDateTime out) {
        return Duration.between(in, out).toHours();
    }
}