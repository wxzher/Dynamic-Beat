# Dynamic Beat — A Java Rhythm Game

A rhythm game built with **Java Swing** (similar to osu! / Beatmania-style gameplay). Players press the corresponding keys as notes fall onto the judgment line in time with the music, earning scores and building combos.

> 中文版：[README.md](README.md)

## Features

- 🎵 **3 built-in songs**: Answer, Hold me, Smoking
- 🎚️ **Two difficulty levels**: Easy / Hard
- 🎮 **7 key lanes**: `S` `D` `F` `Space` `J` `K` `L`
- ✨ **Multiple judgments**: Perfect / Great / Good / Early / Late / Miss
- 🏆 **Score & combo system**
- 🖼️ **Graphical menu UI**: start, song selection, difficulty selection, back navigation
- 🔊 **Background music & sound effects** (MP3 playback via JLayer)

## Project Structure

```
Dynamic_Beat/
├── src/                          # Source code & resources
│   ├── Dynamic_beat/             # Java source (package Dynamic_beat)
│   │   ├── Main.java             # Entry point
│   │   ├── DynamicBeat.java      # Main window / menu UI
│   │   ├── Game.java             # Core game logic (judgment, scoring, charts)
│   │   ├── Note.java             # Falling note
│   │   ├── Beat.java             # Chart node (time + key)
│   │   ├── Track.java            # Song card (encapsulates song info)
│   │   ├── Music.java            # MP3 playback (based on JLayer)
│   │   └── KeyListener.java      # Keyboard event listener
│   ├── images/                   # Image assets
│   ├── music/                    # Music & sound effects (MP3)
│   └── jar/                      # Third-party library
│       └── jl1.0.1.jar           # JLayer (MP3 decoding/playback)
├── bin/                          # Compiled output (git-ignored)
├── UML.uxf                       # UML class diagram (open with UMLet)
├── 课程设计报告-基于Java的Dynamic Beat小游戏.docx   # Course design report
├── .classpath / .project / .settings   # Eclipse project config
└── README.md
```

## Requirements

- **JDK 17** or later
- No additional dependencies required (JLayer is bundled at `src/jar/jl1.0.1.jar`)

## How to Run

### Option 1: Eclipse (recommended)

1. In Eclipse, choose `File → Import → General → Existing Projects into Workspace`
2. Select the project directory and click `Finish`
3. Make sure the project uses JDK 17 (`Right-click project → Build Path → Configure Build Path`)
4. Navigate to `src → Dynamic_beat → Main.java`, right-click and `Run As → Java Application`

### Option 2: Command line

On macOS / Linux:

```bash
# 1. Compile the sources (output to bin, with JLayer on the classpath)
javac -encoding UTF-8 -cp "src/jar/jl1.0.1.jar" -d bin src/Dynamic_beat/*.java

# 2. Copy resource files (images and music) into bin; resources are loaded from the classpath
cp -r src/images bin/
cp -r src/music bin/

# 3. Run the game
java -cp "bin:src/jar/jl1.0.1.jar" Dynamic_beat.Main
```

> **Windows users**: change the classpath separator `:` to `;` in step 3:
> ```bat
> java -cp "bin;src/jar/jl1.0.1.jar" Dynamic_beat.Main
> ```

## Controls

| Action | Description |
| --- | --- |
| Click `START` | Enter song-selection screen |
| Click left/right arrows `←` / `→` | Switch songs |
| Click `Easy` / `Hard` | Choose difficulty and start the game |
| Click the back button (top-left) | Return to the main menu |
| Click `×` (top-right) | Quit the game |

**Game keys (7 lanes)**:

```
S     D     F     Space     J     K     L
```

When a note falls onto the judgment line, press the matching key; the more accurate the timing, the better the judgment and score.

## Judgment & Scoring

| Judgment | Score |
| --- | --- |
| Perfect | +150 |
| Great | +100 |
| Good | +80 |
| Early / Late | +50 |
| Miss | 0 (combo reset) |

## Technical Highlights

- **Java Swing** GUI with double-buffered rendering to avoid flicker
- **Multithreading**: game loop, note dropping, and music playback each run on separate threads
- **Event listeners**: keyboard (`KeyAdapter`) and mouse (`MouseAdapter` / `MouseMotionAdapter`)
- **MP3 playback** via JLayer (`jl1.0.1.jar`)
- **Chart system**: a `Beat[]` array describes "when and on which key" each note appears

## Related Documents

- `UML.uxf`: UML class diagram, open with [UMLet](https://www.umlet.com/)
- `课程设计报告-基于Java的Dynamic Beat小游戏.docx`: course design report (Word document)

## License

This project is for coursework and educational purposes only.
