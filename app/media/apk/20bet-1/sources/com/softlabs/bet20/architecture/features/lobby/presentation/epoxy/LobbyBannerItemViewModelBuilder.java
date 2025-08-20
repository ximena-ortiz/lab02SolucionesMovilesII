package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LobbyBannerItemViewModelBuilder {
    LobbyBannerItemViewModelBuilder clickAction(Function0<Unit> clickAction);

    LobbyBannerItemViewModelBuilder data(LobbyBannerItemView.LobbyBannerData data);

    /* renamed from: id */
    LobbyBannerItemViewModelBuilder mo6884id(long p0);

    /* renamed from: id */
    LobbyBannerItemViewModelBuilder mo6885id(long p0, long p1);

    /* renamed from: id */
    LobbyBannerItemViewModelBuilder mo6886id(CharSequence p0);

    /* renamed from: id */
    LobbyBannerItemViewModelBuilder mo6887id(CharSequence p0, long p1);

    /* renamed from: id */
    LobbyBannerItemViewModelBuilder mo6888id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LobbyBannerItemViewModelBuilder mo6889id(Number... p0);

    LobbyBannerItemViewModelBuilder onBind(OnModelBoundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener);

    LobbyBannerItemViewModelBuilder onUnbind(OnModelUnboundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener);

    LobbyBannerItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener);

    LobbyBannerItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener);

    /* renamed from: spanSizeOverride */
    LobbyBannerItemViewModelBuilder mo6890spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
