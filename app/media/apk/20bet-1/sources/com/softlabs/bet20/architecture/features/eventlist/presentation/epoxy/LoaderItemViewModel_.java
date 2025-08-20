package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
/* loaded from: classes5.dex */
public class LoaderItemViewModel_ extends EpoxyModel<LoaderItemView> implements GeneratedModel<LoaderItemView>, LoaderItemViewModelBuilder {
    private OnModelBoundListener<LoaderItemViewModel_, LoaderItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoaderItemViewModel_, LoaderItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoaderItemViewModel_, LoaderItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoaderItemViewModel_, LoaderItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoaderItemViewModel_, LoaderItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoaderItemViewModel_, LoaderItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoaderItemViewModel_, LoaderItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoaderItemViewModel_, LoaderItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoaderItemView buildView(ViewGroup parent) {
        LoaderItemView loaderItemView = new LoaderItemView(parent.getContext());
        loaderItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return loaderItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoaderItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderItemView object) {
        super.bind((LoaderItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoaderItemViewModel_)) {
            bind(object);
            return;
        }
        LoaderItemViewModel_ loaderItemViewModel_ = (LoaderItemViewModel_) previousModel;
        super.bind((LoaderItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoaderItemView object, int position) {
        OnModelBoundListener<LoaderItemViewModel_, LoaderItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public LoaderItemViewModel_ onBind(OnModelBoundListener<LoaderItemViewModel_, LoaderItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoaderItemView object) {
        super.unbind((LoaderItemViewModel_) object);
        OnModelUnboundListener<LoaderItemViewModel_, LoaderItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public LoaderItemViewModel_ onUnbind(OnModelUnboundListener<LoaderItemViewModel_, LoaderItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoaderItemView object) {
        OnModelVisibilityStateChangedListener<LoaderItemViewModel_, LoaderItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public LoaderItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderItemViewModel_, LoaderItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoaderItemView object) {
        OnModelVisibilityChangedListener<LoaderItemViewModel_, LoaderItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    public LoaderItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoaderItemViewModel_, LoaderItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: id */
    public LoaderItemViewModel_ mo6755id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: id */
    public LoaderItemViewModel_ mo6760id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: id */
    public LoaderItemViewModel_ mo6756id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: id */
    public LoaderItemViewModel_ mo6757id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: id */
    public LoaderItemViewModel_ mo6759id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: id */
    public LoaderItemViewModel_ mo6758id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LoaderItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public LoaderItemViewModel_ mo6761spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderItemView> reset() {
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
        if ((o instanceof LoaderItemViewModel_) && super.equals(o)) {
            LoaderItemViewModel_ loaderItemViewModel_ = (LoaderItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loaderItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loaderItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loaderItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loaderItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoaderItemViewModel_{}" + super.toString();
    }
}
