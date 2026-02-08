# Firebase Configuration Sample

## ⚠️ IMPORTANT: You need to add your own google-services.json file!

This file should be placed at:
```
android/app/google-services.json
```

## How to get your google-services.json:

1. Go to **Firebase Console**: https://console.firebase.google.com/

2. Create a new project or select existing project

3. Click on the **Android icon** to add an Android app

4. Enter package name: `com.cyberguardian.app`

5. Download the **google-services.json** file

6. Place it in the `app/` directory of this project

## Firebase Services to Enable:

### 1. Authentication
- Navigate to: **Authentication → Sign-in method**
- Enable: **Anonymous**

### 2. Firestore Database
- Navigate to: **Firestore Database**
- Click: **Create database**
- Select: **Start in test mode** (for development)

### 3. Security Rules (for testing):

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Allow all reads and writes for testing
    // ⚠️ WARNING: Change this before production!
    match /{document=**} {
      allow read, write: if true;
    }
  }
}
```

## Sample google-services.json structure:

```json
{
  "project_info": {
    "project_number": "YOUR_PROJECT_NUMBER",
    "project_id": "your-project-id",
    "storage_bucket": "your-project-id.appspot.com"
  },
  "client": [
    {
      "client_info": {
        "mobilesdk_app_id": "YOUR_APP_ID",
        "android_client_info": {
          "package_name": "com.cyberguardian.app"
        }
      },
      "oauth_client": [],
      "api_key": [
        {
          "current_key": "YOUR_API_KEY"
        }
      ],
      "services": {
        "appinvite_service": {
          "other_platform_oauth_client": []
        }
      }
    }
  ],
  "configuration_version": "1"
}
```

## Note:
- Never commit google-services.json to public repositories
- The file is already in .gitignore for safety
- Each developer needs their own Firebase project configuration
