package com.airbnb.epoxy;

import com.airbnb.epoxy.EpoxyModel;
@EpoxyBuildScope
/* loaded from: classes4.dex */
public interface GroupModelBuilder extends ModelCollector {
    /* renamed from: id */
    GroupModelBuilder mo6049id(long j);

    /* renamed from: id */
    GroupModelBuilder mo6050id(long j, long j2);

    /* renamed from: id */
    GroupModelBuilder mo6051id(CharSequence charSequence);

    /* renamed from: id */
    GroupModelBuilder mo6052id(CharSequence charSequence, long j);

    /* renamed from: id */
    GroupModelBuilder mo6053id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* renamed from: id */
    GroupModelBuilder mo6054id(Number... numberArr);

    /* renamed from: layout */
    GroupModelBuilder mo6055layout(int i);

    GroupModelBuilder onBind(OnModelBoundListener<GroupModel_, ModelGroupHolder> onModelBoundListener);

    GroupModelBuilder onUnbind(OnModelUnboundListener<GroupModel_, ModelGroupHolder> onModelUnboundListener);

    GroupModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<GroupModel_, ModelGroupHolder> onModelVisibilityChangedListener);

    GroupModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<GroupModel_, ModelGroupHolder> onModelVisibilityStateChangedListener);

    /* renamed from: shouldSaveViewState */
    GroupModelBuilder mo6056shouldSaveViewState(boolean z);

    /* renamed from: spanSizeOverride */
    GroupModelBuilder mo6057spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
