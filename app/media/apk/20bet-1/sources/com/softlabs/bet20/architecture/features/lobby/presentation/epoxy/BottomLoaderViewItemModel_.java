package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
/* loaded from: classes6.dex */
public class BottomLoaderViewItemModel_ extends EpoxyModel<BottomLoaderViewItem> implements GeneratedModel<BottomLoaderViewItem>, BottomLoaderViewItemModelBuilder {
    private OnModelBoundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public /* bridge */ /* synthetic */ BottomLoaderViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public /* bridge */ /* synthetic */ BottomLoaderViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public /* bridge */ /* synthetic */ BottomLoaderViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public /* bridge */ /* synthetic */ BottomLoaderViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public BottomLoaderViewItem buildView(ViewGroup parent) {
        BottomLoaderViewItem bottomLoaderViewItem = new BottomLoaderViewItem(parent.getContext());
        bottomLoaderViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return bottomLoaderViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final BottomLoaderViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final BottomLoaderViewItem object) {
        super.bind((BottomLoaderViewItemModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final BottomLoaderViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof BottomLoaderViewItemModel_)) {
            bind(object);
            return;
        }
        BottomLoaderViewItemModel_ bottomLoaderViewItemModel_ = (BottomLoaderViewItemModel_) previousModel;
        super.bind((BottomLoaderViewItemModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final BottomLoaderViewItem object, int position) {
        OnModelBoundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public BottomLoaderViewItemModel_ onBind(OnModelBoundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(BottomLoaderViewItem object) {
        super.unbind((BottomLoaderViewItemModel_) object);
        OnModelUnboundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public BottomLoaderViewItemModel_ onUnbind(OnModelUnboundListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final BottomLoaderViewItem object) {
        OnModelVisibilityStateChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public BottomLoaderViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final BottomLoaderViewItem object) {
        OnModelVisibilityChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    public BottomLoaderViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<BottomLoaderViewItemModel_, BottomLoaderViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: id */
    public BottomLoaderViewItemModel_ mo6869id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: id */
    public BottomLoaderViewItemModel_ mo6874id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: id */
    public BottomLoaderViewItemModel_ mo6870id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: id */
    public BottomLoaderViewItemModel_ mo6871id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: id */
    public BottomLoaderViewItemModel_ mo6873id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: id */
    public BottomLoaderViewItemModel_ mo6872id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BottomLoaderViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BottomLoaderViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public BottomLoaderViewItemModel_ mo6875spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BottomLoaderViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BottomLoaderViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BottomLoaderViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BottomLoaderViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof BottomLoaderViewItemModel_) && super.equals(o)) {
            BottomLoaderViewItemModel_ bottomLoaderViewItemModel_ = (BottomLoaderViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (bottomLoaderViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (bottomLoaderViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (bottomLoaderViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (bottomLoaderViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "BottomLoaderViewItemModel_{}" + super.toString();
    }
}
