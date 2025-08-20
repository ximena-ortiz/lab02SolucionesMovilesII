package com.softlabs.bet20.architecture.features.forecast.presentation.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
/* compiled from: ShakeDialog.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$ShakeDialogKt {
    public static final ComposableSingletons$ShakeDialogKt INSTANCE = new ComposableSingletons$ShakeDialogKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f69lambda1 = ComposableLambdaKt.composableLambdaInstance(-578159730, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.view.ComposableSingletons$ShakeDialogKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-578159730, i, -1, "com.softlabs.bet20.architecture.features.forecast.presentation.view.ComposableSingletons$ShakeDialogKt.lambda-1.<anonymous> (ShakeDialog.kt:124)");
                }
                ShakeDialogKt.ShakeDialog(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.view.ComposableSingletons$ShakeDialogKt$lambda-1$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: getLambda-1$app_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6812getLambda1$app_bet20com_productionRelease() {
        return f69lambda1;
    }
}
