package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LobbyLeagueModelModelBuilder {
    LobbyLeagueModelModelBuilder callbackData(LobbyViewModel.Navigation.NavToEventsFragment callbackData);

    LobbyLeagueModelModelBuilder clickAction(Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> clickAction);

    LobbyLeagueModelModelBuilder clickItem(View.OnClickListener clickItem);

    LobbyLeagueModelModelBuilder clickItem(final OnModelClickListener<LobbyLeagueModelModel_, LobbyLeagueModel> clickItem);

    LobbyLeagueModelModelBuilder dataOwnership(int stringRes);

    LobbyLeagueModelModelBuilder dataOwnership(int stringRes, Object... formatArgs);

    LobbyLeagueModelModelBuilder dataOwnership(CharSequence dataOwnership);

    LobbyLeagueModelModelBuilder dataOwnershipQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    LobbyLeagueModelModelBuilder icon(int stringRes);

    LobbyLeagueModelModelBuilder icon(int stringRes, Object... formatArgs);

    LobbyLeagueModelModelBuilder icon(CharSequence icon);

    LobbyLeagueModelModelBuilder iconQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: id */
    LobbyLeagueModelModelBuilder mo6892id(long p0);

    /* renamed from: id */
    LobbyLeagueModelModelBuilder mo6893id(long p0, long p1);

    /* renamed from: id */
    LobbyLeagueModelModelBuilder mo6894id(CharSequence p0);

    /* renamed from: id */
    LobbyLeagueModelModelBuilder mo6895id(CharSequence p0, long p1);

    /* renamed from: id */
    LobbyLeagueModelModelBuilder mo6896id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LobbyLeagueModelModelBuilder mo6897id(Number... p0);

    LobbyLeagueModelModelBuilder lineCount(int stringRes);

    LobbyLeagueModelModelBuilder lineCount(int stringRes, Object... formatArgs);

    LobbyLeagueModelModelBuilder lineCount(CharSequence lineCount);

    LobbyLeagueModelModelBuilder lineCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    LobbyLeagueModelModelBuilder liveCount(int stringRes);

    LobbyLeagueModelModelBuilder liveCount(int stringRes, Object... formatArgs);

    LobbyLeagueModelModelBuilder liveCount(CharSequence liveCount);

    LobbyLeagueModelModelBuilder liveCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    LobbyLeagueModelModelBuilder onBind(OnModelBoundListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener);

    LobbyLeagueModelModelBuilder onUnbind(OnModelUnboundListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener);

    LobbyLeagueModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener);

    LobbyLeagueModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener);

    LobbyLeagueModelModelBuilder showBotSpacer(boolean showBotSpacer);

    /* renamed from: spanSizeOverride */
    LobbyLeagueModelModelBuilder mo6898spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    LobbyLeagueModelModelBuilder title(int stringRes);

    LobbyLeagueModelModelBuilder title(int stringRes, Object... formatArgs);

    LobbyLeagueModelModelBuilder title(CharSequence title);

    LobbyLeagueModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    LobbyLeagueModelModelBuilder totalCount(int stringRes);

    LobbyLeagueModelModelBuilder totalCount(int stringRes, Object... formatArgs);

    LobbyLeagueModelModelBuilder totalCount(CharSequence totalCount);

    LobbyLeagueModelModelBuilder totalCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
