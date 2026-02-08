# CyberGuardian Android App

A comprehensive parental control application built with **Kotlin** and **Jetpack Compose** for Android, featuring real-time monitoring, threat detection, and role-based access for both parents and administrators.

## 🎯 Features

### For Parents
- **Dashboard Overview**: View screen time, threats blocked, and daily activity summaries
- **Live Activity Monitoring**: Real-time tracking of device usage and app activities
- **Threat Detection Center**: Identify unsafe apps, phishing attempts, and blocked content
- **Daily & Weekly Reports**: Comprehensive insights into child's digital behavior
- **Child Profile Management**: Add and manage multiple child profiles
- **Device Pairing**: QR code, manual code, or link-based device pairing

### For Administrators
- **System Dashboard**: Monitor overall platform health and statistics
- **User Management**: View, manage, and remove user accounts
- **Threat Analytics**: Global threat feed and security monitoring
- **Audit Logs**: Track all system activities and user actions
- **System Health**: Monitor CPU, RAM, and API performance

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Backend**: Firebase
  - Authentication (Anonymous + Custom Tokens)
  - Firestore Database
- **Navigation**: Jetpack Navigation Compose
- **State Management**: Kotlin Flows & StateFlow
- **Dependencies**:
  - Material Icons Extended
  - Accompanist (System UI Controller)
  - Coil (Image Loading)

## 📋 Prerequisites

Before running this project, ensure you have:

1. **Android Studio** (Hedgehog | 2023.1.1 or later)
2. **JDK** 17 or higher
3. **Android SDK** (API 34 recommended)
4. **Firebase Project** with:
   - Firestore Database enabled
   - Authentication (Anonymous sign-in enabled)
   - `google-services.json` configuration file

## 🚀 Setup Instructions

### 1. Clone or Extract the Project

```bash
cd "/Users/yaswanthveer/Desktop/v2 cyber guardian/android"
```

### 2. Firebase Configuration

#### Step 1: Create a Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or use existing one
3. Add an Android app with package name: `com.cyberguardian.app`

#### Step 2: Download google-services.json
1. In Firebase Console, go to Project Settings
2. Download `google-services.json`
3. Place it in: `/android/app/google-services.json`

#### Step 3: Enable Firebase Services
1. **Authentication**:
   - Go to Authentication → Sign-in methods
   - Enable "Anonymous" sign-in
2. **Firestore Database**:
   - Create a Firestore database
   - Start in **test mode** for development
   - Use these security rules for testing:
   
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if true; // WARNING: For development only!
    }
  }
}
```

**⚠️ IMPORTANT**: Update security rules for production!

### 3. Open in Android Studio

1. Launch **Android Studio**
2. Click **"Open an Existing Project"**
3. Navigate to: `/Users/yaswanthveer/Desktop/v2 cyber guardian/android`
4. Click **"OK"**

### 4. Sync Gradle

Android Studio will automatically start syncing Gradle. If not:
- Click **"File" → "Sync Project with Gradle Files"**
- Wait for dependencies to download (this may take a few minutes)

### 5. Build and Run

#### Using Physical Device:
1. Enable **Developer Options** on your Android device
2. Enable **USB Debugging**
3. Connect device via USB
4. Click the **"Run"** button (▶️) in Android Studio
5. Select your device from the list

#### Using Emulator:
1. Click **"Device Manager"** in Android Studio
2. Create a new Virtual Device (recommended: Pixel 5, API 34)
3. Click **"Run"** and select the emulator

## 📱 Using the App

### First Launch - Onboarding
1. Swipe through 4 onboarding screens
2. Click **"Get Started"** on the final screen

### Authentication

#### Parent Access:
- **Email**: Any valid email (e.g., `parent@example.com`)
- **Password**: Any password (minimum 4 characters)
- **Role**: Automatically set to "Parent"

#### Admin Access:
- **Email**: `admin@gmail.com`
- **Password**: Any password (minimum 4 characters)
- **Role**: Automatically set to "Admin"

### Parent Dashboard Navigation
- **Dashboard**: View stats and access reports
- **Activity**: Monitor real-time app usage
- **Threats**: View security alerts and blocked content
- **Settings**: Manage profile and add children

### Admin Dashboard Navigation
- **Overview**: System statistics and health metrics
- **Users**: Manage all registered users
- **System**: Monitor system performance
- **Logs**: View audit trails
- **Threats**: Global threat monitoring

## 📂 Project Structure

```
android/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/cyberguardian/app/
│   │       │   ├── data/
│   │       │   │   └── Models.kt          # Data classes
│   │       │   ├── ui/
│   │       │   │   ├── screens/
│   │       │   │   │   ├── OnboardingScreen.kt
│   │       │   │   │   ├── AuthScreen.kt
│   │       │   │   │   ├── ParentDashboardScreen.kt
│   │       │   │   │   ├── AdminDashboardScreen.kt
│   │       │   │   │   └── AdditionalScreens.kt
│   │       │   │   └── theme/
│   │       │   │       ├── Color.kt
│   │       │   │       ├── Theme.kt
│   │       │   │       └── Type.kt
│   │       │   ├── viewmodel/
│   │       │   │   └── AppViewModel.kt    # State management
│   │       │   ├── MainActivity.kt
│   │       │   └── CyberGuardianApp.kt    # Navigation
│   │       ├── res/
│   │       │   ├── values/
│   │       │   │   ├── strings.xml
│   │       │   │   ├── colors.xml
│   │       │   │   └── themes.xml
│   │       │   └── ...
│   │       ├── AndroidManifest.xml
│   │       └── google-services.json       # ⚠️ You need to add this!
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 🔧 Troubleshooting

### Build Errors

**Error: "google-services.json is missing"**
- Solution: Download from Firebase Console and place in `app/` directory

**Error: "SDK location not found"**
- Solution: Create `local.properties` file with:
  ```
  sdk.dir=/Users/YOUR_USERNAME/Library/Android/sdk
  ```

**Gradle Sync Failed**
- Solution: 
  1. File → Invalidate Caches / Restart
  2. Delete `.gradle` and `.idea` folders
  3. Re-sync project

### Runtime Errors

**Firebase Auth Failed**
- Check: Anonymous sign-in is enabled in Firebase Console
- Verify: `google-services.json` is correctly placed

**Firestore Permission Denied**
- Solution: Update Firestore security rules to allow read/write

### App Crashes on Startup
- Check: Android Studio Logcat for error messages
- Verify: All dependencies are downloaded
- Ensure: Minimum SDK version is 24 or higher

## 🎨 Customization

### Change App Colors
Edit: `app/src/main/java/com/cyberguardian/app/ui/theme/Color.kt`

### Modify App Name
Edit: `app/src/main/res/values/strings.xml`

### Update Package Name
1. Refactor package in Android Studio
2. Update `applicationId` in `app/build.gradle.kts`
3. Update Firebase app configuration

## 📊 Firestore Database Structure

```
artifacts/
└── {appId}/
    └── public/
        └── data/
            ├── users/
            │   └── {userId}/
            │       ├── id
            │       ├── name
            │       ├── email
            │       ├── role
            │       └── status
            ├── children/
            │   └── {childId}/
            │       ├── id
            │       ├── name
            │       ├── age
            │       ├── device
            │       └── parentId
            └── threats/
                └── {threatId}/
                    ├── id
                    ├── type
                    ├── source
                    ├── target
                    ├── status
                    └── parentId
```

## 🔐 Security Notes

1. **Development Mode**: Current setup uses test security rules
2. **Production**: Implement proper authentication and authorization
3. **Firestore Rules**: Update to restrict access based on user roles
4. **API Keys**: Never commit `google-services.json` to public repositories

## 📄 License

This project is provided as-is for educational and demonstration purposes.

## 👨‍💻 Developer

**K. Yaswanth Veer**

For issues or questions, create an issue in the project repository.

## 🙏 Acknowledgments

- Firebase for backend services
- Jetpack Compose for modern Android UI
- Material Design 3 for design system
- All open-source libraries used in this project

---

**Last Updated**: January 2026
**Version**: 1.0.0
**Min SDK**: 24 (Android 7.0)
**Target SDK**: 34 (Android 14)
