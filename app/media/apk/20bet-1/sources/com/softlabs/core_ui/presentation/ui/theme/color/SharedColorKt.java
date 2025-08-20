package com.softlabs.core_ui.presentation.ui.theme.color;

import androidx.compose.material.Colors;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SharedColor.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\"\u0018\u0010\t\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004\"\u0018\u0010\u000b\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004\"\u0018\u0010\r\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004\"\u0018\u0010\u000f\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004\"\u0018\u0010\u0011\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004\"\u0018\u0010\u0013\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0004\"\u0018\u0010\u0015\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0004\"\u0018\u0010\u0017\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"accent", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/material/Colors;", "getAccent", "(Landroidx/compose/material/Colors;)J", NotificationCompat.CATEGORY_EVENT, "getEvent", "grayFont", "getGrayFont", "green", "getGreen", "greenProgress", "getGreenProgress", "salmon", "getSalmon", "shadow", "getShadow", "tabs", "getTabs", "transparent", "getTransparent", "white", "getWhite", "yellow", "getYellow", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SharedColorKt {
    public static final long getEvent(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getEventColor();
    }

    public static final long getTabs(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getTabsColor();
    }

    public static final long getWhite(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getWhiteColor();
    }

    public static final long getGrayFont(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getGrayFontColor();
    }

    public static final long getYellow(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getYellowColor();
    }

    public static final long getAccent(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getAccentColor();
    }

    public static final long getGreen(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getGreenColor();
    }

    public static final long getShadow(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getShadowColor();
    }

    public static final long getSalmon(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getSalmonColor();
    }

    public static final long getGreenProgress(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return ColorKt.getGreenProgressColor();
    }

    public static final long getTransparent(Colors colors) {
        Intrinsics.checkNotNullParameter(colors, "<this>");
        return androidx.compose.ui.graphics.ColorKt.Color(0);
    }
}
