package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface SportViewItemModelBuilder {
    /* renamed from: id */
    SportViewItemModelBuilder mo6913id(long p0);

    /* renamed from: id */
    SportViewItemModelBuilder mo6914id(long p0, long p1);

    /* renamed from: id */
    SportViewItemModelBuilder mo6915id(CharSequence p0);

    /* renamed from: id */
    SportViewItemModelBuilder mo6916id(CharSequence p0, long p1);

    /* renamed from: id */
    SportViewItemModelBuilder mo6917id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    SportViewItemModelBuilder mo6918id(Number... p0);

    SportViewItemModelBuilder onBind(OnModelBoundListener<SportViewItemModel_, SportViewItem> listener);

    SportViewItemModelBuilder onUnbind(OnModelUnboundListener<SportViewItemModel_, SportViewItem> listener);

    SportViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<SportViewItemModel_, SportViewItem> listener);

    SportViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SportViewItemModel_, SportViewItem> listener);

    /* renamed from: spanSizeOverride */
    SportViewItemModelBuilder mo6919spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    SportViewItemModelBuilder sportClickAction(Function0<Unit> sportClickAction);

    SportViewItemModelBuilder sportData(NumberOfSports sportData);
}
