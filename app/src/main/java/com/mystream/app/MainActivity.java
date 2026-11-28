package com.mystream.app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(10, 13, 24);
    private final int panel = Color.rgb(24, 29, 46);
    private final int accent = Color.rgb(115, 91, 255);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        getWindow().getDecorView().setSystemUiVisibility(0);
        buildHome();
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }

    private void buildHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(20, 24, 20, 28);
        scroll.addView(page);

        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = text("MY STREAM", 22, Color.WHITE, true);
        logo.setLetterSpacing(0.08f);
        top.addView(logo, new LinearLayout.LayoutParams(0, -2, 1));
        TextView profile = text("◉", 25, Color.WHITE, true);
        top.addView(profile);
        page.addView(top);

        TextView tagline = text("Movies, shows & entertainment", 13, 0xFF9CA6C4, false);
        tagline.setPadding(0, 5, 0, 20);
        page.addView(tagline);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(22, 24, 22, 22);
        hero.setBackground(roundBackground(accent));
        TextView badge = text("YOUR ENTERTAINMENT HUB", 11, 0xFFE8E4FF, true);
        hero.addView(badge);
        TextView headline = text("Discover your\nnext favourite", 29, Color.WHITE, true);
        headline.setPadding(0, 14, 0, 10);
        hero.addView(headline);
        TextView description = text("Explore movies and series in one place.", 14, 0xFFF0EEFF, false);
        hero.addView(description);
        TextView explore = text("  EXPLORE NOW  ›", 13, Color.WHITE, true);
        explore.setPadding(0, 22, 0, 0);
        hero.addView(explore);
        page.addView(hero, new LinearLayout.LayoutParams(-1, -2));

        addSection(page, "Browse categories", new String[]{"Movies", "Series", "Hindi", "English", "Bhojpuri", "South"});
        addSection(page, "Featured for you", new String[]{"New releases", "Popular picks", "Family time"});
        addSection(page, "Continue watching", new String[]{"Your watchlist will appear here"});
        TextView note = text("My Stream • Legal content sources only", 11, 0xFF707A98, false);
        note.setGravity(Gravity.CENTER);
        note.setPadding(0, 26, 0, 8);
        page.addView(note);
        setContentView(scroll);
    }

    private android.graphics.drawable.GradientDrawable roundBackground(int color) {
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable(
            android.graphics.drawable.GradientDrawable.Orientation.TL_BR,
            new int[]{color, 0xFF34306F});
        d.setCornerRadius(28);
        return d;
    }

    private void addSection(LinearLayout page, String title, String[] items) {
        TextView heading = text(title, 19, Color.WHITE, true);
        heading.setPadding(0, 25, 0, 12);
        page.addView(heading);
        HorizontalScrollView rowScroll = new HorizontalScrollView(this);
        rowScroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        for (String item : items) {
            TextView tile = text(item, 14, Color.WHITE, true);
            tile.setGravity(Gravity.CENTER);
            tile.setPadding(18, 22, 18, 22);
            tile.setBackground(roundBackground(panel));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(220, 112);
            lp.setMargins(0, 0, 12, 0);
            row.addView(tile, lp);
        }
        rowScroll.addView(row);
        page.addView(rowScroll);
    }
}
