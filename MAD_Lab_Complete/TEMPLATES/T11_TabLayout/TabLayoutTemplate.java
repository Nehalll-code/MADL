package com.example.templates;

// ══════════════════════════════════════════════════════════════════════
// TEMPLATE T11: TAB LAYOUT with ViewPager
// Use when question asks for tabs / swipeable sections
// Add to build.gradle: implementation 'com.google.android.material:material:1.x.x'
// ══════════════════════════════════════════════════════════════════════

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.*;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

public class TabLayoutTemplate extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabs);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager viewPager = findViewById(R.id.viewPager);

        // ── Define tab names ──
        String[] tabNames = {"Home", "Profile", "Settings", "About"};

        viewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager(),
                FragmentPagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {

            @Override
            public Fragment getItem(int position) {
                // Return the fragment for each tab
                return SimpleTabFragment.newInstance(tabNames[position]);
                // Or return specific fragments:
                // case 0: return new HomeFragment();
                // case 1: return new ProfileFragment();
            }

            @Override
            public int getCount() {
                return tabNames.length;
            }

            @Override
            public CharSequence getPageTitle(int position) {
                return tabNames[position];
            }
        });

        tabLayout.setupWithViewPager(viewPager);

        // Optional: Add icons to tabs
        // tabLayout.getTabAt(0).setIcon(R.drawable.ic_home);
        // tabLayout.getTabAt(1).setIcon(R.drawable.ic_person);
    }
}


// ══════════════════════════════════════════════════════════════════════
// GENERIC FRAGMENT — reusable for each tab
// ══════════════════════════════════════════════════════════════════════
class SimpleTabFragment extends Fragment {

    private static final String ARG_TITLE = "title";

    public static SimpleTabFragment newInstance(String title) {
        SimpleTabFragment f = new SimpleTabFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        f.setArguments(args);
        return f;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // You can inflate a custom layout per tab
        // return inflater.inflate(R.layout.fragment_home, container, false);

        // Simple dynamic layout:
        TextView tv = new TextView(getContext());
        tv.setText("This is the " + getArguments().getString(ARG_TITLE) + " tab");
        tv.setTextSize(18);
        tv.setGravity(android.view.Gravity.CENTER);
        tv.setPadding(32, 64, 32, 32);
        return tv;
    }
}
