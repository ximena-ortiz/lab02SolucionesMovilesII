package com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.CoefWithAnimation;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventOutcomeStatus;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.TouchListenerState;
@EpoxyBuildScope
/* loaded from: classes5.dex */
public interface EpoxyEventModelModelBuilder {
    EpoxyEventModelModelBuilder backgroundToRoot(FullEventOutcomeStatus backgroundToRoot);

    EpoxyEventModelModelBuilder clickItem(View.OnClickListener clickItem);

    EpoxyEventModelModelBuilder clickItem(final OnModelClickListener<EpoxyEventModelModel_, EpoxyEventModel> clickItem);

    EpoxyEventModelModelBuilder coef(CoefWithAnimation coef);

    /* renamed from: id */
    EpoxyEventModelModelBuilder mo6817id(long p0);

    /* renamed from: id */
    EpoxyEventModelModelBuilder mo6818id(long p0, long p1);

    /* renamed from: id */
    EpoxyEventModelModelBuilder mo6819id(CharSequence p0);

    /* renamed from: id */
    EpoxyEventModelModelBuilder mo6820id(CharSequence p0, long p1);

    /* renamed from: id */
    EpoxyEventModelModelBuilder mo6821id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    EpoxyEventModelModelBuilder mo6822id(Number... p0);

    EpoxyEventModelModelBuilder isShowAnimation(boolean isShowAnimation);

    EpoxyEventModelModelBuilder onBind(OnModelBoundListener<EpoxyEventModelModel_, EpoxyEventModel> listener);

    EpoxyEventModelModelBuilder onUnbind(OnModelUnboundListener<EpoxyEventModelModel_, EpoxyEventModel> listener);

    EpoxyEventModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<EpoxyEventModelModel_, EpoxyEventModel> listener);

    EpoxyEventModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<EpoxyEventModelModel_, EpoxyEventModel> listener);

    /* renamed from: spanSizeOverride */
    EpoxyEventModelModelBuilder mo6823spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    EpoxyEventModelModelBuilder title(int stringRes);

    EpoxyEventModelModelBuilder title(int stringRes, Object... formatArgs);

    EpoxyEventModelModelBuilder title(CharSequence title);

    EpoxyEventModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    EpoxyEventModelModelBuilder touchListener(TouchListenerState touchListener);
}
