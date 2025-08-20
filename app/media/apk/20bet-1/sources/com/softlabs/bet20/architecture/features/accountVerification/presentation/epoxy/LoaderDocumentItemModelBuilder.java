package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface LoaderDocumentItemModelBuilder {
    /* renamed from: id */
    LoaderDocumentItemModelBuilder mo6657id(long p0);

    /* renamed from: id */
    LoaderDocumentItemModelBuilder mo6658id(long p0, long p1);

    /* renamed from: id */
    LoaderDocumentItemModelBuilder mo6659id(CharSequence p0);

    /* renamed from: id */
    LoaderDocumentItemModelBuilder mo6660id(CharSequence p0, long p1);

    /* renamed from: id */
    LoaderDocumentItemModelBuilder mo6661id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    LoaderDocumentItemModelBuilder mo6662id(Number... p0);

    LoaderDocumentItemModelBuilder onBind(OnModelBoundListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener);

    LoaderDocumentItemModelBuilder onUnbind(OnModelUnboundListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener);

    LoaderDocumentItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener);

    LoaderDocumentItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener);

    /* renamed from: spanSizeOverride */
    LoaderDocumentItemModelBuilder mo6663spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
