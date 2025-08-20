package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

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
public class LoaderPromotionItemModel_ extends EpoxyModel<LoaderPromotionItem> implements GeneratedModel<LoaderPromotionItem>, LoaderPromotionItemModelBuilder {
    private OnModelBoundListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderPromotionItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoaderPromotionItemModel_, LoaderPromotionItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderPromotionItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoaderPromotionItemModel_, LoaderPromotionItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderPromotionItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public /* bridge */ /* synthetic */ LoaderPromotionItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoaderPromotionItem buildView(ViewGroup parent) {
        LoaderPromotionItem loaderPromotionItem = new LoaderPromotionItem(parent.getContext());
        loaderPromotionItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return loaderPromotionItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoaderPromotionItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderPromotionItem object) {
        super.bind((LoaderPromotionItemModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderPromotionItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoaderPromotionItemModel_)) {
            bind(object);
            return;
        }
        LoaderPromotionItemModel_ loaderPromotionItemModel_ = (LoaderPromotionItemModel_) previousModel;
        super.bind((LoaderPromotionItemModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoaderPromotionItem object, int position) {
        OnModelBoundListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public LoaderPromotionItemModel_ onBind(OnModelBoundListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoaderPromotionItem object) {
        super.unbind((LoaderPromotionItemModel_) object);
        OnModelUnboundListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public LoaderPromotionItemModel_ onUnbind(OnModelUnboundListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoaderPromotionItem object) {
        OnModelVisibilityStateChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public LoaderPromotionItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoaderPromotionItem object) {
        OnModelVisibilityChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    public LoaderPromotionItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoaderPromotionItemModel_, LoaderPromotionItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: id */
    public LoaderPromotionItemModel_ mo7029id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: id */
    public LoaderPromotionItemModel_ mo7034id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: id */
    public LoaderPromotionItemModel_ mo7030id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: id */
    public LoaderPromotionItemModel_ mo7031id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: id */
    public LoaderPromotionItemModel_ mo7033id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: id */
    public LoaderPromotionItemModel_ mo7032id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderPromotionItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.LoaderPromotionItemModelBuilder
    /* renamed from: spanSizeOverride */
    public LoaderPromotionItemModel_ mo7035spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderPromotionItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderPromotionItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderPromotionItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderPromotionItem> reset() {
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
        if ((o instanceof LoaderPromotionItemModel_) && super.equals(o)) {
            LoaderPromotionItemModel_ loaderPromotionItemModel_ = (LoaderPromotionItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loaderPromotionItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loaderPromotionItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loaderPromotionItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loaderPromotionItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoaderPromotionItemModel_{}" + super.toString();
    }
}
