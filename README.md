# Movie Explorer

Movie Explorer - Android application (Java + XML) with common authentication screens, built for **Mobile Application Development - Assignment 2 and Assignment 3**.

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


---

## Assignment 3 - New Features

Assignment 3 extends the same app. All Assignment 2 screens (Splash, Login, Register, Forgot/Reset Password, Profile) still work.

| Feature | Where |
|---|---|
| **Adapter** | `MovieAdapter` (custom `RecyclerView.Adapter`) with `item_movie.xml` |
| **Data source** | Internal data: `MovieData` (in-memory `ArrayList<Movie>`, 18 sample movies) |
| **Options menu** | Toolbar of `HomeActivity` (`menu_home.xml`): Search, Sort by rating, Sort by title, Toggle dark mode, Profile, About, Logout |
| **Context menu** | Long-press a movie: Add/Remove favourite, Edit title, Delete |
| **Popup menu** | 3-dot button on each movie: View details, Favourite, Share |
| **Tab navigation** | `TabLayout` + `ViewPager2`: Home, Popular, Top Rated, Upcoming, Favourites |
| **Navigation drawer** | `DrawerLayout` + `NavigationView`: modules, Profile, Logout |

### Navigation flow (updated)

```
Splash -> Login -> Home (Toolbar + Tabs + Drawer)
Home tabs: Home | Popular | Top Rated | Upcoming | Favourites
Drawer: Home, Popular, Top Rated, Upcoming, Favourites, Profile, Logout
Profile -> Logout -> Login
```

### Data source
Movies are stored in the in-memory list in `MovieData.java`. Changes (favourites, edit, delete) last until the app is closed.
