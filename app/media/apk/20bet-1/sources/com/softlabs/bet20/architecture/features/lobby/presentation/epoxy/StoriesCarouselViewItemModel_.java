package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.view.View;
import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.features.stories.domain.SmallStory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
/* loaded from: classes6.dex */
public class StoriesCarouselViewItemModel_ extends EpoxyModel<StoriesCarouselViewItem> implements GeneratedModel<StoriesCarouselViewItem>, StoriesCarouselViewItemModelBuilder {
    private OnModelBoundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private SmallStory.StaticData data_StaticData = null;
    private Function1<? super View, Unit> clickAction_Function1 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public /* bridge */ /* synthetic */ StoriesCarouselViewItemModelBuilder clickAction(Function1 clickAction) {
        return clickAction((Function1<? super View, Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public /* bridge */ /* synthetic */ StoriesCarouselViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public /* bridge */ /* synthetic */ StoriesCarouselViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public /* bridge */ /* synthetic */ StoriesCarouselViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public /* bridge */ /* synthetic */ StoriesCarouselViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public StoriesCarouselViewItem buildView(ViewGroup parent) {
        StoriesCarouselViewItem storiesCarouselViewItem = new StoriesCarouselViewItem(parent.getContext());
        storiesCarouselViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return storiesCarouselViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final StoriesCarouselViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final StoriesCarouselViewItem object) {
        super.bind((StoriesCarouselViewItemModel_) object);
        object.setClickAction(this.clickAction_Function1);
        object.setData(this.data_StaticData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final StoriesCarouselViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof StoriesCarouselViewItemModel_)) {
            bind(object);
            return;
        }
        StoriesCarouselViewItemModel_ storiesCarouselViewItemModel_ = (StoriesCarouselViewItemModel_) previousModel;
        super.bind((StoriesCarouselViewItemModel_) object);
        Function1<? super View, Unit> function1 = this.clickAction_Function1;
        if (function1 == null ? storiesCarouselViewItemModel_.clickAction_Function1 != null : !function1.equals(storiesCarouselViewItemModel_.clickAction_Function1)) {
            object.setClickAction(this.clickAction_Function1);
        }
        SmallStory.StaticData staticData = this.data_StaticData;
        SmallStory.StaticData staticData2 = storiesCarouselViewItemModel_.data_StaticData;
        if (staticData != null) {
            if (staticData.equals(staticData2)) {
                return;
            }
        } else if (staticData2 == null) {
            return;
        }
        object.setData(this.data_StaticData);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final StoriesCarouselViewItem object, int position) {
        OnModelBoundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public StoriesCarouselViewItemModel_ onBind(OnModelBoundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(StoriesCarouselViewItem object) {
        super.unbind((StoriesCarouselViewItemModel_) object);
        OnModelUnboundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public StoriesCarouselViewItemModel_ onUnbind(OnModelUnboundListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final StoriesCarouselViewItem object) {
        OnModelVisibilityStateChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public StoriesCarouselViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final StoriesCarouselViewItem object) {
        OnModelVisibilityChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public StoriesCarouselViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<StoriesCarouselViewItemModel_, StoriesCarouselViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public StoriesCarouselViewItemModel_ data(SmallStory.StaticData data) {
        onMutation();
        this.data_StaticData = data;
        return this;
    }

    public SmallStory.StaticData data() {
        return this.data_StaticData;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    public StoriesCarouselViewItemModel_ clickAction(Function1<? super View, Unit> clickAction) {
        onMutation();
        this.clickAction_Function1 = clickAction;
        return this;
    }

    public Function1<? super View, Unit> clickAction() {
        return this.clickAction_Function1;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: id */
    public StoriesCarouselViewItemModel_ mo6920id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: id */
    public StoriesCarouselViewItemModel_ mo6925id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: id */
    public StoriesCarouselViewItemModel_ mo6921id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: id */
    public StoriesCarouselViewItemModel_ mo6922id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: id */
    public StoriesCarouselViewItemModel_ mo6924id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: id */
    public StoriesCarouselViewItemModel_ mo6923id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StoriesCarouselViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.StoriesCarouselViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public StoriesCarouselViewItemModel_ mo6926spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StoriesCarouselViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StoriesCarouselViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StoriesCarouselViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StoriesCarouselViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.data_StaticData = null;
        this.clickAction_Function1 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof StoriesCarouselViewItemModel_) && super.equals(o)) {
            StoriesCarouselViewItemModel_ storiesCarouselViewItemModel_ = (StoriesCarouselViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (storiesCarouselViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (storiesCarouselViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (storiesCarouselViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (storiesCarouselViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            SmallStory.StaticData staticData = this.data_StaticData;
            if (staticData == null ? storiesCarouselViewItemModel_.data_StaticData == null : staticData.equals(storiesCarouselViewItemModel_.data_StaticData)) {
                Function1<? super View, Unit> function1 = this.clickAction_Function1;
                Function1<? super View, Unit> function12 = storiesCarouselViewItemModel_.clickAction_Function1;
                return function1 == null ? function12 == null : function1.equals(function12);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        SmallStory.StaticData staticData = this.data_StaticData;
        int hashCode2 = (hashCode + (staticData != null ? staticData.hashCode() : 0)) * 31;
        Function1<? super View, Unit> function1 = this.clickAction_Function1;
        return hashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "StoriesCarouselViewItemModel_{data_StaticData=" + this.data_StaticData + "}" + super.toString();
    }
}
