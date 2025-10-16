package com.rezaulkhan.activitytracker.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.rezaulkhan.activitytracker.utils.DateUtils;
import android.annotation.SuppressLint;
import com.rezaulkhan.activitytracker.model.DailySummary;
import java.util.ArrayList;
import java.util.List;

public class TrackerDatabase extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "activity_tracker.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_FOOD_LOG = "food_log";
    private static final String TABLE_ACTIVITY_LOG = "activity_log";

    // Common Columns
    private static final String KEY_ID = "id";
    private static final String KEY_DATE = "date";

    // food_log columns
    private static final String KEY_FOOD_NAME = "food_name";
    private static final String KEY_QUANTITY = "quantity";
    private static final String KEY_CALORIES = "calories";

    // activity_log columns
    private static final String KEY_ACTIVITY_NAME = "activity_name";
    private static final String KEY_DURATION = "duration";
    private static final String KEY_CALORIES_BURNED = "calories_burned";

    // Table Create Statements
    private static final String CREATE_TABLE_FOOD_LOG = "CREATE TABLE " + TABLE_FOOD_LOG + "("
            + KEY_ID + " INTEGER PRIMARY KEY,"
            + KEY_FOOD_NAME + " TEXT,"
            + KEY_QUANTITY + " INTEGER,"
            + KEY_CALORIES + " REAL,"
            + KEY_DATE + " TEXT)";

    private static final String CREATE_TABLE_ACTIVITY_LOG = "CREATE TABLE " + TABLE_ACTIVITY_LOG + "("
            + KEY_ID + " INTEGER PRIMARY KEY,"
            + KEY_ACTIVITY_NAME + " TEXT,"
            + KEY_DURATION + " INTEGER,"
            + KEY_CALORIES_BURNED + " REAL,"
            + KEY_DATE + " TEXT)";

    public TrackerDatabase(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_FOOD_LOG);
        db.execSQL(CREATE_TABLE_ACTIVITY_LOG);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOOD_LOG);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVITY_LOG);
        onCreate(db);
    }

    // --- Methods for Food Log ---
    public void addFoodLog(String foodName, int quantity, double calories, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_FOOD_NAME, foodName);
        values.put(KEY_QUANTITY, quantity);
        values.put(KEY_CALORIES, calories);
        values.put(KEY_DATE, date);
        db.insert(TABLE_FOOD_LOG, null, values);
        db.close();
    }

    // --- Methods for Activity Log ---
    public void addActivityLog(String activityName, int duration, double caloriesBurned, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_ACTIVITY_NAME, activityName);
        values.put(KEY_DURATION, duration);
        values.put(KEY_CALORIES_BURNED, caloriesBurned);
        values.put(KEY_DATE, date);
        db.insert(TABLE_ACTIVITY_LOG, null, values);
        db.close();
    }

    // --- Methods to get data for Dashboard ---
    public double getTodaysCaloriesConsumed() {
        SQLiteDatabase db = this.getReadableDatabase();
        double total = 0;
        String today = DateUtils.getToday();

        Cursor cursor = db.rawQuery("SELECT SUM(" + KEY_CALORIES + ") FROM " + TABLE_FOOD_LOG + " WHERE " + KEY_DATE + " = ?", new String[]{today});

        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public double getTodaysCaloriesBurned() {
        SQLiteDatabase db = this.getReadableDatabase();
        double total = 0;
        String today = DateUtils.getToday();

        Cursor cursor = db.rawQuery("SELECT SUM(" + KEY_CALORIES_BURNED + ") FROM " + TABLE_ACTIVITY_LOG + " WHERE " + KEY_DATE + " = ?", new String[]{today});

        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    // --- PASTE THE NEW METHOD BELOW THIS LINE ---
    public List<DailySummary> getAllDailySummaries() {
        List<DailySummary> summaries = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Get all unique dates from both tables
        String query = "SELECT DISTINCT " + KEY_DATE + " FROM " + TABLE_FOOD_LOG +
                " UNION SELECT DISTINCT " + KEY_DATE + " FROM " + TABLE_ACTIVITY_LOG +
                " ORDER BY " + KEY_DATE + " DESC";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                String date = cursor.getString(0);
                double consumed = getCaloriesConsumedByDate(date);
                double burned = getCaloriesBurnedByDate(date);
                summaries.add(new DailySummary(date, consumed, burned));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return summaries;
    }

    private double getCaloriesConsumedByDate(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        double total = 0;

        Cursor cursor = db.rawQuery("SELECT SUM(" + KEY_CALORIES + ") FROM " + TABLE_FOOD_LOG +
                " WHERE " + KEY_DATE + " = ?", new String[]{date});

        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        return total;
    }

    private double getCaloriesBurnedByDate(String date) {
        SQLiteDatabase db = this.getReadableDatabase();
        double total = 0;

        Cursor cursor = db.rawQuery("SELECT SUM(" + KEY_CALORIES_BURNED + ") FROM " + TABLE_ACTIVITY_LOG +
                " WHERE " + KEY_DATE + " = ?", new String[]{date});

        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        return total;
    }

}