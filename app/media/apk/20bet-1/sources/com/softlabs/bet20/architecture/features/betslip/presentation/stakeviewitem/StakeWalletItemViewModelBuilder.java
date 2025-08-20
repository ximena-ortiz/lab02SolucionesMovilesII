package com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface StakeWalletItemViewModelBuilder {
    StakeWalletItemViewModelBuilder clickAction(Function0<Unit> clickAction);

    StakeWalletItemViewModelBuilder disabled(boolean disabled);

    /* renamed from: id */
    StakeWalletItemViewModelBuilder mo6709id(long p0);

    /* renamed from: id */
    StakeWalletItemViewModelBuilder mo6710id(long p0, long p1);

    /* renamed from: id */
    StakeWalletItemViewModelBuilder mo6711id(CharSequence p0);

    /* renamed from: id */
    StakeWalletItemViewModelBuilder mo6712id(CharSequence p0, long p1);

    /* renamed from: id */
    StakeWalletItemViewModelBuilder mo6713id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    StakeWalletItemViewModelBuilder mo6714id(Number... p0);

    StakeWalletItemViewModelBuilder onBind(OnModelBoundListener<StakeWalletItemViewModel_, StakeWalletItemView> listener);

    StakeWalletItemViewModelBuilder onUnbind(OnModelUnboundListener<StakeWalletItemViewModel_, StakeWalletItemView> listener);

    StakeWalletItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<StakeWalletItemViewModel_, StakeWalletItemView> listener);

    StakeWalletItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StakeWalletItemViewModel_, StakeWalletItemView> listener);

    /* renamed from: spanSizeOverride */
    StakeWalletItemViewModelBuilder mo6715spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    StakeWalletItemViewModelBuilder stake(int stringRes);

    StakeWalletItemViewModelBuilder stake(int stringRes, Object... formatArgs);

    StakeWalletItemViewModelBuilder stake(CharSequence stake);

    StakeWalletItemViewModelBuilder stakeQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
