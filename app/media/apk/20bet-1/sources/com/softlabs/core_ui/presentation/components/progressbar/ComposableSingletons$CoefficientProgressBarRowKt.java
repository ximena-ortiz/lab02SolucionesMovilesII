package com.softlabs.core_ui.presentation.components.progressbar;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
/* compiled from: CoefficientProgressBarRow.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$CoefficientProgressBarRowKt {
    public static final ComposableSingletons$CoefficientProgressBarRowKt INSTANCE = new ComposableSingletons$CoefficientProgressBarRowKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f115lambda1 = ComposableLambdaKt.composableLambdaInstance(-330018600, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.core_ui.presentation.components.progressbar.ComposableSingletons$CoefficientProgressBarRowKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-330018600, i, -1, "com.softlabs.core_ui.presentation.components.progressbar.ComposableSingletons$CoefficientProgressBarRowKt.lambda-1.<anonymous> (CoefficientProgressBarRow.kt:98)");
            }
            CoefficientProgressBarRowKt.CoefficientProgressBarRow(null, 0, null, composer, 0, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: getLambda-1$core_ui_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7158getLambda1$core_ui_bet20com_productionRelease() {
        return f115lambda1;
    }
}
