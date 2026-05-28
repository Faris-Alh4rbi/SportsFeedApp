package com.example.sportsnews;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

public class DataSource {

    public static List<NewsItem> getAllNews() {
        List<NewsItem> list = new ArrayList<>();

        list.add(new NewsItem(1, "Knicks one win from NBA Finals",
                "The New York Knicks are one win away from reaching the NBA Finals for the first time in 27 years. They lead the Eastern Conference Finals and face the Cavaliers in Game 4.",
                "Basketball", Color.parseColor("#FF9800")));

        list.add(new NewsItem(2, "NBA Finals set for June 3",
                "The 2026 NBA Finals tip off on June 3. Oklahoma City Thunder are the defending champions and favourites coming out of the West.",
                "Basketball", Color.parseColor("#FF9800")));

        list.add(new NewsItem(3, "Champions League final this weekend",
                "The 2026 UEFA Champions League final is being played at the Puskas Arena in Budapest on May 30. It is the biggest club football match of the year.",
                "Football", Color.parseColor("#4CAF50")));

        list.add(new NewsItem(4, "Mohamed Salah breaks Liverpool assist record",
                "Mohamed Salah broke Steven Gerrard's all-time Liverpool assist record in his final appearance for the club. Salah ends his Liverpool career as a legend.",
                "Football", Color.parseColor("#4CAF50")));

        list.add(new NewsItem(5, "FIFA World Cup starts June 11",
                "The 2026 FIFA World Cup kicks off on June 11. It is being hosted across the USA, Canada and Mexico and is the first World Cup with 48 teams.",
                "Football", Color.parseColor("#4CAF50")));

        list.add(new NewsItem(6, "Spurs beat Thunder in Game 4",
                "The San Antonio Spurs beat the Oklahoma City Thunder 103-82 in Game 4 of the Western Conference Finals. Victor Wembanyama led the Spurs with a dominant performance.",
                "Basketball", Color.parseColor("#FF9800")));

        list.add(new NewsItem(7, "IPL 2026 underway in India",
                "The Indian Premier League 2026 season is in full swing. Tilak Varma made headlines after taking 25 balls to score a boundary in a record slow innings.",
                "Cricket", Color.parseColor("#2196F3")));

        list.add(new NewsItem(8, "Men's T20 World Cup coming to India",
                "India will host the Men's T20 World Cup in 2026. The tournament is one of the most anticipated cricket events of the year.",
                "Cricket", Color.parseColor("#2196F3")));

        return list;
    }
}