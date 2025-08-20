package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface TimerLobbyViewItemModelBuilder {
    /* renamed from: id */
    TimerLobbyViewItemModelBuilder mo6934id(long p0);

    /* renamed from: id */
    TimerLobbyViewItemModelBuilder mo6935id(long p0, long p1);

    /* renamed from: id */
    TimerLobbyViewItemModelBuilder mo6936id(CharSequence p0);

    /* renamed from: id */
    TimerLobbyViewItemModelBuilder mo6937id(CharSequence p0, long p1);

    /* renamed from: id */
    TimerLobbyViewItemModelBuilder mo6938id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    TimerLobbyViewItemModelBuilder mo6939id(Number... p0);

    TimerLobbyViewItemModelBuilder onBind(OnModelBoundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener);

    TimerLobbyViewItemModelBuilder onUnbind(OnModelUnboundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener);

    TimerLobbyViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener);

    TimerLobbyViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener);

    /* renamed from: spanSizeOverride */
    TimerLobbyViewItemModelBuilder mo6940spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    TimerLobbyViewItemModelBuilder timerText(int stringRes);

    TimerLobbyViewItemModelBuilder timerText(int stringRes, Object... formatArgs);

    TimerLobbyViewItemModelBuilder timerText(CharSequence timerText);

    TimerLobbyViewItemModelBuilder timerTextQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
