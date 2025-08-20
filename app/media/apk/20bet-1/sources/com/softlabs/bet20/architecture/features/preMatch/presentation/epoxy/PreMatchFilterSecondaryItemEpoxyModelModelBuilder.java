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
public interface PreMatchFilterSecondaryItemEpoxyModelModelBuilder {
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder clickListener(Function0<Unit> clickListener);

    /* renamed from: id */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6987id(long p0);

    /* renamed from: id */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6988id(long p0, long p1);

    /* renamed from: id */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6989id(CharSequence p0);

    /* renamed from: id */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6990id(CharSequence p0, long p1);

    /* renamed from: id */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6991id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6992id(Number... p0);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder isEnable(boolean isEnable);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder isSelected(boolean isSelected);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder onBind(OnModelBoundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    PreMatchFilterSecondaryItemEpoxyModelModelBuilder mo6993spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    PreMatchFilterSecondaryItemEpoxyModelModelBuilder text(PreMatchFilterNameData text);
}
