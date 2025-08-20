package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterNameData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface PreMatchFilterMainItemEpoxyModelModelBuilder {
    PreMatchFilterMainItemEpoxyModelModelBuilder clickListener(Function0<Unit> clickListener);

    /* renamed from: id */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6979id(long p0);

    /* renamed from: id */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6980id(long p0, long p1);

    /* renamed from: id */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6981id(CharSequence p0);

    /* renamed from: id */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6982id(CharSequence p0, long p1);

    /* renamed from: id */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6983id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6984id(Number... p0);

    PreMatchFilterMainItemEpoxyModelModelBuilder isSelected(boolean isSelected);

    PreMatchFilterMainItemEpoxyModelModelBuilder onBind(OnModelBoundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener);

    PreMatchFilterMainItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener);

    PreMatchFilterMainItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener);

    PreMatchFilterMainItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    PreMatchFilterMainItemEpoxyModelModelBuilder mo6985spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    PreMatchFilterMainItemEpoxyModelModelBuilder text(PreMatchFilterNameData text);
}
