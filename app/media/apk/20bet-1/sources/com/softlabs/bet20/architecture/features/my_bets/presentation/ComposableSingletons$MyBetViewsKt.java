package com.softlabs.bet20.architecture.features.my_bets.presentation;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.softlabs.bet20.R;
import com.softlabs.core_ui.presentation.components.action_bar.ActionBarComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetViews.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$MyBetViewsKt {
    public static final ComposableSingletons$MyBetViewsKt INSTANCE = new ComposableSingletons$MyBetViewsKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f72lambda1 = ComposableLambdaKt.composableLambdaInstance(-1035785019, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetViewsKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ActionBar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ActionBar, "$this$ActionBar");
            if ((i & 81) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1035785019, i, -1, "com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetViewsKt.lambda-1.<anonymous> (MyBetViews.kt:93)");
            }
            ActionBarComponentsKt.ActionBarTitle(null, StringResources_androidKt.stringResource(R.string.myBets, composer, 6), null, composer, 0, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-2  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f73lambda2 = ComposableLambdaKt.composableLambdaInstance(721543599, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetViewsKt$lambda-2$1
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
                ComposerKt.traceEventStart(721543599, i, -1, "com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetViewsKt.lambda-2.<anonymous> (MyBetViews.kt:697)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: lambda-3  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f74lambda3 = ComposableLambdaKt.composableLambdaInstance(1700523891, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetViewsKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1700523891, i, -1, "com.softlabs.bet20.architecture.features.my_bets.presentation.ComposableSingletons$MyBetViewsKt.lambda-3.<anonymous> (MyBetViews.kt:696)");
                }
                SurfaceKt.m1273SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableSingletons$MyBetViewsKt.INSTANCE.m6957getLambda2$app_bet20com_productionRelease(), composer, 1572864, 63);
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
    public final Function3<RowScope, Composer, Integer, Unit> m6956getLambda1$app_bet20com_productionRelease() {
        return f72lambda1;
    }

    /* renamed from: getLambda-2$app_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6957getLambda2$app_bet20com_productionRelease() {
        return f73lambda2;
    }

    /* renamed from: getLambda-3$app_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6958getLambda3$app_bet20com_productionRelease() {
        return f74lambda3;
    }
}
