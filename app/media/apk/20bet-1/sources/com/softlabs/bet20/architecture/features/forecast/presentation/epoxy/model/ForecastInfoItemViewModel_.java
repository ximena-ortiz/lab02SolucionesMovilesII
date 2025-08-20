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
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import java.util.BitSet;
/* loaded from: classes5.dex */
public class ForecastInfoItemViewModel_ extends EpoxyModel<ForecastInfoItemView> implements GeneratedModel<ForecastInfoItemView>, ForecastInfoItemViewModelBuilder {
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(1);
    private ForecastPresentationModel forecastInfo_ForecastPresentationModel;
    private OnModelBoundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastInfoItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<ForecastInfoItemViewModel_, ForecastInfoItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastInfoItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<ForecastInfoItemViewModel_, ForecastInfoItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastInfoItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastInfoItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for forecastInfo");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public ForecastInfoItemView buildView(ViewGroup parent) {
        ForecastInfoItemView forecastInfoItemView = new ForecastInfoItemView(parent.getContext());
        forecastInfoItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return forecastInfoItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final ForecastInfoItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ForecastInfoItemView object) {
        super.bind((ForecastInfoItemViewModel_) object);
        object.forecastInfo(this.forecastInfo_ForecastPresentationModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ForecastInfoItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof ForecastInfoItemViewModel_)) {
            bind(object);
            return;
        }
        ForecastInfoItemViewModel_ forecastInfoItemViewModel_ = (ForecastInfoItemViewModel_) previousModel;
        super.bind((ForecastInfoItemViewModel_) object);
        ForecastPresentationModel forecastPresentationModel = this.forecastInfo_ForecastPresentationModel;
        if ((forecastPresentationModel == null) != (forecastInfoItemViewModel_.forecastInfo_ForecastPresentationModel == null)) {
            object.forecastInfo(forecastPresentationModel);
        }
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final ForecastInfoItemView object, int position) {
        OnModelBoundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public ForecastInfoItemViewModel_ onBind(OnModelBoundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(ForecastInfoItemView object) {
        super.unbind((ForecastInfoItemViewModel_) object);
        OnModelUnboundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public ForecastInfoItemViewModel_ onUnbind(OnModelUnboundListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final ForecastInfoItemView object) {
        OnModelVisibilityStateChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public ForecastInfoItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final ForecastInfoItemView object) {
        OnModelVisibilityChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public ForecastInfoItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<ForecastInfoItemViewModel_, ForecastInfoItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    public ForecastInfoItemViewModel_ forecastInfo(ForecastPresentationModel forecastInfo) {
        if (forecastInfo == null) {
            throw new IllegalArgumentException("forecastInfo cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.forecastInfo_ForecastPresentationModel = forecastInfo;
        return this;
    }

    public ForecastPresentationModel forecastInfo() {
        return this.forecastInfo_ForecastPresentationModel;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: id */
    public ForecastInfoItemViewModel_ mo6790id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: id */
    public ForecastInfoItemViewModel_ mo6795id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: id */
    public ForecastInfoItemViewModel_ mo6791id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: id */
    public ForecastInfoItemViewModel_ mo6792id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: id */
    public ForecastInfoItemViewModel_ mo6794id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: id */
    public ForecastInfoItemViewModel_ mo6793id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastInfoItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastInfoItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public ForecastInfoItemViewModel_ mo6796spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastInfoItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastInfoItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastInfoItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastInfoItemView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.forecastInfo_ForecastPresentationModel = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof ForecastInfoItemViewModel_) && super.equals(o)) {
            ForecastInfoItemViewModel_ forecastInfoItemViewModel_ = (ForecastInfoItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (forecastInfoItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (forecastInfoItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (forecastInfoItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (forecastInfoItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.forecastInfo_ForecastPresentationModel == null) == (forecastInfoItemViewModel_.forecastInfo_ForecastPresentationModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.forecastInfo_ForecastPresentationModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "ForecastInfoItemViewModel_{forecastInfo_ForecastPresentationModel=" + this.forecastInfo_ForecastPresentationModel + "}" + super.toString();
    }
}
