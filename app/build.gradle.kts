plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.myselfapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.myselfapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    // --- DEPENDENSI DASAR (PASTIKAN INI ADA) ---
    implementation("androidx.core:core-ktx:1.9.0") // Ini yang paling penting untuk diperbaiki
    implementation("androidx.appcompat:appcompat:1.6.1") // Pengganti libs.androidx.appcompat
    implementation("com.google.android.material:material:1.11.0") // Menggunakan versi stabil
    implementation("androidx.activity:activity-ktx:1.8.0") // Menggunakan versi stabil
    implementation("androidx.constraintlayout:constraintlayout:2.1.4") // Pengganti libs.androidx.constraintlayout

    // --- DEPENDENSI PROYEK KAMU ---
    // Splash Screen
    implementation("androidx.core:core-splashscreen:1.0.1")

    // Navigation Component
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    // Room (Database Lokal) - Hanya gunakan KSP
    val room_version = "2.6.1"
    implementation("androidx.room:room-runtime:$room_version")
    implementation("androidx.room:room-ktx:$room_version")
    ksp("androidx.room:room-compiler:$room_version")

    // Glide (Gambar)
    implementation("com.github.bumptech.glide:glide:4.16.0")

    // Circle ImageView
    implementation("de.hdodenhof:circleimageview:3.1.0")

    // ViewPager2
    implementation("androidx.viewpager2:viewpager2:1.1.0")


    // --- DEPENDENSI UNTUK TESTING (BIARKAN SAJA) ---
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}