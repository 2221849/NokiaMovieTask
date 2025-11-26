package com.nokia.movietask;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputUtils {

    public static int parseLengthToSeconds(String lengthStr) throws IllegalArgumentException {
        if (!lengthStr.matches("^([0-1]\\d|2[0-9]?|[0-9]{1,2}):([0-5]\\d):([0-5]\\d)$")) {
            throw new IllegalArgumentException("- Bad input format (hh:mm:ss), try again!");
        }
        String[] parts = lengthStr.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        int seconds = Integer.parseInt(parts[2]);
        return hours * 3600 + minutes * 60 + seconds;
    }

    public static String extractQuoted(List<String> args, String flag) {
        String input = String.join(" ", args);
        Pattern p = Pattern.compile(Pattern.quote(flag) + "\\s+\"([^\"]+)\"");
        Matcher m = p.matcher(input);
        return m.find() ? m.group(1) : null;
    }
}
