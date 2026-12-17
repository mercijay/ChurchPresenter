package org.churchpresenter.songs

import org.churchpresenter.core.models.songs.SongItem

/**
 * The words a pasted lyric sheet uses to head a section, as a regex alternation.
 *
 * Deliberately short: a line is only lifted out as a heading when it is one of these and nothing
 * else, so a lyric that happens to open with "Bridge over troubled water" stays a lyric.
 */
private const val SECTION_NAMES =
    "verse|vers|strophe|chorus|refrain|bridge|pre[\\s-]?chorus|intro|outro|ending|tag|coda|instrumental|interlude"

/** A section name alone on its line, with or without a number and a trailing colon. */
private val plainSectionName = Regex("^($SECTION_NAMES)\\s*\\d*\\s*:?$", RegexOption.IGNORE_CASE)

/**
 * A new song made from [text] pasted off a web page: the first non-blank line is its title and
 * everything under it is its lyrics.
 *
 * A section name written plainly on a line — `Verse 1`, `Chorus:` — becomes the bracketed
 * `[Verse 1]` the song parser divides sections on, so a paste arrives with its verses already
 * split rather than as one long run. Null when [text] holds nothing to make a song of.
 */
internal fun songFromPastedText(text: String, songbook: String = ""): SongItem? {
    val lines = text.replace("\r\n", "\n").lines().map { it.trim() }
    val firstLine = lines.indexOfFirst { it.isNotEmpty() }
    if (firstLine < 0) return null

    val lyrics = lines.drop(firstLine + 1)
        .dropLastWhile { it.isEmpty() }
        .map { bracketedSectionName(it) ?: it }

    return SongItem(
        number = "",
        title = lines[firstLine],
        songbook = songbook,
        lyrics = lyrics,
    )
}

/** [line] as a bracketed section header — `Chorus:` → `[Chorus]` — or null when it is a lyric. */
private fun bracketedSectionName(line: String): String? {
    if (!plainSectionName.matches(line)) return null
    return "[${line.removeSuffix(":").trim()}]"
}
