package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T07: IMAGES — ImageView, Clickable Images, Image Switcher,
//                         Image in ListView, ImageButton
// ══════════════════════════════════════════════════════════════════════

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ImageTemplates extends AppCompatActivity {

    // Array of drawable resource IDs (add your images to res/drawable/)
    int[] imageResources = {
            android.R.drawable.ic_menu_camera,
            android.R.drawable.ic_menu_gallery,
            android.R.drawable.ic_menu_mapmode,
            android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_info_details
    };
    String[] imageCaptions = {"Camera", "Gallery", "Map", "Compass", "Info"};
    int currentImageIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_images);

        // ═══════════════════════════════════════════
        // 1. Basic ImageView — set image from drawable
        // ═══════════════════════════════════════════
        ImageView ivBasic = findViewById(R.id.ivBasic);
        ivBasic.setImageResource(android.R.drawable.ic_menu_camera);
        // OR from URL (needs Glide/Picasso library):
        // Glide.with(this).load("https://example.com/image.jpg").into(ivBasic);

        // ═══════════════════════════════════════════
        // 2. Clickable ImageView — show info on click
        // ═══════════════════════════════════════════
        ivBasic.setOnClickListener(v ->
                Toast.makeText(this, "Image clicked!", Toast.LENGTH_SHORT).show());

        // ═══════════════════════════════════════════
        // 3. Image Switcher — Next / Previous buttons
        // ═══════════════════════════════════════════
        ImageView ivSwitcher = findViewById(R.id.ivSwitcher);
        TextView tvCaption   = findViewById(R.id.tvCaption);
        Button btnNext = findViewById(R.id.btnNext);
        Button btnPrev = findViewById(R.id.btnPrev);

        ivSwitcher.setImageResource(imageResources[currentImageIndex]);
        tvCaption.setText(imageCaptions[currentImageIndex]);

        btnNext.setOnClickListener(v -> {
            currentImageIndex = (currentImageIndex + 1) % imageResources.length;
            ivSwitcher.setImageResource(imageResources[currentImageIndex]);
            tvCaption.setText(imageCaptions[currentImageIndex]);
        });

        btnPrev.setOnClickListener(v -> {
            currentImageIndex = (currentImageIndex - 1 + imageResources.length) % imageResources.length;
            ivSwitcher.setImageResource(imageResources[currentImageIndex]);
            tvCaption.setText(imageCaptions[currentImageIndex]);
        });

        // ═══════════════════════════════════════════
        // 4. GridView with Images
        // ═══════════════════════════════════════════
        GridView gridView = findViewById(R.id.gridImages);
        gridView.setAdapter(new BaseAdapter() {
            @Override public int getCount() { return imageResources.length; }
            @Override public Object getItem(int pos) { return imageResources[pos]; }
            @Override public long getItemId(int pos) { return pos; }

            @Override
            public android.view.View getView(int pos, android.view.View convertView, android.view.ViewGroup parent) {
                ImageView iv;
                if (convertView == null) {
                    iv = new ImageView(ImageTemplates.this);
                    iv.setLayoutParams(new GridView.LayoutParams(150, 150));
                    iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    iv.setPadding(8, 8, 8, 8);
                } else {
                    iv = (ImageView) convertView;
                }
                iv.setImageResource(imageResources[pos]);
                return iv;
            }
        });

        gridView.setOnItemClickListener((parent, view, pos, id) ->
                Toast.makeText(this, "Selected: " + imageCaptions[pos], Toast.LENGTH_SHORT).show());

        // ═══════════════════════════════════════════
        // 5. ImageButton (button that IS an image)
        // ═══════════════════════════════════════════
        ImageButton imgBtn = findViewById(R.id.imgBtn);
        imgBtn.setOnClickListener(v ->
                Toast.makeText(this, "ImageButton tapped!", Toast.LENGTH_SHORT).show());

        // ═══════════════════════════════════════════
        // 6. Change image based on condition
        // ═══════════════════════════════════════════
        ImageView ivStatus = findViewById(R.id.ivStatus);
        ToggleButton toggle = findViewById(R.id.toggleStatus);
        toggle.setOnCheckedChangeListener((btn, isChecked) -> {
            if (isChecked) {
                ivStatus.setImageResource(android.R.drawable.presence_online);
            } else {
                ivStatus.setImageResource(android.R.drawable.presence_offline);
            }
        });
    }
}
