package com.softlabs.core_ui.presentation.ui.theme;

import androidx.compose.material.Colors;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Theme.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DefaultPalette", "Landroidx/compose/material/Colors;", "SoftLabTheme", "", FirebaseAnalytics.Param.CONTENT, "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ThemeKt {
    private static final Colors DefaultPalette;

    static {
        Colors m1132lightColors2qZNXz8;
        m1132lightColors2qZNXz8 = ColorsKt.m1132lightColors2qZNXz8((r43 & 1) != 0 ? ColorKt.Color(4284612846L) : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getTextColor(), (r43 & 2) != 0 ? ColorKt.Color(4281794739L) : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getTextColor(), (r43 & 4) != 0 ? ColorKt.Color(4278442694L) : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getSecondaryColor(), (r43 & 8) != 0 ? ColorKt.Color(4278290310L) : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getSecondaryColor(), (r43 & 16) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getBackgroundColor(), (r43 & 32) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : 0L, (r43 & 64) != 0 ? ColorKt.Color(4289724448L) : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getRedColor(), (r43 & 128) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getTextColor(), (r43 & 256) != 0 ? Color.Companion.m3092getBlack0d7_KjU() : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getTextColor(), (r43 & 512) != 0 ? Color.Companion.m3092getBlack0d7_KjU() : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getTextColor(), (r43 & 1024) != 0 ? Color.Companion.m3092getBlack0d7_KjU() : com.softlabs.core_ui.presentation.ui.theme.color.ColorKt.getEventColor(), (r43 & 2048) != 0 ? Color.Companion.m3103getWhite0d7_KjU() : 0L);
        DefaultPalette = m1132lightColors2qZNXz8;
    }

    public static final void SoftLabTheme(final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1272966609);
        ComposerKt.sourceInformation(startRestartGroup, "C(SoftLabTheme)");
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changedInstance(content) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !startRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1272966609, i2, -1, "com.softlabs.core_ui.presentation.ui.theme.SoftLabTheme (Theme.kt:25)");
            }
            MaterialThemeKt.MaterialTheme(DefaultPalette, TypographyKt.getTypography(), ShapeKt.getShapes(), content, startRestartGroup, ((i2 << 9) & 7168) | 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.ui.theme.ThemeKt$SoftLabTheme$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                ThemeKt.SoftLabTheme(content, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
