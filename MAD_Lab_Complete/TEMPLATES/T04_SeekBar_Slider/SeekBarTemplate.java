package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T04: SEEKBAR (SLIDER) — All variants
// ══════════════════════════════════════════════════════════════════════

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SeekBarTemplate extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seekbar);

        // ═══════════════════════════════════════════
        // VARIANT A: Basic SeekBar (0 to 100)
        // ═══════════════════════════════════════════
        SeekBar seekBar = findViewById(R.id.seekBar);
        TextView tvSeekValue = findViewById(R.id.tvSeekValue);

        seekBar.setMax(100);          // maximum value
        seekBar.setProgress(50);      // default starting value

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Called EVERY time the thumb moves
                tvSeekValue.setText("Value: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Called when user starts dragging
                Toast.makeText(SeekBarTemplate.this, "Dragging started", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Called when user releases the thumb
                int finalValue = seekBar.getProgress();
                Toast.makeText(SeekBarTemplate.this,
                        "Final value: " + finalValue, Toast.LENGTH_SHORT).show();
            }
        });

        // Get value programmatically anytime:
        // int current = seekBar.getProgress();
        // seekBar.setProgress(75);  // set programmatically


        // ═══════════════════════════════════════════
        // VARIANT B: SeekBar with custom min value (e.g. 1–10 rating)
        // ═══════════════════════════════════════════
        SeekBar seekRating = findViewById(R.id.seekRating);
        TextView tvRating = findViewById(R.id.tvRating);
        int MIN_VAL = 1;
        seekRating.setMax(9); // actual range = MAX - (MIN-1) = 10 - 1 = 9 steps

        seekRating.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar s, int progress, boolean fromUser) {
                int actualVal = progress + MIN_VAL; // shift by min
                tvRating.setText("Rating: " + actualVal + "/10");
            }
            @Override public void onStartTrackingTouch(SeekBar s) {}
            @Override public void onStopTrackingTouch(SeekBar s) {}
        });


        // ═══════════════════════════════════════════
        // VARIANT C: SeekBar for volume / brightness control
        // ═══════════════════════════════════════════
        SeekBar seekVolume = findViewById(R.id.seekVolume);
        ImageView ivVolumeIcon = findViewById(R.id.ivVolumeIcon);

        seekVolume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar s, int progress, boolean fromUser) {
                if (progress == 0)
                    ivVolumeIcon.setImageResource(android.R.drawable.ic_lock_silent_mode);
                else if (progress < 50)
                    ivVolumeIcon.setImageResource(android.R.drawable.ic_lock_silent_mode_off);
                else
                    ivVolumeIcon.setImageResource(android.R.drawable.ic_media_play);
            }
            @Override public void onStartTrackingTouch(SeekBar s) {}
            @Override public void onStopTrackingTouch(SeekBar s) {}
        });
    }
}
