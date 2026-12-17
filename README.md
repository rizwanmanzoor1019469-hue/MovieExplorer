# Movie Explorer

Movie Explorer - Android application (Java + XML) with common authentication screens, built for **Mobile Application Development - Assignment 2**.

**Name:** Muhammad Rizwan Manzoor
**Arid No:** 24-ARID-965
**Section:** BSCS 5A (Evening)

## Features
- **Splash screen** - app logo and name, auto-navigates to Login after 2 seconds
- **Login** - email/username + password, validation, links to Register and Forgot Password
- **Register** - name, email, password, confirm password with validation
- **Forgot Password** - email validation and simulated password recovery
- **Reset Password** - new password + confirm password with validation
- **Home** - main modules shown as cards in a 2-column grid (icon + text)
- **Profile** - shows user name and email, with Logout button
- **Dark mode** support using `values-night/colors.xml`

## Navigation Flow
```
Splash -> Login
Login -> Register -> Login
Login -> Forgot Password -> Reset Password -> Login
Login -> Home -> Profile -> Logout -> Login
```

## Technical Details
- Language: Java, XML
- Layouts: LinearLayout (Login, Register, Forgot, Reset), GridLayout (Home), ConstraintLayout (Splash, Profile)
- Navigation: Explicit Intents
- Resources: `strings.xml`, `colors.xml`, `values-night/colors.xml`
- Inputs: `textEmailAddress`, `textPassword`, `textPersonName`
- Validation: empty fields, email format, minimum 6-character password, password match
- Authentication: simulated locally (no backend)

## Test Credentials
- Email: `test@gmail.com` (or username `rizwan`)
- Password: `123456`

## How to Run
1. Clone this repository
2. Open it in Android Studio
3. Run on an emulator or a physical device
