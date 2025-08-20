package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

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
public class LoaderDocumentItemModel_ extends EpoxyModel<LoaderDocumentItem> implements GeneratedModel<LoaderDocumentItem>, LoaderDocumentItemModelBuilder {
    private OnModelBoundListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderDocumentItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoaderDocumentItemModel_, LoaderDocumentItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderDocumentItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoaderDocumentItemModel_, LoaderDocumentItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderDocumentItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderDocumentItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoaderDocumentItem buildView(ViewGroup parent) {
        LoaderDocumentItem loaderDocumentItem = new LoaderDocumentItem(parent.getContext());
        loaderDocumentItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return loaderDocumentItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoaderDocumentItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderDocumentItem object) {
        super.bind((LoaderDocumentItemModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderDocumentItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoaderDocumentItemModel_)) {
            bind(object);
            return;
        }
        LoaderDocumentItemModel_ loaderDocumentItemModel_ = (LoaderDocumentItemModel_) previousModel;
        super.bind((LoaderDocumentItemModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoaderDocumentItem object, int position) {
        OnModelBoundListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public LoaderDocumentItemModel_ onBind(OnModelBoundListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoaderDocumentItem object) {
        super.unbind((LoaderDocumentItemModel_) object);
        OnModelUnboundListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public LoaderDocumentItemModel_ onUnbind(OnModelUnboundListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoaderDocumentItem object) {
        OnModelVisibilityStateChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public LoaderDocumentItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoaderDocumentItem object) {
        OnModelVisibilityChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    public LoaderDocumentItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoaderDocumentItemModel_, LoaderDocumentItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: id */
    public LoaderDocumentItemModel_ mo6657id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: id */
    public LoaderDocumentItemModel_ mo6662id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: id */
    public LoaderDocumentItemModel_ mo6658id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: id */
    public LoaderDocumentItemModel_ mo6659id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: id */
    public LoaderDocumentItemModel_ mo6661id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: id */
    public LoaderDocumentItemModel_ mo6660id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderDocumentItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.LoaderDocumentItemModelBuilder
    /* renamed from: spanSizeOverride */
    public LoaderDocumentItemModel_ mo6663spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderDocumentItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderDocumentItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderDocumentItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderDocumentItem> reset() {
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
        if ((o instanceof LoaderDocumentItemModel_) && super.equals(o)) {
            LoaderDocumentItemModel_ loaderDocumentItemModel_ = (LoaderDocumentItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loaderDocumentItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loaderDocumentItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loaderDocumentItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loaderDocumentItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoaderDocumentItemModel_{}" + super.toString();
    }
}
