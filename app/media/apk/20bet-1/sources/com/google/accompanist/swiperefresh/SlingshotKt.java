package com.google.accompanist.swiperefresh;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import io.sentry.protocol.ViewHierarchyNode;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
/* compiled from: Slingshot.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a%\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"MaxProgressArc", "", "rememberUpdatedSlingshot", "Lcom/google/accompanist/swiperefresh/Slingshot;", "offsetY", "maxOffsetY", ViewHierarchyNode.JsonKeys.HEIGHT, "", "(FFILandroidx/compose/runtime/Composer;I)Lcom/google/accompanist/swiperefresh/Slingshot;", "swiperefresh_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SlingshotKt {
    public static final float MaxProgressArc = 0.8f;

    public static final Slingshot rememberUpdatedSlingshot(float f, float f2, int i, Composer composer, int i2) {
        composer.startReplaceableGroup(-2136847435);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2136847435, i2, -1, "com.google.accompanist.swiperefresh.rememberUpdatedSlingshot (Slingshot.kt:40)");
        }
        float min = Math.min(1.0f, f / f2);
        float max = (Math.max(min - 0.4f, 0.0f) * 5) / 3;
        float f3 = 2;
        float max2 = Math.max(0.0f, Math.min(Math.abs(f) - f2, f2 * f3) / f2) / 4;
        float pow = (max2 - ((float) Math.pow(max2, 2))) * f3;
        int i3 = (((int) ((f2 * min) + ((f2 * pow) * f3))) + i) - i;
        float coerceAtMost = RangesKt.coerceAtMost(max * 0.8f, 0.8f);
        float f4 = (((0.4f * max) - 0.25f) + (pow * f3)) * 0.5f;
        float min2 = Math.min(1.0f, max);
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = new Slingshot();
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        Slingshot slingshot = (Slingshot) rememberedValue;
        slingshot.setOffset(i3);
        slingshot.setStartTrim(0.0f);
        slingshot.setEndTrim(coerceAtMost);
        slingshot.setRotation(f4);
        slingshot.setArrowScale(min2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return slingshot;
    }
}
