package com.softlabs.bet20.architecture.core.common.base;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface PlaceHolderModelMHModelBuilder {
    PlaceHolderModelMHModelBuilder data(PlaceHolderModel data);

    /* renamed from: id */
    PlaceHolderModelMHModelBuilder mo6594id(long p0);

    /* renamed from: id */
    PlaceHolderModelMHModelBuilder mo6595id(long p0, long p1);

    /* renamed from: id */
    PlaceHolderModelMHModelBuilder mo6596id(CharSequence p0);

    /* renamed from: id */
    PlaceHolderModelMHModelBuilder mo6597id(CharSequence p0, long p1);

    /* renamed from: id */
    PlaceHolderModelMHModelBuilder mo6598id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PlaceHolderModelMHModelBuilder mo6599id(Number... p0);

    PlaceHolderModelMHModelBuilder onBind(OnModelBoundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener);

    PlaceHolderModelMHModelBuilder onUnbind(OnModelUnboundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener);

    PlaceHolderModelMHModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener);

    PlaceHolderModelMHModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener);

    /* renamed from: spanSizeOverride */
    PlaceHolderModelMHModelBuilder mo6600spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
