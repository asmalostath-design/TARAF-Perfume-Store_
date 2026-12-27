# 🌸 TARAF – Perfume Store

## 📱 Project Overview

TARAF is an Android application designed to display and
manage a collection of perfumes through an elegant and
user-friendly interface.

The application allows users to browse, search, add,
edit and delete perfumes. All perfume data is stored
locally using Room Database to ensure data persistence
after closing and reopening the application.

## 👩‍💻 Student Information

- Student Name: Asma'a Sameer ALostath
- Student ID: 2320233241
- Course: Mobile App Development 1
- Instructor: Ibrahim O. I. Kaware
- Project Type: Final Project

## ✨ Features

- Display perfumes using RecyclerView.
- Switch between Grid and Linear layouts.
- Save layout preferences using SharedPreferences.
- Search perfumes by name or category.
- View complete perfume details.
- Add new perfumes.
- Edit existing perfumes.
- Delete perfumes with a confirmation dialog.
- Select perfume images from the device.
- Validate user input.
- Open the phone dialer using Implicit Intent.
- Display Toast messages.
- Store data permanently using Room Database.
- Automatically update displayed data using LiveData.

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Application programming |
| XML | User interface design |
| Android Studio | Development environment |
| ConstraintLayout | Flexible UI design |
| RecyclerView | Dynamic product display |
| CardView | Custom perfume cards |
| Room Database | Local data storage |
| ViewModel | UI data management |
| LiveData | Automatic UI updates |
| Repository | Data access management |
| SharedPreferences | Saving layout preferences |
| Glide | Image loading |

## 🏗️ Application Architecture

The application follows the MVVM architecture
with a Repository layer.

```text
Activities
    ↕
ViewModel
    ↕
Repository
    ↕
DAO
    ↕
Room Database
```

Database operations are separated from the user interface.
The Activities observe LiveData provided by the ViewModel.

## 📂 Project Structure

```text
com.example.taraf
│
├── MainActivity.java
├── DetailsActivity.java
├── AddEditActivity.java
├── Perfume.java
├── PerfumeAdapter.java
├── PerfumeDao.java
├── PerfumeDatabase.java
├── PerfumeRepository.java
└── PerfumeViewModel.java
```
## 🎥 Project Demonstration

Watch the full demonstration of the TARAF Perfume Store application,
including its features, user interface, database implementation,
and application architecture.

### ▶️ [Watch the Project Video on YouTube](https://youtu.be/rXXTw9O2yKg)
## 📲 Application Screens

### 1. Home Screen

Displays all available perfumes and allows users to
search, switch layouts and add new perfumes.

### 2. Perfume Details Screen

Displays the selected perfume's image, name, price,
size, category and description.

Users can also edit, delete or contact the store.

### 3. Add / Edit Perfume Screen

Allows users to enter perfume information, select
an image and save changes to the local database.

## 🗄️ Database

The application uses Room Database with the following
components:

- Perfume Entity
- PerfumeDao
- PerfumeDatabase

Supported CRUD operations:

- Create
- Read
- Update
- Delete

## 🚀 How to Run the Project

1. Clone or download this repository.
2. Open the project using Android Studio.
3. Install the required Android SDK.
4. Sync the project with Gradle.
5. Connect an Android device or start an emulator.
6. Click Run.

Minimum Android Version: Android 7.0 (API 24).

### Build APK

On Windows:

```bash
gradlew.bat assembleDebug
```

On macOS or Linux:

```bash
./gradlew assembleDebug
```

## 📥 Download APK

Download the Android application from the following link:

[Download TARAF APK](apk/TARAF.apk)

## 🎥 Project Demonstration

[Watch the Project Video](YOUR_VIDEO_LINK)

## 🎓 Academic Information

This application was developed as a final project
for the Mobile App Development 1 course.
