package com.softlabs.core_ui.utils;

import android.animation.ArgbEvaluator;
import androidx.compose.ui.graphics.Color;
import androidx.core.view.ViewCompat;
import com.softlabs.core_ui.presentation.ui.theme.color.ColorKt;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
/* compiled from: ColorUrils.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\f\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0001ø\u0001\u0000\u001a-\u0010\f\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0001ø\u0001\u0000\u001a%\u0010\u0012\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000\u001a2\u0010\u0013\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a2\u0010\u0013\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a1\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0017*\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002ø\u0001\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0002*\u00020\u00068Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\u0002*\u00020\u00018Fø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"androidGraphicsColor", "", "Landroidx/compose/ui/graphics/Color;", "getAndroidGraphicsColor-8_81llA", "(J)I", "composeColorFromHex", "", "getComposeColorFromHex", "(Ljava/lang/String;)J", "composeColorFromInt", "getComposeColorFromInt", "(I)J", "androidColorFromGradientList", "", "progress", "", "maxProgress", "maxDisableProgress", "colorFromGradientList", "composeColorFromGradientList", "(Ljava/util/List;FFI)J", "(Ljava/util/List;III)J", "getIntervalColors", "Lkotlin/Pair;", ProfileMeasurement.UNIT_PERCENT, "intervalPercent", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ColorUrilsKt {
    public static /* synthetic */ long composeColorFromGradientList$default(List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return composeColorFromGradientList((List<Color>) list, i, i2, i3);
    }

    public static final long composeColorFromGradientList(List<Color> list, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return composeColorFromGradientList(list, i, i2, i3);
    }

    public static /* synthetic */ int androidColorFromGradientList$default(List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return androidColorFromGradientList((List<Color>) list, i, i2, i3);
    }

    public static final int androidColorFromGradientList(List<Color> list, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return androidColorFromGradientList(list, i, i2, i3);
    }

    public static /* synthetic */ long composeColorFromGradientList$default(List list, float f, float f2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return composeColorFromGradientList(list, f, f2, i);
    }

    public static final long composeColorFromGradientList(List<Color> list, float f, float f2, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i > f) {
            return ColorKt.getGrayFontColor();
        }
        if (list.size() > 1) {
            return getComposeColorFromInt(colorFromGradientList(list, f, f2));
        }
        if (list.size() == 1) {
            return ((Color) CollectionsKt.first((List<? extends Object>) list)).m3076unboximpl();
        }
        throw new Exception("size list must be greater than zero");
    }

    public static /* synthetic */ int androidColorFromGradientList$default(List list, float f, float f2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return androidColorFromGradientList(list, f, f2, i);
    }

    public static final int androidColorFromGradientList(List<Color> list, float f, float f2, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i > f) {
            return m7186getAndroidGraphicsColor8_81llA(ColorKt.getGrayFontColor());
        }
        if (list.size() > 1) {
            return colorFromGradientList(list, f, f2);
        }
        if (list.size() == 1) {
            return m7186getAndroidGraphicsColor8_81llA(((Color) CollectionsKt.first((List<? extends Object>) list)).m3076unboximpl());
        }
        throw new Exception("size list must be greater than zero");
    }

    private static final int colorFromGradientList(List<Color> list, float f, float f2) {
        float f3 = (f / f2) * 100;
        float size = 100.0f / (list.size() - 1);
        float f4 = (f3 % size) / size;
        if (f3 > 0.0f) {
            if (f4 == 0.0f) {
                f4 = 1.0f;
            }
        }
        if (f3 >= 100.0f) {
            return androidx.compose.ui.graphics.ColorKt.m3120toArgb8_81llA(((Color) CollectionsKt.last((List<? extends Object>) list)).m3076unboximpl());
        }
        Pair<Color, Color> intervalColors = getIntervalColors(list, f3, size);
        Object evaluate = new ArgbEvaluator().evaluate(f4, Integer.valueOf(androidx.compose.ui.graphics.ColorKt.m3120toArgb8_81llA(intervalColors.getFirst().m3076unboximpl())), Integer.valueOf(androidx.compose.ui.graphics.ColorKt.m3120toArgb8_81llA(intervalColors.getSecond().m3076unboximpl())));
        Intrinsics.checkNotNull(evaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) evaluate).intValue();
    }

    public static final long getComposeColorFromInt(int i) {
        String format = String.format("#%06X", Integer.valueOf(i & ViewCompat.MEASURED_SIZE_MASK));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return getComposeColorFromHex(format);
    }

    public static final long getComposeColorFromHex(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "#", false, 2, (Object) null)) {
                str = "#" + str;
            }
            return androidx.compose.ui.graphics.ColorKt.Color(android.graphics.Color.parseColor(str));
        } catch (Exception unused) {
            return Color.Companion.m3103getWhite0d7_KjU();
        }
    }

    /* renamed from: getAndroidGraphicsColor-8_81llA */
    public static final int m7186getAndroidGraphicsColor8_81llA(long j) {
        float f = 255;
        return android.graphics.Color.rgb((int) (Color.m3072getRedimpl(j) * f), (int) (Color.m3071getGreenimpl(j) * f), (int) (Color.m3069getBlueimpl(j) * f));
    }

    private static final Pair<Color, Color> getIntervalColors(List<Color> list, float f, float f2) {
        Color color = (Color) CollectionsKt.firstOrNull((List<? extends Object>) list);
        long m3076unboximpl = color != null ? color.m3076unboximpl() : Color.Companion.m3103getWhite0d7_KjU();
        Color color2 = (Color) CollectionsKt.firstOrNull((List<? extends Object>) list);
        long m3076unboximpl2 = color2 != null ? color2.m3076unboximpl() : Color.Companion.m3103getWhite0d7_KjU();
        Iterator<T> it = list.iterator();
        float f3 = 0.0f;
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            long m3076unboximpl3 = ((Color) next).m3076unboximpl();
            if (i != 0) {
                if (f < f3) {
                    m3076unboximpl = m3076unboximpl2;
                    m3076unboximpl2 = m3076unboximpl3;
                    break;
                }
                m3076unboximpl = m3076unboximpl2;
                m3076unboximpl2 = m3076unboximpl3;
            }
            f3 += f2;
            i = i2;
        }
        return new Pair<>(Color.m3056boximpl(m3076unboximpl), Color.m3056boximpl(m3076unboximpl2));
    }
}
