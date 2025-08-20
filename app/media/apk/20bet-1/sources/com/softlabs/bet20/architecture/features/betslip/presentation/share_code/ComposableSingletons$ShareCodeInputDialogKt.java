package com.softlabs.bet20.architecture.features.betslip.presentation.share_code;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ShareCodeInputDialog.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$ShareCodeInputDialogKt {
    public static final ComposableSingletons$ShareCodeInputDialogKt INSTANCE = new ComposableSingletons$ShareCodeInputDialogKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f67lambda1 = ComposableLambdaKt.composableLambdaInstance(1908881647, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ComposableSingletons$ShareCodeInputDialogKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope SwipeToDismissVertical, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(SwipeToDismissVertical, "$this$SwipeToDismissVertical");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1908881647, i, -1, "com.softlabs.bet20.architecture.features.betslip.presentation.share_code.ComposableSingletons$ShareCodeInputDialogKt.lambda-1.<anonymous> (ShareCodeInputDialog.kt:77)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: getLambda-1$app_bet20com_productionRelease  reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6693getLambda1$app_bet20com_productionRelease() {
        return f67lambda1;
    }
}
