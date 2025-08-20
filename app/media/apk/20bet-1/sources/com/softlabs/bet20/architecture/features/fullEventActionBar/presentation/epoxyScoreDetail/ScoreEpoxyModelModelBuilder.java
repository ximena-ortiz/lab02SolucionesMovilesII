package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.epoxyScoreDetail;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface ScoreEpoxyModelModelBuilder {
    ScoreEpoxyModelModelBuilder backgroundToFirstTeam(int backgroundToFirstTeam);

    ScoreEpoxyModelModelBuilder backgroundToSecondTeam(int backgroundToSecondTeam);

    ScoreEpoxyModelModelBuilder firstTeamText(int stringRes);

    ScoreEpoxyModelModelBuilder firstTeamText(int stringRes, Object... formatArgs);

    ScoreEpoxyModelModelBuilder firstTeamText(CharSequence firstTeamText);

    ScoreEpoxyModelModelBuilder firstTeamTextQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: id */
    ScoreEpoxyModelModelBuilder mo6831id(long p0);

    /* renamed from: id */
    ScoreEpoxyModelModelBuilder mo6832id(long p0, long p1);

    /* renamed from: id */
    ScoreEpoxyModelModelBuilder mo6833id(CharSequence p0);

    /* renamed from: id */
    ScoreEpoxyModelModelBuilder mo6834id(CharSequence p0, long p1);

    /* renamed from: id */
    ScoreEpoxyModelModelBuilder mo6835id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    ScoreEpoxyModelModelBuilder mo6836id(Number... p0);

    ScoreEpoxyModelModelBuilder onBind(OnModelBoundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener);

    ScoreEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener);

    ScoreEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener);

    ScoreEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ScoreEpoxyModelModel_, ScoreEpoxyModel> listener);

    ScoreEpoxyModelModelBuilder secondTeamText(int stringRes);

    ScoreEpoxyModelModelBuilder secondTeamText(int stringRes, Object... formatArgs);

    ScoreEpoxyModelModelBuilder secondTeamText(CharSequence secondTeamText);

    ScoreEpoxyModelModelBuilder secondTeamTextQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: spanSizeOverride */
    ScoreEpoxyModelModelBuilder mo6837spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    ScoreEpoxyModelModelBuilder textColorToFirstTeam(int textColorToFirstTeam);

    ScoreEpoxyModelModelBuilder textColorToSecondTeam(int textColorToSecondTeam);

    ScoreEpoxyModelModelBuilder title(int stringRes);

    ScoreEpoxyModelModelBuilder title(int stringRes, Object... formatArgs);

    ScoreEpoxyModelModelBuilder title(CharSequence title);

    ScoreEpoxyModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
