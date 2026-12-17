package org.churchpresenter.app.churchpresenter

import org.churchpresenter.helper.action.GuideStep
import org.churchpresenter.helper.action.GuideTour
import org.churchpresenter.helper.helperText
import org.churchpresenter.sharedui.guide.GuideTargets
import org.churchpresenter.sharedui.models.Tabs
import org.churchpresenter.strings.generated.resources.Res
import org.churchpresenter.strings.generated.resources.tour_clear
import org.churchpresenter.strings.generated.resources.tour_new_song
import org.churchpresenter.strings.generated.resources.tour_schedule
import org.churchpresenter.strings.generated.resources.tour_settings
import org.churchpresenter.strings.generated.resources.tour_songs_tab
import org.churchpresenter.strings.generated.resources.tour_take

/** A short walkthrough for new volunteers: what the main screen does and where the key buttons are. */
internal object GettingStartedTour {
    val tour = GuideTour(listOf(
        GuideStep(
            target = GuideTargets.SCHEDULE_PANEL,
            hint = helperText(Res.string.tour_schedule),
        ),
        GuideStep(
            target = GuideTargets.mainTab(Tabs.SONGS),
            hint = helperText(Res.string.tour_songs_tab),
        ),
        GuideStep(
            target = GuideTargets.NEW_SONG,
            hint = helperText(Res.string.tour_new_song),
        ),
        GuideStep(
            target = GuideTargets.TAKE,
            hint = helperText(Res.string.tour_take),
        ),
        GuideStep(
            target = GuideTargets.CLEAR_OUTPUT,
            hint = helperText(Res.string.tour_clear),
        ),
        GuideStep(
            target = GuideTargets.SETTINGS_BUTTON,
            hint = helperText(Res.string.tour_settings),
        ),
    ))
}
