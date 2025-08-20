package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface IdSwitchModelModelBuilder {
    IdSwitchModelModelBuilder action(Function1<? super Boolean, Unit> action);

    IdSwitchModelModelBuilder checked(boolean checked);

    IdSwitchModelModelBuilder data(RegistrationFieldModel data);

    IdSwitchModelModelBuilder error(String error);

    /* renamed from: id */
    IdSwitchModelModelBuilder mo7063id(long p0);

    /* renamed from: id */
    IdSwitchModelModelBuilder mo7064id(long p0, long p1);

    /* renamed from: id */
    IdSwitchModelModelBuilder mo7065id(CharSequence p0);

    /* renamed from: id */
    IdSwitchModelModelBuilder mo7066id(CharSequence p0, long p1);

    /* renamed from: id */
    IdSwitchModelModelBuilder mo7067id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    IdSwitchModelModelBuilder mo7068id(Number... p0);

    IdSwitchModelModelBuilder onBind(OnModelBoundListener<IdSwitchModelModel_, IdSwitchModel> listener);

    IdSwitchModelModelBuilder onUnbind(OnModelUnboundListener<IdSwitchModelModel_, IdSwitchModel> listener);

    IdSwitchModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<IdSwitchModelModel_, IdSwitchModel> listener);

    IdSwitchModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<IdSwitchModelModel_, IdSwitchModel> listener);

    /* renamed from: spanSizeOverride */
    IdSwitchModelModelBuilder mo7069spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
