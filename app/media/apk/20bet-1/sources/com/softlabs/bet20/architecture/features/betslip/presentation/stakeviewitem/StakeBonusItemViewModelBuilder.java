package com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.core.domain.enums.BonusType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface StakeBonusItemViewModelBuilder {
    StakeBonusItemViewModelBuilder clickAction(Function0<Unit> clickAction);

    StakeBonusItemViewModelBuilder disabled(boolean disabled);

    /* renamed from: id */
    StakeBonusItemViewModelBuilder mo6695id(long p0);

    /* renamed from: id */
    StakeBonusItemViewModelBuilder mo6696id(long p0, long p1);

    /* renamed from: id */
    StakeBonusItemViewModelBuilder mo6697id(CharSequence p0);

    /* renamed from: id */
    StakeBonusItemViewModelBuilder mo6698id(CharSequence p0, long p1);

    /* renamed from: id */
    StakeBonusItemViewModelBuilder mo6699id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    StakeBonusItemViewModelBuilder mo6700id(Number... p0);

    StakeBonusItemViewModelBuilder onBind(OnModelBoundListener<StakeBonusItemViewModel_, StakeBonusItemView> listener);

    StakeBonusItemViewModelBuilder onUnbind(OnModelUnboundListener<StakeBonusItemViewModel_, StakeBonusItemView> listener);

    StakeBonusItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> listener);

    StakeBonusItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> listener);

    /* renamed from: spanSizeOverride */
    StakeBonusItemViewModelBuilder mo6701spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    StakeBonusItemViewModelBuilder stake(int stringRes);

    StakeBonusItemViewModelBuilder stake(int stringRes, Object... formatArgs);

    StakeBonusItemViewModelBuilder stake(CharSequence stake);

    StakeBonusItemViewModelBuilder stakeQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    StakeBonusItemViewModelBuilder type(BonusType type);
}
