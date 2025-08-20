package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface PreMatchAndLeagueModelModelBuilder {
    PreMatchAndLeagueModelModelBuilder clickItem(View.OnClickListener clickItem);

    PreMatchAndLeagueModelModelBuilder clickItem(final OnModelClickListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> clickItem);

    PreMatchAndLeagueModelModelBuilder dataOwnership(int stringRes);

    PreMatchAndLeagueModelModelBuilder dataOwnership(int stringRes, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder dataOwnership(CharSequence dataOwnership);

    PreMatchAndLeagueModelModelBuilder dataOwnershipQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder icon(int stringRes);

    PreMatchAndLeagueModelModelBuilder icon(int stringRes, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder icon(CharSequence icon);

    PreMatchAndLeagueModelModelBuilder iconQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: id */
    PreMatchAndLeagueModelModelBuilder mo7010id(long p0);

    /* renamed from: id */
    PreMatchAndLeagueModelModelBuilder mo7011id(long p0, long p1);

    /* renamed from: id */
    PreMatchAndLeagueModelModelBuilder mo7012id(CharSequence p0);

    /* renamed from: id */
    PreMatchAndLeagueModelModelBuilder mo7013id(CharSequence p0, long p1);

    /* renamed from: id */
    PreMatchAndLeagueModelModelBuilder mo7014id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PreMatchAndLeagueModelModelBuilder mo7015id(Number... p0);

    PreMatchAndLeagueModelModelBuilder lineCount(int stringRes);

    PreMatchAndLeagueModelModelBuilder lineCount(int stringRes, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder lineCount(CharSequence lineCount);

    PreMatchAndLeagueModelModelBuilder lineCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder liveCount(int stringRes);

    PreMatchAndLeagueModelModelBuilder liveCount(int stringRes, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder liveCount(CharSequence liveCount);

    PreMatchAndLeagueModelModelBuilder liveCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder onBind(OnModelBoundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener);

    PreMatchAndLeagueModelModelBuilder onUnbind(OnModelUnboundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener);

    PreMatchAndLeagueModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener);

    PreMatchAndLeagueModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener);

    PreMatchAndLeagueModelModelBuilder roundedSpacer(boolean roundedSpacer);

    PreMatchAndLeagueModelModelBuilder showBotSecondSpacer(boolean showBotSecondSpacer);

    PreMatchAndLeagueModelModelBuilder showBotSpacer(boolean showBotSpacer);

    /* renamed from: spanSizeOverride */
    PreMatchAndLeagueModelModelBuilder mo7016spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    PreMatchAndLeagueModelModelBuilder title(int stringRes);

    PreMatchAndLeagueModelModelBuilder title(int stringRes, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder title(CharSequence title);

    PreMatchAndLeagueModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder totalCount(int stringRes);

    PreMatchAndLeagueModelModelBuilder totalCount(int stringRes, Object... formatArgs);

    PreMatchAndLeagueModelModelBuilder totalCount(CharSequence totalCount);

    PreMatchAndLeagueModelModelBuilder totalCountQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
