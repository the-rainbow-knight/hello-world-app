#!/usr/bin/env bash
# Hello World Android (Java) sans Android Studio, à lancer dans GitHub Codespaces :
#   bash setup.sh
# Il installe le SDK Android en ligne de commande, crée le projet et compile l'APK.
set -e
cd "$(dirname "$0")"
PROJECT_DIR="$(pwd)"
export ANDROID_HOME="$HOME/android-sdk"
GRADLE_VERSION="8.7"

echo "== 1/5 Java =="
if ! command -v java >/dev/null 2>&1; then
    sudo apt-get update -y
    sudo apt-get install -y openjdk-17-jdk-headless
fi
java -version

echo "== 2/5 SDK Android (outils en ligne de commande) =="
if [ ! -d "$ANDROID_HOME/cmdline-tools/latest" ]; then
    mkdir -p "$ANDROID_HOME/cmdline-tools"
    wget -q https://dl.google.com/android/repository/commandlinetools-linux-11076708_latest.zip -O /tmp/cmdtools.zip
    unzip -q /tmp/cmdtools.zip -d "$ANDROID_HOME/cmdline-tools"
    mv "$ANDROID_HOME/cmdline-tools/cmdline-tools" "$ANDROID_HOME/cmdline-tools/latest"
    rm /tmp/cmdtools.zip
fi
export PATH="$PATH:$ANDROID_HOME/cmdline-tools/latest/bin"
yes | sdkmanager --licenses > /dev/null || true
sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"

echo "== 3/5 Gradle $GRADLE_VERSION =="
if [ ! -d "$HOME/gradle/gradle-$GRADLE_VERSION" ]; then
    mkdir -p "$HOME/gradle"
    wget -q "https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip" -O /tmp/gradle.zip
    unzip -q /tmp/gradle.zip -d "$HOME/gradle"
    rm /tmp/gradle.zip
fi

echo "== 4/5 Création du projet =="
mkdir -p app/src/main/java/com/example/helloandroid

cat > settings.gradle <<'EOF'
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "HelloAndroid"
include ':app'
EOF

cat > build.gradle <<'EOF'
plugins {
    id 'com.android.application' version '8.5.2' apply false
}
EOF

cat > gradle.properties <<'EOF'
org.gradle.jvmargs=-Xmx2g
EOF

echo "sdk.dir=$ANDROID_HOME" > local.properties

cat > .gitignore <<'EOF'
build/
.gradle/
local.properties
EOF

cat > app/build.gradle <<'EOF'
plugins {
    id 'com.android.application'
}

android {
    namespace 'com.example.helloandroid'
    compileSdk 34

    defaultConfig {
        applicationId "com.example.helloandroid"
        minSdk 24
        targetSdk 34
        versionCode 1
        versionName "1.0"
    }

    compileOptions {
        sourceCompatibility JavaVersion.VERSION_17
        targetCompatibility JavaVersion.VERSION_17
    }
}
EOF

cat > app/src/main/AndroidManifest.xml <<'EOF'
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <application
        android:label="Hello"
        android:theme="@android:style/Theme.DeviceDefault.Light">
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>
EOF

cat > app/src/main/java/com/example/helloandroid/MainActivity.java <<'EOF'
package com.example.helloandroid;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("Hello World !");
        tv.setTextSize(28);
        tv.setGravity(Gravity.CENTER);
        setContentView(tv);
    }
}
EOF

# Script pour recompiler plus tard : bash build.sh
cat > build.sh <<'EOF'
#!/usr/bin/env bash
cd "$(dirname "$0")"
export ANDROID_HOME="$HOME/android-sdk"
"$HOME/gradle/gradle-8.7/bin/gradle" assembleDebug
echo
echo "APK : app/build/outputs/apk/debug/app-debug.apk"
EOF
chmod +x build.sh

echo "== 5/5 Compilation (la première fois, ça prend plusieurs minutes) =="
"$HOME/gradle/gradle-$GRADLE_VERSION/bin/gradle" assembleDebug

echo
echo "Terminé. Ton APK est ici : $PROJECT_DIR/app/build/outputs/apk/debug/app-debug.apk"
echo "Clic droit dessus dans l'explorateur à gauche, puis Download."
