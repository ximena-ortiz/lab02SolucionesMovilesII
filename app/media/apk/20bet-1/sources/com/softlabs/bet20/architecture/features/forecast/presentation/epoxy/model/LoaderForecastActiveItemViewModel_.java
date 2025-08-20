package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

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
public class LoaderForecastActiveItemViewModel_ extends EpoxyModel<LoaderForecastActiveItemView> implements GeneratedModel<LoaderForecastActiveItemView>, LoaderForecastActiveItemViewModelBuilder {
    private OnModelBoundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastActiveItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastActiveItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastActiveItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastActiveItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoaderForecastActiveItemView buildView(ViewGroup parent) {
        LoaderForecastActiveItemView loaderForecastActiveItemView = new LoaderForecastActiveItemView(parent.getContext());
        loaderForecastActiveItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return loaderForecastActiveItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoaderForecastActiveItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderForecastActiveItemView object) {
        super.bind((LoaderForecastActiveItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderForecastActiveItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoaderForecastActiveItemViewModel_)) {
            bind(object);
            return;
        }
        LoaderForecastActiveItemViewModel_ loaderForecastActiveItemViewModel_ = (LoaderForecastActiveItemViewModel_) previousModel;
        super.bind((LoaderForecastActiveItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoaderForecastActiveItemView object, int position) {
        OnModelBoundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public LoaderForecastActiveItemViewModel_ onBind(OnModelBoundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoaderForecastActiveItemView object) {
        super.unbind((LoaderForecastActiveItemViewModel_) object);
        OnModelUnboundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public LoaderForecastActiveItemViewModel_ onUnbind(OnModelUnboundListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoaderForecastActiveItemView object) {
        OnModelVisibilityStateChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public LoaderForecastActiveItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoaderForecastActiveItemView object) {
        OnModelVisibilityChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    public LoaderForecastActiveItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoaderForecastActiveItemViewModel_, LoaderForecastActiveItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastActiveItemViewModel_ mo6797id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastActiveItemViewModel_ mo6802id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastActiveItemViewModel_ mo6798id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastActiveItemViewModel_ mo6799id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastActiveItemViewModel_ mo6801id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastActiveItemViewModel_ mo6800id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastActiveItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastActiveItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public LoaderForecastActiveItemViewModel_ mo6803spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastActiveItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastActiveItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastActiveItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastActiveItemView> reset() {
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
        if ((o instanceof LoaderForecastActiveItemViewModel_) && super.equals(o)) {
            LoaderForecastActiveItemViewModel_ loaderForecastActiveItemViewModel_ = (LoaderForecastActiveItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loaderForecastActiveItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loaderForecastActiveItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loaderForecastActiveItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loaderForecastActiveItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoaderForecastActiveItemViewModel_{}" + super.toString();
    }
}
