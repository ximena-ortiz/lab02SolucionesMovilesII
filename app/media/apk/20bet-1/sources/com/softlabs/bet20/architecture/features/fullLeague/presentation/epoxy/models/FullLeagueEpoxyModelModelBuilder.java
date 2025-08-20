package com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventOutcomeStatus;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.OddsWithAnimation;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.TouchListenerState;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface FullLeagueEpoxyModelModelBuilder {
    FullLeagueEpoxyModelModelBuilder backgroundToRoot(FullEventOutcomeStatus backgroundToRoot);

    FullLeagueEpoxyModelModelBuilder clickItem(View.OnClickListener clickItem);

    FullLeagueEpoxyModelModelBuilder clickItem(final OnModelClickListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> clickItem);

    /* renamed from: id */
    FullLeagueEpoxyModelModelBuilder mo6840id(long p0);

    /* renamed from: id */
    FullLeagueEpoxyModelModelBuilder mo6841id(long p0, long p1);

    /* renamed from: id */
    FullLeagueEpoxyModelModelBuilder mo6842id(CharSequence p0);

    /* renamed from: id */
    FullLeagueEpoxyModelModelBuilder mo6843id(CharSequence p0, long p1);

    /* renamed from: id */
    FullLeagueEpoxyModelModelBuilder mo6844id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    FullLeagueEpoxyModelModelBuilder mo6845id(Number... p0);

    FullLeagueEpoxyModelModelBuilder isShowAnimation(boolean isShowAnimation);

    FullLeagueEpoxyModelModelBuilder odds(OddsWithAnimation odds);

    FullLeagueEpoxyModelModelBuilder onBind(OnModelBoundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener);

    FullLeagueEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener);

    FullLeagueEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener);

    FullLeagueEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    FullLeagueEpoxyModelModelBuilder mo6846spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    FullLeagueEpoxyModelModelBuilder title(int stringRes);

    FullLeagueEpoxyModelModelBuilder title(int stringRes, Object... formatArgs);

    FullLeagueEpoxyModelModelBuilder title(CharSequence title);

    FullLeagueEpoxyModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    FullLeagueEpoxyModelModelBuilder touchListener(TouchListenerState touchListener);
}
