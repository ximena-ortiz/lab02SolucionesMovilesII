package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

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
public class LoadingPreMatchModelModel_ extends EpoxyModel<LoadingPreMatchModel> implements GeneratedModel<LoadingPreMatchModel>, LoadingPreMatchModelModelBuilder {
    private OnModelBoundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean shouldSaveViewState() {
        return true;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingPreMatchModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingPreMatchModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingPreMatchModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingPreMatchModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoadingPreMatchModel buildView(ViewGroup parent) {
        LoadingPreMatchModel loadingPreMatchModel = new LoadingPreMatchModel(parent.getContext());
        loadingPreMatchModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return loadingPreMatchModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoadingPreMatchModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoadingPreMatchModel object) {
        super.bind((LoadingPreMatchModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoadingPreMatchModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoadingPreMatchModelModel_)) {
            bind(object);
            return;
        }
        LoadingPreMatchModelModel_ loadingPreMatchModelModel_ = (LoadingPreMatchModelModel_) previousModel;
        super.bind((LoadingPreMatchModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoadingPreMatchModel object, int position) {
        OnModelBoundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public LoadingPreMatchModelModel_ onBind(OnModelBoundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoadingPreMatchModel object) {
        super.unbind((LoadingPreMatchModelModel_) object);
        OnModelUnboundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public LoadingPreMatchModelModel_ onUnbind(OnModelUnboundListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoadingPreMatchModel object) {
        OnModelVisibilityStateChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public LoadingPreMatchModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoadingPreMatchModel object) {
        OnModelVisibilityChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    public LoadingPreMatchModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoadingPreMatchModelModel_, LoadingPreMatchModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: id */
    public LoadingPreMatchModelModel_ mo6964id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: id */
    public LoadingPreMatchModelModel_ mo6969id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: id */
    public LoadingPreMatchModelModel_ mo6965id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: id */
    public LoadingPreMatchModelModel_ mo6966id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: id */
    public LoadingPreMatchModelModel_ mo6968id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: id */
    public LoadingPreMatchModelModel_ mo6967id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingPreMatchModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.LoadingPreMatchModelModelBuilder
    /* renamed from: spanSizeOverride */
    public LoadingPreMatchModelModel_ mo6970spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingPreMatchModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingPreMatchModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingPreMatchModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingPreMatchModel> reset() {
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
        if ((o instanceof LoadingPreMatchModelModel_) && super.equals(o)) {
            LoadingPreMatchModelModel_ loadingPreMatchModelModel_ = (LoadingPreMatchModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loadingPreMatchModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loadingPreMatchModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loadingPreMatchModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loadingPreMatchModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoadingPreMatchModelModel_{}" + super.toString();
    }
}
