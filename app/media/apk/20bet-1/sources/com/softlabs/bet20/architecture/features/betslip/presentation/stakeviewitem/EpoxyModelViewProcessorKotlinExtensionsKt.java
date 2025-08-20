package com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"stakeBonusItemView", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/stakeviewitem/StakeBonusItemViewModelBuilder;", "Lkotlin/ExtensionFunctionType;", "stakeItemView", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/stakeviewitem/StakeItemViewModelBuilder;", "stakeWalletItemView", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/stakeviewitem/StakeWalletItemViewModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void stakeBonusItemView(ModelCollector modelCollector, Function1<? super StakeBonusItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        StakeBonusItemViewModel_ stakeBonusItemViewModel_ = new StakeBonusItemViewModel_();
        modelInitializer.invoke(stakeBonusItemViewModel_);
        modelCollector.add(stakeBonusItemViewModel_);
    }

    public static final void stakeItemView(ModelCollector modelCollector, Function1<? super StakeItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        StakeItemViewModel_ stakeItemViewModel_ = new StakeItemViewModel_();
        modelInitializer.invoke(stakeItemViewModel_);
        modelCollector.add(stakeItemViewModel_);
    }

    public static final void stakeWalletItemView(ModelCollector modelCollector, Function1<? super StakeWalletItemViewModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        StakeWalletItemViewModel_ stakeWalletItemViewModel_ = new StakeWalletItemViewModel_();
        modelInitializer.invoke(stakeWalletItemViewModel_);
        modelCollector.add(stakeWalletItemViewModel_);
    }
}
