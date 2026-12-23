# Assignment 2 — Playlist

## 1. Description

This Java project simulates a music playlist.
An Artist stores information about a musician.
A Song stores its artist, duration, plays and likes.
A Playlist stores songs in order and supports adding,
removing, moving and playing songs.

## 2. Class Diagram

![UML diagram](docs/classes.png)

## 3. How to Run

Requirements: Java 17 or newer.

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

### Main Output

![Main output](docs/screenshots/main.png)

### Test Results

![Tests](docs/screenshots/tests.png)

## 4. Design and Reflection

### Why can getArtist() return the object?

Artist is immutable. Its fields are private and final,
and it has no setters.

### Why does getSongs() return a new array?

The caller could change the original array if it were
returned directly. A copy protects the playlist's array.

### Why is Playlist–Song an aggregation?

A song can exist independently and can be shared by
multiple playlists.

### Bug and Fix

Initially, my like() method increased plays instead
of likes. I changed it to increase likes.

## 5. AI use
none