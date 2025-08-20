package com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy;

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
public class LoadingTransactionHistoryModelModel_ extends EpoxyModel<LoadingTransactionHistoryModel> implements GeneratedModel<LoadingTransactionHistoryModel>, LoadingTransactionHistoryModelModelBuilder {
    private OnModelBoundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingTransactionHistoryModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingTransactionHistoryModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingTransactionHistoryModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public /* bridge */ /* synthetic */ LoadingTransactionHistoryModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoadingTransactionHistoryModel buildView(ViewGroup parent) {
        LoadingTransactionHistoryModel loadingTransactionHistoryModel = new LoadingTransactionHistoryModel(parent.getContext());
        loadingTransactionHistoryModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return loadingTransactionHistoryModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoadingTransactionHistoryModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoadingTransactionHistoryModel object) {
        super.bind((LoadingTransactionHistoryModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoadingTransactionHistoryModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoadingTransactionHistoryModelModel_)) {
            bind(object);
            return;
        }
        LoadingTransactionHistoryModelModel_ loadingTransactionHistoryModelModel_ = (LoadingTransactionHistoryModelModel_) previousModel;
        super.bind((LoadingTransactionHistoryModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoadingTransactionHistoryModel object, int position) {
        OnModelBoundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public LoadingTransactionHistoryModelModel_ onBind(OnModelBoundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoadingTransactionHistoryModel object) {
        super.unbind((LoadingTransactionHistoryModelModel_) object);
        OnModelUnboundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public LoadingTransactionHistoryModelModel_ onUnbind(OnModelUnboundListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoadingTransactionHistoryModel object) {
        OnModelVisibilityStateChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public LoadingTransactionHistoryModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoadingTransactionHistoryModel object) {
        OnModelVisibilityChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    public LoadingTransactionHistoryModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoadingTransactionHistoryModelModel_, LoadingTransactionHistoryModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: id */
    public LoadingTransactionHistoryModelModel_ mo7093id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: id */
    public LoadingTransactionHistoryModelModel_ mo7098id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: id */
    public LoadingTransactionHistoryModelModel_ mo7094id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: id */
    public LoadingTransactionHistoryModelModel_ mo7095id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: id */
    public LoadingTransactionHistoryModelModel_ mo7097id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: id */
    public LoadingTransactionHistoryModelModel_ mo7096id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingTransactionHistoryModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.transactionHistory.presentation.epoxy.LoadingTransactionHistoryModelModelBuilder
    /* renamed from: spanSizeOverride */
    public LoadingTransactionHistoryModelModel_ mo7099spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingTransactionHistoryModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingTransactionHistoryModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingTransactionHistoryModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoadingTransactionHistoryModel> reset() {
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
        if ((o instanceof LoadingTransactionHistoryModelModel_) && super.equals(o)) {
            LoadingTransactionHistoryModelModel_ loadingTransactionHistoryModelModel_ = (LoadingTransactionHistoryModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loadingTransactionHistoryModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loadingTransactionHistoryModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loadingTransactionHistoryModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loadingTransactionHistoryModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoadingTransactionHistoryModelModel_{}" + super.toString();
    }
}
