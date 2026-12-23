# Kazakh Poetry Playlist

**Author: Nurasyl**

## What the program does

This Java program models a small playlist app using poems and Kazakh literary authors as its sample data. Each poem keeps its title, author, duration, play count, and like count. Playlists store poems in order and can share the same poem object. The program demonstrates adding, moving, removing, playing, liking, and reporting on poems.

![UML class diagram](docs/classes.png)

## Compile and run

Requires Java 17 or newer.

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

## Run screenshots

`docs/screenshots/main-output.png` shows the demo output. `docs/screenshots/tests-passing.png` shows the test results.

## Object relationships and encapsulation

`getArtist()` returns the existing `Artist` object because an artist is immutable: its fields are final and there are no setters, so callers cannot change it. `getSongs()` returns a new array because an array can be modified; returning the playlist's internal array would let callers replace or reorder its songs.

The link between `Playlist` and `Song` is aggregation because a song can exist without a playlist and can be shared by multiple playlists. One bug I guarded against was forgetting to clear the last occupied array slot after removing a song; the remove method now shifts entries left and sets the freed slot to `null`.

## AI use

ChatGPT was used to draft and review the Java implementation, tests, and README. AI code completion in the IDE should be turned off as required by the assignment.
