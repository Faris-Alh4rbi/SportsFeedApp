package com.example.sportsnews;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

public class BookmarkManager {

    private static final String PREFS = "bookmarks";
    private static final String KEY   = "bookmarked_ids";

    public static void addBookmark(Context ctx, int id) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>(prefs.getStringSet(KEY, new HashSet<>()));
        set.add(String.valueOf(id));
        prefs.edit().putStringSet(KEY, set).apply();
    }

    public static void removeBookmark(Context ctx, int id) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = new HashSet<>(prefs.getStringSet(KEY, new HashSet<>()));
        set.remove(String.valueOf(id));
        prefs.edit().putStringSet(KEY, set).apply();
    }

    public static boolean isBookmarked(Context ctx, int id) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Set<String> set = prefs.getStringSet(KEY, new HashSet<>());
        return set.contains(String.valueOf(id));
    }

    public static Set<String> getAll(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return prefs.getStringSet(KEY, new HashSet<>());
    }
}