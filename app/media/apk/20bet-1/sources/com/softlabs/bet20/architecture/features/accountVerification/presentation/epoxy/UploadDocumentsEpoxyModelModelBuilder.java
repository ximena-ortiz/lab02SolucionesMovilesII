package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface UploadDocumentsEpoxyModelModelBuilder {
    UploadDocumentsEpoxyModelModelBuilder clickUploadAction(Function0<Unit> clickUploadAction);

    /* renamed from: id */
    UploadDocumentsEpoxyModelModelBuilder mo6664id(long p0);

    /* renamed from: id */
    UploadDocumentsEpoxyModelModelBuilder mo6665id(long p0, long p1);

    /* renamed from: id */
    UploadDocumentsEpoxyModelModelBuilder mo6666id(CharSequence p0);

    /* renamed from: id */
    UploadDocumentsEpoxyModelModelBuilder mo6667id(CharSequence p0, long p1);

    /* renamed from: id */
    UploadDocumentsEpoxyModelModelBuilder mo6668id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    UploadDocumentsEpoxyModelModelBuilder mo6669id(Number... p0);

    UploadDocumentsEpoxyModelModelBuilder onBind(OnModelBoundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener);

    UploadDocumentsEpoxyModelModelBuilder onUnbind(OnModelUnboundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener);

    UploadDocumentsEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener);

    UploadDocumentsEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener);

    /* renamed from: spanSizeOverride */
    UploadDocumentsEpoxyModelModelBuilder mo6670spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
