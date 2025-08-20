package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.view.View;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.stories.domain.SmallStory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
@EpoxyBuildScope
/* loaded from: classes6.dex */
public interface StoriesCarouselViewItemModelBuilder {
    StoriesCarouselViewItemModelBuilder clickAction(Function1<? super View, Unit> clickAction);

    StoriesCarouselViewItemModelBuilder data(SmallStory.StaticData data);

    /* renamed from: id */
    StoriesCarouselViewItemModelBuilder mo6920id(long p0);

    /* renamed from: id */
    StoriesCarouselViewItemModelBuilder mo6921id(long p0, long p1);

    /* renamed from: id */
    StoriesCarouselViewItemModelBuilder mo6922id(CharSequence p0);

    /* renamed from: id */
    StoriesCarouselViewItemModelBuilder mo6923id(CharSequence p0, long p1);

    /* renamed from: id */
    StoriesCarouselViewItemModelBuilder mo6924id(CharSequence p0, CharSequence... p1);

    /* renamed from: id */
    StoriesCarouselViewItemModelBuilder mo6925id(Number... p0);

    StoriesCarouselViewItemModelBuilder onBind(OnModelBoundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener);

    StoriesCarouselViewItemModelBuilder onUnbind(OnModelUnboundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener);

    StoriesCarouselViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener);

    StoriesCarouselViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener);

    /* renamed from: spanSizeOverride */
    StoriesCarouselViewItemModelBuilder mo6926spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0);
}
