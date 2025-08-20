package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface PasswordModelModelBuilder {
    /* renamed from: id */
    PasswordModelModelBuilder mo7078id(long p0);

    /* renamed from: id */
    PasswordModelModelBuilder mo7079id(long p0, long p1);

    /* renamed from: id */
    PasswordModelModelBuilder mo7080id(CharSequence p0);

    /* renamed from: id */
    PasswordModelModelBuilder mo7081id(CharSequence p0, long p1);

    /* renamed from: id */
    PasswordModelModelBuilder mo7082id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    PasswordModelModelBuilder mo7083id(Number... p0);

    PasswordModelModelBuilder onBind(OnModelBoundListener<PasswordModelModel_, PasswordModel> listener);

    PasswordModelModelBuilder onUnbind(OnModelUnboundListener<PasswordModelModel_, PasswordModel> listener);

    PasswordModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<PasswordModelModel_, PasswordModel> listener);

    PasswordModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PasswordModelModel_, PasswordModel> listener);

    /* renamed from: spanSizeOverride */
    PasswordModelModelBuilder mo7084spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
