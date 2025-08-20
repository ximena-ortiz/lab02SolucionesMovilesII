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
public class LoaderForecastHistoryItemViewModel_ extends EpoxyModel<LoaderForecastHistoryItemView> implements GeneratedModel<LoaderForecastHistoryItemView>, LoaderForecastHistoryItemViewModelBuilder {
    private OnModelBoundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastHistoryItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastHistoryItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastHistoryItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ LoaderForecastHistoryItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoaderForecastHistoryItemView buildView(ViewGroup parent) {
        LoaderForecastHistoryItemView loaderForecastHistoryItemView = new LoaderForecastHistoryItemView(parent.getContext());
        loaderForecastHistoryItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return loaderForecastHistoryItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoaderForecastHistoryItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderForecastHistoryItemView object) {
        super.bind((LoaderForecastHistoryItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderForecastHistoryItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoaderForecastHistoryItemViewModel_)) {
            bind(object);
            return;
        }
        LoaderForecastHistoryItemViewModel_ loaderForecastHistoryItemViewModel_ = (LoaderForecastHistoryItemViewModel_) previousModel;
        super.bind((LoaderForecastHistoryItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoaderForecastHistoryItemView object, int position) {
        OnModelBoundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public LoaderForecastHistoryItemViewModel_ onBind(OnModelBoundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoaderForecastHistoryItemView object) {
        super.unbind((LoaderForecastHistoryItemViewModel_) object);
        OnModelUnboundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public LoaderForecastHistoryItemViewModel_ onUnbind(OnModelUnboundListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoaderForecastHistoryItemView object) {
        OnModelVisibilityStateChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public LoaderForecastHistoryItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoaderForecastHistoryItemView object) {
        OnModelVisibilityChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    public LoaderForecastHistoryItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoaderForecastHistoryItemViewModel_, LoaderForecastHistoryItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastHistoryItemViewModel_ mo6804id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastHistoryItemViewModel_ mo6809id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastHistoryItemViewModel_ mo6805id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastHistoryItemViewModel_ mo6806id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastHistoryItemViewModel_ mo6808id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public LoaderForecastHistoryItemViewModel_ mo6807id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastHistoryItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.LoaderForecastHistoryItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public LoaderForecastHistoryItemViewModel_ mo6810spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastHistoryItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastHistoryItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastHistoryItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderForecastHistoryItemView> reset() {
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
        if ((o instanceof LoaderForecastHistoryItemViewModel_) && super.equals(o)) {
            LoaderForecastHistoryItemViewModel_ loaderForecastHistoryItemViewModel_ = (LoaderForecastHistoryItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loaderForecastHistoryItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loaderForecastHistoryItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loaderForecastHistoryItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loaderForecastHistoryItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoaderForecastHistoryItemViewModel_{}" + super.toString();
    }
}
