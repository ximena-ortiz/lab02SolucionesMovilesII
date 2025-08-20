package com.google.accompanist.appcompattheme;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.compose.material.Colors;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.Typography;
import androidx.compose.ui.graphics.Color;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppCompatTheme.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aH\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001a \u0010\r\u001a\u00020\u000e*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\u000f"}, d2 = {"AppCompatTheme", "", "context", "Landroid/content/Context;", "readColors", "", "readTypography", "shapes", "Landroidx/compose/material/Shapes;", FirebaseAnalytics.Param.CONTENT, "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroid/content/Context;ZZLandroidx/compose/material/Shapes;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "createAppCompatTheme", "Lcom/google/accompanist/appcompattheme/ThemeParameters;", "appcompat-theme_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AppCompatTheme {
    /* JADX WARN: Removed duplicated region for block: B:102:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018a  */
    @kotlin.Deprecated(message = "\n     accompanist/appcompat-theme is deprecated.\n     The API has moved to accompanist/themeadapter/appcompat.\n     For more migration information, please visit https://google.github.io/accompanist/appcompat-theme/#migration\n    ")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AppCompatTheme(android.content.Context r16, boolean r17, boolean r18, androidx.compose.material.Shapes r19, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.accompanist.appcompattheme.AppCompatTheme.AppCompatTheme(android.content.Context, boolean, boolean, androidx.compose.material.Shapes, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static /* synthetic */ ThemeParameters createAppCompatTheme$default(Context context, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return createAppCompatTheme(context, z, z2);
    }

    @Deprecated(message = "\n     accompanist/appcompat-theme is deprecated.\n     The API has moved to accompanist/themeadapter/appcompat.\n     For more migration information, please visit https://google.github.io/accompanist/appcompat-theme/#migration\n    ")
    public static final ThemeParameters createAppCompatTheme(Context context, boolean z, boolean z2) {
        Colors colors;
        Colors m1131darkColors2qZNXz8$default;
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.styleable.AppCompatThemeAdapterTheme);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(R…pCompatThemeAdapterTheme)");
        if (!obtainStyledAttributes.hasValue(R.styleable.AppCompatThemeAdapterTheme_windowActionBar)) {
            throw new IllegalArgumentException("createAppCompatTheme requires the host context's theme to extend Theme.AppCompat".toString());
        }
        Typography typography = null;
        if (z) {
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatThemeAdapterTheme_isLightTheme, true)) {
                m1131darkColors2qZNXz8$default = ColorsKt.m1132lightColors2qZNXz8((r43 & 1) != 0 ? androidx.compose.ui.graphics.ColorKt.Color(4284612846L) : 0L, (r43 & 2) != 0 ? androidx.compose.ui.graphics.ColorKt.Color(4281794739L) : 0L, (r43 & 4) != 0 ? androidx.compose.ui.graphics.ColorKt.Color(4278442694L) : 0L, (r43 & 8) != 0 ? androidx.compose.ui.graphics.ColorKt.Color(4278290310L) : 0L, (r43 & 16) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : 0L, (r43 & 32) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : 0L, (r43 & 64) != 0 ? androidx.compose.ui.graphics.ColorKt.Color(4289724448L) : 0L, (r43 & 128) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : 0L, (r43 & 256) != 0 ? Color.Companion.m3092getBlack0d7_KjU() : 0L, (r43 & 512) != 0 ? Color.Companion.m3092getBlack0d7_KjU() : 0L, (r43 & 1024) != 0 ? Color.Companion.m3092getBlack0d7_KjU() : 0L, (r43 & 2048) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : 0L);
            } else {
                m1131darkColors2qZNXz8$default = ColorsKt.m1131darkColors2qZNXz8$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
            }
            Colors colors2 = m1131darkColors2qZNXz8$default;
            long m6140getComposeColormxwnekA$default = TypedArrayUtilsKt.m6140getComposeColormxwnekA$default(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorPrimary, 0L, 2, null);
            long m6140getComposeColormxwnekA$default2 = TypedArrayUtilsKt.m6140getComposeColormxwnekA$default(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorPrimaryDark, 0L, 2, null);
            long m6137calculateOnColor8_81llA = ColorKt.m6137calculateOnColor8_81llA(m6140getComposeColormxwnekA$default);
            long m6140getComposeColormxwnekA$default3 = TypedArrayUtilsKt.m6140getComposeColormxwnekA$default(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorAccent, 0L, 2, null);
            long m6137calculateOnColor8_81llA2 = ColorKt.m6137calculateOnColor8_81llA(m6140getComposeColormxwnekA$default3);
            long m6140getComposeColormxwnekA$default4 = TypedArrayUtilsKt.m6140getComposeColormxwnekA$default(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_android_textColorPrimary, 0L, 2, null);
            if (!Color.m3067equalsimpl0(m6140getComposeColormxwnekA$default4, Color.Companion.m3102getUnspecified0d7_KjU())) {
                m6140getComposeColormxwnekA$default4 = Color.m3065copywmQWz5c$default(m6140getComposeColormxwnekA$default4, 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            long j = m6140getComposeColormxwnekA$default4;
            long m1115getSurface0d7_KjU = colors2.m1115getSurface0d7_KjU();
            long m6138calculateOnColorWithTextColorPrimaryOWjLjI = ColorKt.m6138calculateOnColorWithTextColorPrimaryOWjLjI(m1115getSurface0d7_KjU, j);
            long m6140getComposeColormxwnekA$default5 = TypedArrayUtilsKt.m6140getComposeColormxwnekA$default(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_android_colorBackground, 0L, 2, null);
            long m6138calculateOnColorWithTextColorPrimaryOWjLjI2 = ColorKt.m6138calculateOnColorWithTextColorPrimaryOWjLjI(m6140getComposeColormxwnekA$default5, j);
            long m6140getComposeColormxwnekA$default6 = TypedArrayUtilsKt.m6140getComposeColormxwnekA$default(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_colorError, 0L, 2, null);
            colors = colors2.m1103copypvPzIIM((r43 & 1) != 0 ? colors2.m1111getPrimary0d7_KjU() : m6140getComposeColormxwnekA$default, (r43 & 2) != 0 ? colors2.m1112getPrimaryVariant0d7_KjU() : m6140getComposeColormxwnekA$default2, (r43 & 4) != 0 ? colors2.m1113getSecondary0d7_KjU() : m6140getComposeColormxwnekA$default3, (r43 & 8) != 0 ? colors2.m1114getSecondaryVariant0d7_KjU() : m6140getComposeColormxwnekA$default3, (r43 & 16) != 0 ? colors2.m1104getBackground0d7_KjU() : m6140getComposeColormxwnekA$default5, (r43 & 32) != 0 ? colors2.m1115getSurface0d7_KjU() : m1115getSurface0d7_KjU, (r43 & 64) != 0 ? colors2.m1105getError0d7_KjU() : m6140getComposeColormxwnekA$default6, (r43 & 128) != 0 ? colors2.m1108getOnPrimary0d7_KjU() : m6137calculateOnColor8_81llA, (r43 & 256) != 0 ? colors2.m1109getOnSecondary0d7_KjU() : m6137calculateOnColor8_81llA2, (r43 & 512) != 0 ? colors2.m1106getOnBackground0d7_KjU() : m6138calculateOnColorWithTextColorPrimaryOWjLjI2, (r43 & 1024) != 0 ? colors2.m1110getOnSurface0d7_KjU() : m6138calculateOnColorWithTextColorPrimaryOWjLjI, (r43 & 2048) != 0 ? colors2.m1107getOnError0d7_KjU() : ColorKt.m6137calculateOnColor8_81llA(m6140getComposeColormxwnekA$default6), (r43 & 4096) != 0 ? colors2.isLight() : false);
        } else {
            colors = null;
        }
        if (z2) {
            FontFamilyWithWeight fontFamilyOrNull = TypedArrayUtilsKt.getFontFamilyOrNull(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_fontFamily);
            if (fontFamilyOrNull == null) {
                fontFamilyOrNull = TypedArrayUtilsKt.getFontFamilyOrNull(obtainStyledAttributes, R.styleable.AppCompatThemeAdapterTheme_android_fontFamily);
            }
            if (fontFamilyOrNull != null) {
                typography = new Typography(fontFamilyOrNull.getFontFamily(), null, null, null, null, null, null, null, null, null, null, null, null, null, 16382, null);
            }
        }
        ThemeParameters themeParameters = new ThemeParameters(colors, typography);
        obtainStyledAttributes.recycle();
        return themeParameters;
    }
}
