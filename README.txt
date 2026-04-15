══════════════════════════════════════════════════════════════════════════
  MAD Lab Complete Kit — ICT 3268 | MIT MAHE Manipal
  Android Studio · Java + XML
══════════════════════════════════════════════════════════════════════════

📁 FOLDER STRUCTURE
════════════════════

MAD_Lab_Complete/
│
├── QUICK_REFERENCE_CHEATSHEET.java          ← START HERE — all snippets
│
├── TEMPLATES/                               ← Copy-paste ready templates
│   ├── T00_MEGA_REGISTRATION_PORTAL/        ← Full 6-screen app template
│   │   ├── RegistrationPortal_AllScreens.java
│   │   └── all_layouts.xml
│   │
│   ├── T01_MultiScreen_Navigation/          ← Screen navigation + data passing
│   ├── T02_Toast/                           ← All Toast types
│   ├── T03_Spinner/                         ← Simple + Icon spinner
│   ├── T04_SeekBar_Slider/                  ← SeekBar (0-100, custom min, volume)
│   ├── T05_Popups_Dialogs/                  ← Alert, Confirm, Input, Date, Time, Custom
│   ├── T06_Popup_Context_Options_Menu/      ← PopupMenu + ContextMenu + OptionsMenu
│   ├── T07_Images/                          ← ImageView, Image switcher, GridView
│   ├── T08_Input_Controls/                  ← EditText, CheckBox, Radio, Toggle, Switch, Rating
│   ├── T09_SQLite_CRUD/                     ← Full SQLite helper + Registration/Login
│   ├── T10_SharedPreferences/               ← Save/load/clear preferences
│   ├── T11_TabLayout/                       ← TabLayout + ViewPager + Fragments
│   ├── T12_ListView/                        ← Simple + DB-backed + Custom adapter list
│   └── T13_Manifest_Gradle/                 ← AndroidManifest + build.gradle + strings.xml
│
└── LAB_SOLUTIONS/
    ├── Labs1to4_Solutions.java              ← Lab 1,2,3,4 — all questions
    └── Labs5to8_Solutions.java              ← Lab 5,6,7,8 — all questions


🎯 HOW TO USE FOR EXAMSEM
═══════════════════════════

STEP 1: Read the question carefully.
STEP 2: Identify which features are required (see list below).
STEP 3: Copy the matching template(s).
STEP 4: Rename classes, variables, and strings to match your question.
STEP 5: Combine templates — they are designed to work together.


🔍 FEATURE → TEMPLATE MAPPING
═══════════════════════════════

Feature asked                    → Use Template
─────────────────────────────────────────────────
Multiple screens / navigation    → T01 + T00
Toast messages                   → T02
Dropdown / Spinner               → T03
Slider / SeekBar                 → T04
Popup / Alert / Dialog           → T05
Date Picker                      → T05 (section 7)
Time Picker                      → T05 (section 8)
Custom Dialog / Form popup       → T05 (section 9)
Popup Menu (button click)        → T06
Context Menu (long press)        → T06
Options Menu / 3-dot menu        → T06
Images / ImageView               → T07
Image switching / gallery        → T07
CheckBox                         → T08
RadioButton                      → T08
ToggleButton                     → T08
Switch                           → T08
RatingBar                        → T08
Form with validation             → T08
SQLite save/read                 → T09
Login + Register with DB         → T09b + T00
Shared Preferences               → T10
Tabs (3-4 sections)              → T11
List of items                    → T12
Full registration portal         → T00 (use as base)


💡 EXAM TIPS
═════════════

1. ALWAYS register every activity in AndroidManifest.xml
   → Add: <activity android:name=".YourActivityName"/>

2. ALWAYS validate empty fields before saving/navigating
   → if (field.isEmpty()) { et.setError("Required!"); return; }

3. ALWAYS close Cursor after SQLite query
   → cursor.close();

4. For TabLayout, add to build.gradle:
   → implementation 'com.google.android.material:material:1.10.0'

5. Pass data between activities using Intent.putExtra()
   → Receive with getIntent().getStringExtra("key")

6. For back navigation: just call finish() — don't create new intent

7. To lock checkboxes after submit:
   → cb.setEnabled(false);

8. To reset a Spinner to first item:
   → spinner.setSelection(0);

9. SQLite database file location (to view with DB Browser):
   → /data/data/<package.name>/databases/

10. SharedPrefs XML file location:
    → /data/data/<package.name>/shared_prefs/


📋 COMMON LAYOUTS QUICK REFERENCE
════════════════════════════════════

LinearLayout  → vertical/horizontal stack
RelativeLayout → position relative to other views
ConstraintLayout → flexible, recommended
FrameLayout   → stack/overlay views
TableLayout   → rows and columns
GridLayout    → grid arrangement
ScrollView    → makes content scrollable (wrap LinearLayout)

Input XML types:
  android:inputType="text"              → normal text
  android:inputType="textEmailAddress"  → email
  android:inputType="textPassword"      → hidden password
  android:inputType="phone"             → phone number
  android:inputType="number"            → integer
  android:inputType="numberDecimal"     → decimal
  android:inputType="textMultiLine"     → multi-line text

══════════════════════════════════════════════════════════════════════════
  Good luck for your End Sem! 🎓
══════════════════════════════════════════════════════════════════════════
