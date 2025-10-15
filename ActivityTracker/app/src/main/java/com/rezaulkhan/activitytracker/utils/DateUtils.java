package com.rezaulkhan.activitytracker.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtils {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public static String getToday() {
        return DATE_FORMAT.format(new Date());
    }

    public static String formatDate(Date date) {
        return DATE_FORMAT.format(date);
    }
}