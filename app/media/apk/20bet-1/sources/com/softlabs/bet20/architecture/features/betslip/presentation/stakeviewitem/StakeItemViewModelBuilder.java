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
public interface StakeItemViewModelBuilder {
    StakeItemViewModelBuilder clickAction(Function0<Unit> clickAction);

    StakeItemViewModelBuilder disabled(boolean disabled);

    /* renamed from: id */
    StakeItemViewModelBuilder mo6702id(long p0);

    /* renamed from: id */
    StakeItemViewModelBuilder mo6703id(long p0, long p1);

    /* renamed from: id */
    StakeItemViewModelBuilder mo6704id(CharSequence p0);

    /* renamed from: id */
    StakeItemViewModelBuilder mo6705id(CharSequence p0, long p1);

    /* renamed from: id */
    StakeItemViewModelBuilder mo6706id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    StakeItemViewModelBuilder mo6707id(Number... p0);

    StakeItemViewModelBuilder onBind(OnModelBoundListener<StakeItemViewModel_, StakeItemView> listener);

    StakeItemViewModelBuilder onUnbind(OnModelUnboundListener<StakeItemViewModel_, StakeItemView> listener);

    StakeItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<StakeItemViewModel_, StakeItemView> listener);

    StakeItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StakeItemViewModel_, StakeItemView> listener);

    /* renamed from: spanSizeOverride */
    StakeItemViewModelBuilder mo6708spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    StakeItemViewModelBuilder stake(int stringRes);

    StakeItemViewModelBuilder stake(int stringRes, Object... formatArgs);

    StakeItemViewModelBuilder stake(CharSequence stake);

    StakeItemViewModelBuilder stakeQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
