package com.softlabs.core_ui.presentation.components.effect;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.exifinterface.media.ExifInterface;
import com.softlabs.core_ui.presentation.ViewSideEffect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
/* compiled from: EffectObserver.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\tH\u0007¢\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"LAUNCH_LISTEN_FOR_EFFECTS", "", "EffectObserver", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/core_ui/presentation/ViewSideEffect;", "effect", "Lkotlinx/coroutines/flow/Flow;", "onEach", "Lkotlin/Function1;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "core-ui_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EffectObserverKt {
    public static final String LAUNCH_LISTEN_FOR_EFFECTS = "launch-listen-to-effects";

    public static final <T extends ViewSideEffect> void EffectObserver(final Flow<? extends T> effect, final Function1<? super T, Unit> onEach, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onEach, "onEach");
        Composer startRestartGroup = composer.startRestartGroup(-1652833889);
        ComposerKt.sourceInformation(startRestartGroup, "C(EffectObserver)");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1652833889, i, -1, "com.softlabs.core_ui.presentation.components.effect.EffectObserver (EffectObserver.kt:12)");
        }
        EffectsKt.LaunchedEffect(LAUNCH_LISTEN_FOR_EFFECTS, new EffectObserverKt$EffectObserver$1(effect, onEach, null), startRestartGroup, 70);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.effect.EffectObserverKt$EffectObserver$2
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

            public final void invoke(Composer composer2, int i2) {
                EffectObserverKt.EffectObserver(effect, onEach, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
