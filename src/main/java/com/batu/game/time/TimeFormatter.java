package com.batu.game.time;

/**
 * Süreyi formatlayan yardımcı sınıf.
 */
public class TimeFormatter {

    public static String format(float totalSeconds) {

        int hours = (int) Math.floor(totalSeconds / 3600);
        int minutes = (int) Math.floor((totalSeconds % 3600) / 60);
        int seconds = (int) Math.floor(totalSeconds % 60);
        int millis = (int) Math.floor((totalSeconds * 100) % 100);

        return String.format(           
                hours, minutes, seconds, millis
        );
    }
}
