package androidx.constraintlayout.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.CorePixelDp;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.android.core.SentryLogcatAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Transition.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Transition", "Landroidx/constraintlayout/compose/Transition;", FirebaseAnalytics.Param.CONTENT, "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Landroidx/constraintlayout/compose/Transition;", "compose_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class TransitionKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Transition$lambda-2$lambda-1  reason: not valid java name */
    public static final float m5755Transition$lambda2$lambda1(float f, float f2) {
        return f2 * f;
    }

    @ExperimentalMotionApi
    public static final Transition Transition(String content, Composer composer, int i) {
        CLObject cLObject;
        Intrinsics.checkNotNullParameter(content, "content");
        composer.startReplaceableGroup(-843488904);
        ComposerKt.sourceInformation(composer, "C(Transition)");
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(CompositionLocalsKt.getLocalDensity());
        ComposerKt.sourceInformationMarkerEnd(composer);
        final float mo388toPx0680j_4 = ((Density) consume).mo388toPx0680j_4(Dp.m5363constructorimpl(1));
        composer.startReplaceableGroup(1157296644);
        ComposerKt.sourceInformation(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean changed = composer.changed(content);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.Companion.getEmpty()) {
            try {
                cLObject = CLParser.parse(content);
            } catch (CLParsingException e) {
                SentryLogcatAdapter.e("CML", "Error parsing JSON " + e);
                cLObject = null;
            }
            rememberedValue = cLObject != null ? new TransitionImpl(cLObject, new CorePixelDp() { // from class: androidx.constraintlayout.compose.TransitionKt$$ExternalSyntheticLambda0
                @Override // androidx.constraintlayout.core.state.CorePixelDp
                public final float toPixels(float f) {
                    float m5755Transition$lambda2$lambda1;
                    m5755Transition$lambda2$lambda1 = TransitionKt.m5755Transition$lambda2$lambda1(mo388toPx0680j_4, f);
                    return m5755Transition$lambda2$lambda1;
                }
            }) : null;
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        return (TransitionImpl) rememberedValue;
    }
}
