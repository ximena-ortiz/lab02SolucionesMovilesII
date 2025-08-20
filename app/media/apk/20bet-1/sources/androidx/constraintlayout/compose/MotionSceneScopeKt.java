package androidx.constraintlayout.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.CorePixelDp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MotionSceneScope.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"UNDEFINED_NAME_PREFIX", "", TypedValues.MotionScene.NAME, "Landroidx/constraintlayout/compose/MotionScene;", "motionSceneContent", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/MotionSceneScope;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/constraintlayout/compose/MotionScene;", "compose_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class MotionSceneScopeKt {
    private static final String UNDEFINED_NAME_PREFIX = "androidx.constraintlayout";

    @ExperimentalMotionApi
    public static final MotionScene MotionScene(Function1<? super MotionSceneScope, Unit> motionSceneContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(motionSceneContent, "motionSceneContent");
        composer.startReplaceableGroup(-2122252175);
        ComposerKt.sourceInformation(composer, "C(MotionScene)");
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "C:CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(CompositionLocalsKt.getLocalDensity());
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Density density = (Density) consume;
        CorePixelDp corePixelDp = new CorePixelDp() { // from class: androidx.constraintlayout.compose.MotionSceneScopeKt$$ExternalSyntheticLambda0
            @Override // androidx.constraintlayout.core.state.CorePixelDp
            public final float toPixels(float f) {
                float m5729MotionScene$lambda1$lambda0;
                m5729MotionScene$lambda1$lambda0 = MotionSceneScopeKt.m5729MotionScene$lambda1$lambda0(Density.this, f);
                return m5729MotionScene$lambda1$lambda0;
            }
        };
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.Companion.getEmpty()) {
            rememberedValue = new MotionSceneScope(corePixelDp);
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        MotionSceneScope motionSceneScope = (MotionSceneScope) rememberedValue;
        motionSceneScope.reset$compose_release();
        motionSceneContent.invoke(motionSceneScope);
        composer.startReplaceableGroup(-492369756);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.Companion.getEmpty()) {
            rememberedValue2 = new MotionSceneDslImpl(MapsKt.toMap(motionSceneScope.getConstraintSetsByName$compose_release()), MapsKt.toMap(motionSceneScope.getTransitionsByName$compose_release()));
            composer.updateRememberedValue(rememberedValue2);
        }
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        return (MotionSceneDslImpl) rememberedValue2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: MotionScene$lambda-1$lambda-0  reason: not valid java name */
    public static final float m5729MotionScene$lambda1$lambda0(Density this_with, float f) {
        Intrinsics.checkNotNullParameter(this_with, "$this_with");
        return this_with.mo388toPx0680j_4(Dp.m5363constructorimpl(1));
    }
}
