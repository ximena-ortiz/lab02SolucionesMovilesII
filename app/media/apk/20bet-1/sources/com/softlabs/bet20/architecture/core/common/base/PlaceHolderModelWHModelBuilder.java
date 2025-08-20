package com.softlabs.bet20.architecture.core.common.base;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface PlaceHolderModelWHModelBuilder {
    PlaceHolderModelWHModelBuilder data(PlaceHolderModel data);

    /* renamed from: id */
    PlaceHolderModelWHModelBuilder mo6601id(long p0);

    /* renamed from: id */
    PlaceHolderModelWHModelBuilder mo6602id(long p0, long p1);

    /* renamed from: id */
    PlaceHolderModelWHModelBuilder mo6603id(CharSequence p0);

    /* renamed from: id */
    PlaceHolderModelWHModelBuilder mo6604id(CharSequence p0, long p1);

    /* renamed from: id */
    PlaceHolderModelWHModelBuilder mo6605id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PlaceHolderModelWHModelBuilder mo6606id(Number... p0);

    PlaceHolderModelWHModelBuilder onBind(OnModelBoundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener);

    PlaceHolderModelWHModelBuilder onUnbind(OnModelUnboundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener);

    PlaceHolderModelWHModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener);

    PlaceHolderModelWHModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener);

    /* renamed from: spanSizeOverride */
    PlaceHolderModelWHModelBuilder mo6607spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
