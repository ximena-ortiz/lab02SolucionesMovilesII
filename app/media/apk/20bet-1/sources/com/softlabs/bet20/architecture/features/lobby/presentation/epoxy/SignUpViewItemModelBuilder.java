package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface SignUpViewItemModelBuilder {
    SignUpViewItemModelBuilder clickAction(Function0<Unit> clickAction);

    SignUpViewItemModelBuilder description(boolean description);

    /* renamed from: id */
    SignUpViewItemModelBuilder mo6906id(long p0);

    /* renamed from: id */
    SignUpViewItemModelBuilder mo6907id(long p0, long p1);

    /* renamed from: id */
    SignUpViewItemModelBuilder mo6908id(CharSequence p0);

    /* renamed from: id */
    SignUpViewItemModelBuilder mo6909id(CharSequence p0, long p1);

    /* renamed from: id */
    SignUpViewItemModelBuilder mo6910id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    SignUpViewItemModelBuilder mo6911id(Number... p0);

    SignUpViewItemModelBuilder onBind(OnModelBoundListener<SignUpViewItemModel_, SignUpViewItem> listener);

    SignUpViewItemModelBuilder onUnbind(OnModelUnboundListener<SignUpViewItemModel_, SignUpViewItem> listener);

    SignUpViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<SignUpViewItemModel_, SignUpViewItem> listener);

    SignUpViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SignUpViewItemModel_, SignUpViewItem> listener);

    /* renamed from: spanSizeOverride */
    SignUpViewItemModelBuilder mo6912spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
