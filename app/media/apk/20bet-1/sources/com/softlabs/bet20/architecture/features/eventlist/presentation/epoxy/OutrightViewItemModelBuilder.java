package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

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
public interface OutrightViewItemModelBuilder {
    OutrightViewItemModelBuilder clickAction(Function0<Unit> clickAction);

    /* renamed from: id */
    OutrightViewItemModelBuilder mo6769id(long p0);

    /* renamed from: id */
    OutrightViewItemModelBuilder mo6770id(long p0, long p1);

    /* renamed from: id */
    OutrightViewItemModelBuilder mo6771id(CharSequence p0);

    /* renamed from: id */
    OutrightViewItemModelBuilder mo6772id(CharSequence p0, long p1);

    /* renamed from: id */
    OutrightViewItemModelBuilder mo6773id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    OutrightViewItemModelBuilder mo6774id(Number... p0);

    OutrightViewItemModelBuilder onBind(OnModelBoundListener<OutrightViewItemModel_, OutrightViewItem> listener);

    OutrightViewItemModelBuilder onUnbind(OnModelUnboundListener<OutrightViewItemModel_, OutrightViewItem> listener);

    OutrightViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<OutrightViewItemModel_, OutrightViewItem> listener);

    OutrightViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OutrightViewItemModel_, OutrightViewItem> listener);

    /* renamed from: spanSizeOverride */
    OutrightViewItemModelBuilder mo6775spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
