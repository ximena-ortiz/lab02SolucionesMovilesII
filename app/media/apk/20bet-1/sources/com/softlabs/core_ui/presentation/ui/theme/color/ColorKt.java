package com.softlabs.core_ui.presentation.ui.theme.color;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
/* compiled from: Color.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\"\u0016\u0010\u0000\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\"\u0016\u0010\u000b\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\b\"*\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u00060\u0011j\u0002`\u00120\u00100\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\b\"\u0016\u0010\u0014\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0015\u0010\u0003\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\b\"\u0016\u0010\u0018\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0019\u0010\u0003\"\u0016\u0010\u001a\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001b\u0010\u0003\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\b\"\u0016\u0010\u001e\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001f\u0010\u0003\"\u0016\u0010 \u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b!\u0010\u0003\"\u0016\u0010\"\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b#\u0010\u0003\"\u0016\u0010$\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b%\u0010\u0003\"\u0016\u0010&\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b'\u0010\u0003\"\u0016\u0010(\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b)\u0010\u0003\"\u0016\u0010*\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b+\u0010\u0003\"\u0016\u0010,\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b-\u0010\u0003\"\u0016\u0010.\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b/\u0010\u0003\"\u0016\u00100\u001a\u00020\u0001ø\u0001\u0000¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b1\u0010\u0003\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006ø\u0001\u0000¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"accentColor", "Landroidx/compose/ui/graphics/Color;", "getAccentColor", "()J", "J", "accentGreenGradient", "", "getAccentGreenGradient", "()Ljava/util/List;", "accentRedGradient", "getAccentRedGradient", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "getBackgroundColor", "comboBoostProgressColors", "getComboBoostProgressColors", "comboShadowColors", "Lkotlin/Pair;", "Landroidx/compose/ui/unit/Dp;", "Lcom/softlabs/core_ui/utils/BlurDp;", "getComboShadowColors", "eventColor", "getEventColor", "eventGradientColors", "getEventGradientColors", "grayFontColor", "getGrayFontColor", "greenColor", "getGreenColor", "greenGradientColors", "getGreenGradientColors", "greenProgressColor", "getGreenProgressColor", "redColor", "getRedColor", "redShadowColor", "getRedShadowColor", "salmonColor", "getSalmonColor", "secondaryColor", "getSecondaryColor", "shadowColor", "getShadowColor", "tabsColor", "getTabsColor", "textColor", "getTextColor", "whiteColor", "getWhiteColor", "yellowColor", "getYellowColor", "yellowGradientColors", "getYellowGradientColors", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ColorKt {
    private static final List<Pair<Color, Dp>> comboShadowColors;
    private static final long backgroundColor = androidx.compose.ui.graphics.ColorKt.Color(4278523693L);
    private static final long eventColor = androidx.compose.ui.graphics.ColorKt.Color(4279313725L);
    private static final long tabsColor = androidx.compose.ui.graphics.ColorKt.Color(4282273379L);
    private static final long secondaryColor = androidx.compose.ui.graphics.ColorKt.Color(4281286483L);
    private static final long whiteColor = Color.Companion.m3103getWhite0d7_KjU();
    private static final long grayFontColor = androidx.compose.ui.graphics.ColorKt.Color(4288720834L);
    private static final long redColor = androidx.compose.ui.graphics.ColorKt.Color(4293864749L);
    private static final long yellowColor = androidx.compose.ui.graphics.ColorKt.Color(4294956092L);
    private static final long accentColor = androidx.compose.ui.graphics.ColorKt.Color(4279216144L);
    private static final long greenColor = androidx.compose.ui.graphics.ColorKt.Color(4281389361L);
    private static final long shadowColor = androidx.compose.ui.graphics.ColorKt.Color(1358954495);
    private static final long redShadowColor = androidx.compose.ui.graphics.ColorKt.Color(4294917694L);
    private static final long textColor = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    private static final long greenProgressColor = androidx.compose.ui.graphics.ColorKt.Color(4283165004L);
    private static final long salmonColor = androidx.compose.ui.graphics.ColorKt.Color(4294933369L);
    private static final List<Color> eventGradientColors = CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279313725L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4280111245L))});
    private static final List<Color> yellowGradientColors = CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294937088L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294957916L))});
    private static final List<Color> greenGradientColors = CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4281707318L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4280348705L))});
    private static final List<Color> comboBoostProgressColors = CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4281380375L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4288993598L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4293125961L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4293379145L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294209852L))});
    private static final List<Color> accentGreenGradient = CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4278755337L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4283165004L))});
    private static final List<Color> accentRedGradient = CollectionsKt.listOf((Object[]) new Color[]{Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294917694L)), Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(4294933628L))});

    static {
        float f = 9;
        comboShadowColors = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(2149470348L)), Dp.m5361boximpl(Dp.m5363constructorimpl(18))), TuplesKt.to(Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(2158014402L)), Dp.m5361boximpl(Dp.m5363constructorimpl(f))), TuplesKt.to(Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(3424472971L)), Dp.m5361boximpl(Dp.m5363constructorimpl(f))), TuplesKt.to(Color.m3056boximpl(androidx.compose.ui.graphics.ColorKt.Color(905969663)), Dp.m5361boximpl(Dp.m5363constructorimpl(12)))});
    }

    public static final long getBackgroundColor() {
        return backgroundColor;
    }

    public static final long getEventColor() {
        return eventColor;
    }

    public static final long getTabsColor() {
        return tabsColor;
    }

    public static final long getSecondaryColor() {
        return secondaryColor;
    }

    public static final long getWhiteColor() {
        return whiteColor;
    }

    public static final long getGrayFontColor() {
        return grayFontColor;
    }

    public static final long getRedColor() {
        return redColor;
    }

    public static final long getYellowColor() {
        return yellowColor;
    }

    public static final long getAccentColor() {
        return accentColor;
    }

    public static final long getGreenColor() {
        return greenColor;
    }

    public static final long getShadowColor() {
        return shadowColor;
    }

    public static final long getRedShadowColor() {
        return redShadowColor;
    }

    public static final long getTextColor() {
        return textColor;
    }

    public static final long getGreenProgressColor() {
        return greenProgressColor;
    }

    public static final long getSalmonColor() {
        return salmonColor;
    }

    public static final List<Color> getEventGradientColors() {
        return eventGradientColors;
    }

    public static final List<Color> getYellowGradientColors() {
        return yellowGradientColors;
    }

    public static final List<Color> getGreenGradientColors() {
        return greenGradientColors;
    }

    public static final List<Color> getComboBoostProgressColors() {
        return comboBoostProgressColors;
    }

    public static final List<Color> getAccentGreenGradient() {
        return accentGreenGradient;
    }

    public static final List<Color> getAccentRedGradient() {
        return accentRedGradient;
    }

    public static final List<Pair<Color, Dp>> getComboShadowColors() {
        return comboShadowColors;
    }
}
