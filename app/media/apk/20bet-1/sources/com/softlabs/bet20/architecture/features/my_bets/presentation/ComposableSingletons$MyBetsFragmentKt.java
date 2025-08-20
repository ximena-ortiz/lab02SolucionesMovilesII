package com.softlabs.bet20.architecture.features.my_bets.presentation;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.softlabs.core_ui.presentation.components.shimmer.MyBetListShimmerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsFragment.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$MyBetsFragmentKt {
    public static final ComposableSingletons$MyBetsFragmentKt INSTANCE = new ComposableSingletons$MyBetsFragmentKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function3<LazyItemScope, Composer, Integer, Unit> f75lambda1 = ComposableLambdaKt.composableLambdaInstance(-816023462, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetsFragmentKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope PagingLazyColumn, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(PagingLazyColumn, "$this$PagingLazyColumn");
            if ((i & 14) == 0) {
                i2 = (composer.changed(PagingLazyColumn) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i2 & 91) != 18 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-816023462, i, -1, "com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetsFragmentKt.lambda-1.<anonymous> (MyBetsFragment.kt:226)");
                }
                MyBetListShimmerKt.MyBetListShimmer(PaddingKt.m552paddingqDBjuR0$default(LazyItemScope.CC.fillParentMaxSize$default(PagingLazyColumn, Modifier.Companion, 0.0f, 1, null), 0.0f, Dp.m5363constructorimpl(16), 0.0f, 0.0f, 13, null), composer, 0, 0);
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
    public final Function3<LazyItemScope, Composer, Integer, Unit> m6959getLambda1$app_bet20com_productionRelease() {
        return f75lambda1;
    }
}
