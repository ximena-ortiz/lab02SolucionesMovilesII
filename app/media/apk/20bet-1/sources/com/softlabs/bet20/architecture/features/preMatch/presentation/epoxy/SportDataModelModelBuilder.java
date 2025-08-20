package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface SportDataModelModelBuilder {
    SportDataModelModelBuilder clickItem(View.OnClickListener clickItem);

    SportDataModelModelBuilder clickItem(final OnModelClickListener<SportDataModelModel_, SportDataModel> clickItem);

    SportDataModelModelBuilder data(SportsDiscipline data);

    SportDataModelModelBuilder icon(int stringRes);

    SportDataModelModelBuilder icon(int stringRes, Object... formatArgs);

    SportDataModelModelBuilder icon(CharSequence icon);

    SportDataModelModelBuilder iconQuantityRes(int pluralRes, int quantity, Object... formatArgs);

    /* renamed from: id */
    SportDataModelModelBuilder mo6994id(long p0);

    /* renamed from: id */
    SportDataModelModelBuilder mo6995id(long p0, long p1);

    /* renamed from: id */
    SportDataModelModelBuilder mo6996id(CharSequence p0);

    /* renamed from: id */
    SportDataModelModelBuilder mo6997id(CharSequence p0, long p1);

    /* renamed from: id */
    SportDataModelModelBuilder mo6998id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    SportDataModelModelBuilder mo6999id(Number... p0);

    SportDataModelModelBuilder isCircleBottom(boolean isCircleBottom);

    SportDataModelModelBuilder onBind(OnModelBoundListener<SportDataModelModel_, SportDataModel> listener);

    SportDataModelModelBuilder onUnbind(OnModelUnboundListener<SportDataModelModel_, SportDataModel> listener);

    SportDataModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<SportDataModelModel_, SportDataModel> listener);

    SportDataModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SportDataModelModel_, SportDataModel> listener);

    SportDataModelModelBuilder showBotSpacer(boolean showBotSpacer);

    /* renamed from: spanSizeOverride */
    SportDataModelModelBuilder mo7000spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);

    SportDataModelModelBuilder title(int stringRes);

    SportDataModelModelBuilder title(int stringRes, Object... formatArgs);

    SportDataModelModelBuilder title(CharSequence title);

    SportDataModelModelBuilder titleQuantityRes(int pluralRes, int quantity, Object... formatArgs);
}
