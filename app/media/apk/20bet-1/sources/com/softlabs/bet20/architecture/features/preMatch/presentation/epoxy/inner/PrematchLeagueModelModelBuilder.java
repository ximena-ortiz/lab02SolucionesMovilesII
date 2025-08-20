package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface PrematchLeagueModelModelBuilder {
    PrematchLeagueModelModelBuilder callbackData(SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague callbackData);

    PrematchLeagueModelModelBuilder clickAction(Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> clickAction);

    PrematchLeagueModelModelBuilder clickItem(View.OnClickListener clickItem);

    PrematchLeagueModelModelBuilder clickItem(final OnModelClickListener<PrematchLeagueModelModel_, PrematchLeagueModel> clickItem);

    PrematchLeagueModelModelBuilder dataOwnership(int stringRes);

    PrematchLeagueModelModelBuilder dataOwnership(int stringRes, Object... formatArgs);

    PrematchLeagueModelModelBuilder dataOwnership(CharSequence dataOwnership);

    PrematchLeagueModelModelBuilder dataOwnershipQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PrematchLeagueModelModelBuilder icon(int stringRes);

    PrematchLeagueModelModelBuilder icon(int stringRes, Object... formatArgs);

    PrematchLeagueModelModelBuilder icon(CharSequence icon);

    PrematchLeagueModelModelBuilder iconQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: id */
    PrematchLeagueModelModelBuilder mo7017id(long p0);

    /* renamed from: id */
    PrematchLeagueModelModelBuilder mo7018id(long p0, long p1);

    /* renamed from: id */
    PrematchLeagueModelModelBuilder mo7019id(CharSequence p0);

    /* renamed from: id */
    PrematchLeagueModelModelBuilder mo7020id(CharSequence p0, long p1);

    /* renamed from: id */
    PrematchLeagueModelModelBuilder mo7021id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PrematchLeagueModelModelBuilder mo7022id(Number... p0);

    PrematchLeagueModelModelBuilder lineCount(int stringRes);

    PrematchLeagueModelModelBuilder lineCount(int stringRes, Object... formatArgs);

    PrematchLeagueModelModelBuilder lineCount(CharSequence lineCount);

    PrematchLeagueModelModelBuilder lineCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PrematchLeagueModelModelBuilder liveCount(int stringRes);

    PrematchLeagueModelModelBuilder liveCount(int stringRes, Object... formatArgs);

    PrematchLeagueModelModelBuilder liveCount(CharSequence liveCount);

    PrematchLeagueModelModelBuilder liveCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PrematchLeagueModelModelBuilder onBind(OnModelBoundListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener);

    PrematchLeagueModelModelBuilder onUnbind(OnModelUnboundListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener);

    PrematchLeagueModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener);

    PrematchLeagueModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener);

    PrematchLeagueModelModelBuilder showBotSpacer(boolean showBotSpacer);

    /* renamed from: spanSizeOverride */
    PrematchLeagueModelModelBuilder mo7023spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    PrematchLeagueModelModelBuilder title(int stringRes);

    PrematchLeagueModelModelBuilder title(int stringRes, Object... formatArgs);

    PrematchLeagueModelModelBuilder title(CharSequence title);

    PrematchLeagueModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PrematchLeagueModelModelBuilder totalCount(int stringRes);

    PrematchLeagueModelModelBuilder totalCount(int stringRes, Object... formatArgs);

    PrematchLeagueModelModelBuilder totalCount(CharSequence totalCount);

    PrematchLeagueModelModelBuilder totalCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
