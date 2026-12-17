# ChurchPresenter — Complete User Manual (A–Z)

> Everything a church needs to put words on the screen — songs, scripture, slides, video, captions and broadcast graphics — in one free, open-source desktop app for Windows, macOS and Linux.

---

## Quick Start

1. **Install**: Download from [churchpresenter.org](https://churchpresenter.org) or build from source (`./gradlew :composeApp:run`)
2. **First run**: The Setup Wizard walks you through Bibles, songs, media folders, and output screens
3. **Set your song folder**: Settings → Songs → **Choose folder** (required before saving songs)
4. **Pick your output screen(s)**: Settings → Projection → assign each connected display a profile

---

## A–Z Reference

### A — Announcements & Timers (F12)
- **Text announcements**: Type a message, pick position (9 anchor points), animation (fade, slide, scroll), colors, loop count
- **Countdown timer**: Duration (e.g., 5:00) or Clock mode (e.g., 10:30 AM) — custom colors, optional "Expired" message at zero
- **Go Live / Clear**: One click to put it on screen, one click to remove
- **Add to Schedule**: Save as a scheduled item for repeat use
- **Stage Monitor**: Send timer/announcement to the confidence screen

### B — Bible & Scripture (F6)
- **Browse**: 66 books, chapters, verses — click to put on screen
- **Search**: Whole Bible or current book; results show match context
- **Multi-verse**: Ctrl/Shift-click to select ranges
- **Dual translation**: Primary + secondary side-by-side or stacked
- **Multi-translation**: Stack any number of translations, each with its own style
- **History**: Jump back to recent passages
- **Cross-references**: See related verses, click to jump
- **Strong's Dictionary**: Hebrew/Greek words with definitions
- **Download translations**: 1,500+ translations in 1,000+ languages (eBible.org, Zefania) — one click install
- **Auto-follow speech**: Connect STT server → app listens for spoken references and stages/goes live automatically

### C — Canvas Scene Composer
- **Layered scenes**: Images, text, video, shapes, gradients, clocks, QR codes, cameras, screen capture, NDI/OMT sources, web pages, Bible verses
- **Dual layouts**: One scene, two layouts (landscape + portrait) — each output draws the matching layout
- **QR codes**: URLs, WiFi, contact cards, email, SMS, etc.

### D — DeckLink / SDI / Blackmagic
- **Output**: Drive DeckLink/SDI devices as outputs (fill + key for hardware keying)
- **Input**: Capture camera/decklink on Canvas
- **ATEM integration**: Upload lower thirds to ATEM media pool, drive upstream key on Go Live

### E — Editor (Songs)
- **New Song**: `+` button in Songs tab → fills template (`[Verse 1]`, `[Chorus]`, etc.)
- **Paste from Clipboard**: Clipboard icon in Songs toolbar → paste web lyrics → first line = title, rest = lyrics, `Verse 1`/`Chorus:` lines become section headers automatically
- **Chords**: Type `[G]Amazing [C]grace` or use Chord Picker — transpose up/down semitones
- **Sections**: `[Verse 1]`, `{Chorus}`, `[Bridge]` — editor splits on these automatically
- **Order**: Drag sections in "In Order" pane to set play sequence
- **Backgrounds**: Per-song or per-section color/gradient/image/video/camera for full screen and lower third
- **Undo / Redo**: Toolbar buttons step back or forward through lyric, chord, order and background changes
- **Save**: Writes `.song` file to your library folder immediately (no restart)

### F — Favorites & Play Counts
- **Star songs**: Click the star in the song list
- **Play counts**: Auto-tracked when a song goes live; shown in Songs tab and Statistics window

### G — Getting Started / Guided Setup
- **Setup Wizard**: First run → Bibles, songs, media, outputs
- **Wick (Helper)**: Help → Show Helper → tip of the day, points at buttons, does simple typed jobs ("make song background blue")

### H — Help & Keyboard Shortcuts
- **Help → Keyboard Shortcuts**: Every action has a shortcut; all rebindable
- **Help → Getting Started Tour**: Interactive walkthrough of main tabs
- **F-keys per tab**: F6 Bible, F7 Songs, F8 Pictures, F9 Presentation, F10 Media, F11 Lower Third, F12 Announcements, F13 Web, F14 Canvas, F15 Q&A, F16 STT, F17 Dictionary, F18 Crossword

### I — Images & Slideshows (F8)
- **Folder-based**: Point to a folder → crossfade/fade/slide transitions, auto-advance, loop
- **Hide slides**: Eye icon on any tile → skipped in auto-advance, still clickable on purpose
- **Thumbnails**: Schedule → Show thumbnails for picture previews

### J — JSON / Data Export
- **Schedule**: Export run of show as PDF (Calendar Manager)
- **Statistics**: CCLI CSV/Excel export (Statistics window)
- **Q&A session**: Export approved questions with votes
- **Settings**: Export/import entire configuration (portable settings)

### K — Keyboard-Driven Operation
All shortcuts rebindable. Key ones:
| Action | Default |
|--------|---------|
| Go Live (Songs/Bible) | Enter / Space |
| Next section/verse | ↓ / → |
| Previous section/verse | ↑ / ← |
| Next line (line mode) | → |
| Previous line | ← |
| Clear screen | Escape |
| Search focus | Ctrl+F |
| New Song | Ctrl+N |

### L — Lower Thirds (F11)
- **Lottie animations**: Drop a folder of `.json` Lottie files → all listed, ready to Go Live
- **Generator**: Built-in Lottie generator — design animated lower thirds without After Effects
- **Text shaping**: Auto / Whole lines / Letter-by-letter (for Tamil, Arabic, Hindi, Thai, etc.)
- **Bible Band**: Animated scripture band — types, scrolls, fades per verse
- **Stage Monitor**: Send lower thirds to confidence screen
- **ATEM upload**: One tap to ATEM media pool with timed upstream key

### M — Media (Audio/Video) (F10)
- **Local files & streams**: HTTP, RTSP, etc. (powered by VLC)
- **Transport controls**: Play, pause, seek, volume, mute, audio device picker
- **Background audio**: Music continues while switching tabs
- **Per-screen scaling**: Fit / Fill / Stretch per output profile
- **Subtitles**: SRT/WebVTT styled per screen (Profiles → Subtitles)

### N — NDI & OMT (Network Video)
- **NDI Output**: Send live content as NDI source (alpha mode = real transparency for lower thirds)
- **NDI Input**: Receive NDI sources on Canvas (camera, graphics, overflow room)
- **OMT Output**: Open-source alternative to NDI — alpha mode with real transparency
- **OMT Input**: Receive OMT sources on Canvas
- **Both ship with the app** — no separate install (NDI needs free NDI Runtime)

### O — OBS Studio & Companion
- **OBS Auto-switch**: Map content types → OBS scenes; ChurchPresenter switches OBS as you Go Live
- **Bitfocus Companion**: Stream Deck buttons for lower thirds, ATEM keys, any content — native Companion Satellite with live status

### P — Profiles & Projection (Settings → Projection)
- **Output profiles**: Named, reusable — each output follows one profile
- **Linked profiles**: Overflow room = Sanctuary + smaller font (inherits, shows source, one-click revert)
- **Per-translation/language styling**: Set base look, then override one translation or song language
- **Preview panel**: Drag margins, position, width, text size, band height on the picture
- **Text boxes**: Give any text element its own box — drag/resize on preview, text shrinks/fits/spills
- **Profile sets**: Save which profile every output uses under a name; one-click restore
- **Browser Source output**: Transparent OBS-ready overlay with true alpha, crossfaded switching

### Q — Q&A (Audience Questions)
- **QR code**: Congregation scans → submits questions from phone
- **Moderation**: Approve/deny/sort/queue before going live
- **Voting**: Upvote approved questions
- **Public access**: Optional — ask over mobile data without WiFi
- **Styled per screen**: Each output profile sets question/QR look

### R — Reports & Statistics (CCLI)
- **Songs tab**: Every song played, with CCLI numbers from your library
- **Bible tab**: Every verse shown
- **Activity tab**: Timeline of what went live when
- **Periods**: Last 3/6/12 months, any year, all time, custom range
- **CCLI export**: Date-filtered CSV/Excel for license reporting
- **Cleanup**: Remove single entry or clear period (asks first)

### S — Songs & Lyrics (F7)
- **Library**: Unlimited songs, unlimited songbooks, folder-based indexing
- **Search**: Title/number — contains, starts-with, exact, phrase; category & songbook filters
- **Bilingual**: Primary + secondary side-by-side or stacked; switch on the fly
- **Display modes**: Per-line or per-section; optional title slides
- **Section order**: Custom play sequence per song (drag in editor)
- **Favorites**: Star songs; filter by favorites
- **Converter**: Import from SongBeamer, OpenLP, OpenSong, FreeShow, Free Worship, EasySlides, Quelea, VideoPsalm, SoftProjector, PDF/Word/PPTX/Keynote
- **Song Library Manager** (Tools → Song Library): Editable grid — bulk edit, renumber, move songbooks, compare translations side-by-side
- **Duplicate song**: Copy icon on a row creates a separate copy in the same songbook (original is untouched)
- **Export selected**: Header button copies the ticked songs' `.song` files to a folder you choose and reports the result in the footer

### T — Themes & Customization
- **14 built-in themes**: Light (church blue), Dark (deep navy), System, plus Warm, Ocean, Rose, Midnight, Forest, Mocha, Studio, Slate, Sand, **Sanctuary** (warm amber/gold, high-contrast for projection in a lit room) and Plum
- **Customize Theme** (View → Customize Theme): Build palette from one accent color on light/dark base; set background, text, secondary, selection, success, warning, error colors; font, text size, list margin (Normal/Thin/Thinner)
- **Interface zoom**: Ctrl+= / Ctrl+- / Ctrl+0 (80%–200%); output screens unaffected
- **Tabs your way**: Icons, labels, or both; custom margin

### U — Updates & Reliability
- **Auto-update checks**: Background, prompts when ready
- **Crash recovery**: Restart → recovers open schedule, tab, selection
- **Launch at login**: Optional (Settings → General)

### V — Video Backgrounds
- **Looping video**: Per-song, per-section, or profile default
- **Stock search**: Pexels/Pixabay search inside app (free API key) + preloaded offline backgrounds

### W — Web Browser (F13)
- **Live websites**: Any URL with bookmarks, navigation, zoom, typing into pages
- **Bookmarks**: Save frequently used pages
- **Browser Source output**: Transparent overlay for OBS

### X — Cross-References (Bible)
- Click cross-reference button on any verse → list of related passages → click to jump

### Y — Your Schedule (Drag & Drop)
- **Build service**: Drag songs, scripture, slides, media, lower thirds, announcements, websites into Schedule
- **Labels**: Color-coded section dividers (Worship, Sermon, Announcements)
- **Notes**: Per-item notes (visible only in Schedule)
- **Thumbnails**: Pictures/slides/videos show first frame
- **Live badge**: Highlight live item → red "LIVE" badge; "Left off" bar after
- **Progress**: Done rows greyed; Reset progress clears it
- **Autosave + crash recovery**: Pick up exactly where you left off
- **Browser view**: Others on network watch schedule live (read-only, no controls)

### Z — Calendar Manager (Tools → Calendar)
- **Month grid**: Every planned service with its own run of show
- **Automated rows**: Start on time / after previous / at offset / repeat / blank outputs at end
- **Templates**: Save service as template → reuse
- **Phone sync**: Pair phone via QR → sees services, run of show, songbooks (end-to-end encrypted)
- **PDF export**: Print run of show
- **Planning Center import**: Bring PCO plan's songs, media, order straight into Schedule (matched against your library)

---

## Troubleshooting Quick Reference

| Problem | Fix |
|---------|-----|
| **Save button grayed out in New Song** | Settings → Songs → Choose folder first |
| **Nothing on second monitor** | Settings → Projection → assign display to a profile; or `CHURCHPRESENTER_FORCE_DEV_WINDOW=true` for dev window |
| **Camera not showing** | Settings → Projection → Camera Capture → pick bundled ffmpeg or your own |
| **NDI not working** | Install free NDI Runtime; Settings → Projection → NDI → enable |
| **Chords not transposing** | Editor → Chord Picker → transpose buttons; Save keeps new key |
| **Bible download fails** | Check internet; some translations require copyright acceptance |
| **Schedule won't load** | File → Open Schedule → pick `.schedule` file; or Calendar → Load into Schedule |
| **Lyrics not splitting into sections** | Use `[Verse 1]`, `{Chorus}`, `[Bridge]` bracketed headers in editor or pasted text |

---

## File Locations (for backup/migration)

| Data | Location |
|------|----------|
| Settings | `~/.churchpresenter/settings.json` |
| Song library | Folder you chose in Settings → Songs |
| Bible translations | `~/.churchpresenter/bibles/` |
| Crash reports | `~/.churchpresenter/crash-reports/` |
| Bible STT logs | `~/.churchpresenter/bible-stt-logs/` |
| Custom themes | `~/.churchpresenter/theme/` |

---

## Getting Help

- **Help → User Manual** — opens this manual on GitHub
- **Help → Keyboard Shortcuts** — searchable, rebindable
- **Help → Getting Started Tour** — interactive
- **Help → Show Helper (Wick)** — tips, button finder, typed commands
- **Documentation**: [churchpresenter.org](https://churchpresenter.org)
- **GitHub Issues**: [github.com/ChurchPresenter/ChurchPresenter/issues](https://github.com/ChurchPresenter/ChurchPresenter/issues)
- **Source**: [github.com/ChurchPresenter/ChurchPresenter](https://github.com/ChurchPresenter/ChurchPresenter) — free, open-source (GPL v3)

---

*ChurchPresenter — Distraction-free worship presentation software. Built by the church, for the church.*