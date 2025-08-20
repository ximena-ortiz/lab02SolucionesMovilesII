package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface LoaderModelModelBuilder {
    /* renamed from: id */
    LoaderModelModelBuilder mo7070id(long p0);

    /* renamed from: id */
    LoaderModelModelBuilder mo7071id(long p0, long p1);

    /* renamed from: id */
    LoaderModelModelBuilder mo7072id(CharSequence p0);

    /* renamed from: id */
    LoaderModelModelBuilder mo7073id(CharSequence p0, long p1);

    /* renamed from: id */
    LoaderModelModelBuilder mo7074id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoaderModelModelBuilder mo7075id(Number... p0);

    LoaderModelModelBuilder onBind(OnModelBoundListener<LoaderModelModel_, LoaderModel> listener);

    LoaderModelModelBuilder onUnbind(OnModelUnboundListener<LoaderModelModel_, LoaderModel> listener);

    LoaderModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoaderModelModel_, LoaderModel> listener);

    LoaderModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderModelModel_, LoaderModel> listener);

    /* renamed from: spanSizeOverride */
    LoaderModelModelBuilder mo7076spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
