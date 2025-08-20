package com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitRegistrationModel;
import com.softlabs.bet20.architecture.features.start.registration.data.models.BetLimitType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetLimitsPicker.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$BetLimitsPickerKt {
    public static final ComposableSingletons$BetLimitsPickerKt INSTANCE = new ComposableSingletons$BetLimitsPickerKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f76lambda1 = ComposableLambdaKt.composableLambdaInstance(-1953311207, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.ComposableSingletons$BetLimitsPickerKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1953311207, i, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.ComposableSingletons$BetLimitsPickerKt.lambda-1.<anonymous> (BetLimitsPicker.kt:102)");
                }
                BetLimitsPickerKt.BetLimitsPicker(CollectionsKt.listOf((Object[]) new BetLimitRegistrationModel[]{new BetLimitRegistrationModel(0, "test1", "12345", "1233", "€", 1, null, BetLimitType.WAGER_PER_PERIOD), new BetLimitRegistrationModel(1, "test2", "1234567", "1233", "€", 1, null, BetLimitType.WAGER_PER_PERIOD)}), new BetLimitRegistrationModel(1, "test2", "1234567890", "1233", "€", 1, null, BetLimitType.WAGER_PER_PERIOD), null, new Function1<BetLimitRegistrationModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.betLimitsDialog.ComposableSingletons$BetLimitsPickerKt$lambda-1$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(BetLimitRegistrationModel it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BetLimitRegistrationModel betLimitRegistrationModel) {
                        invoke2(betLimitRegistrationModel);
                        return Unit.INSTANCE;
                    }
                }, composer, 3456);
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
    public final Function2<Composer, Integer, Unit> m7090getLambda1$app_bet20com_productionRelease() {
        return f76lambda1;
    }
}
