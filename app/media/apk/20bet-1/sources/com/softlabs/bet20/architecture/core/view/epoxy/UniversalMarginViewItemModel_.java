package com.softlabs.bet20.architecture.core.view.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItem;
/* loaded from: classes5.dex */
public class UniversalMarginViewItemModel_ extends EpoxyModel<UniversalMarginViewItem> implements GeneratedModel<UniversalMarginViewItem>, UniversalMarginViewItemModelBuilder {
    private OnModelBoundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private UniversalMarginViewItem.ViewSize size_ViewSize = null;
    private Integer paddingWithDp_Integer = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public /* bridge */ /* synthetic */ UniversalMarginViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public /* bridge */ /* synthetic */ UniversalMarginViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public /* bridge */ /* synthetic */ UniversalMarginViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public /* bridge */ /* synthetic */ UniversalMarginViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public UniversalMarginViewItem buildView(ViewGroup parent) {
        UniversalMarginViewItem universalMarginViewItem = new UniversalMarginViewItem(parent.getContext());
        universalMarginViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return universalMarginViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final UniversalMarginViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final UniversalMarginViewItem object) {
        super.bind((UniversalMarginViewItemModel_) object);
        object.setSize(this.size_ViewSize);
        object.setPaddingWithDp(this.paddingWithDp_Integer);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final UniversalMarginViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof UniversalMarginViewItemModel_)) {
            bind(object);
            return;
        }
        UniversalMarginViewItemModel_ universalMarginViewItemModel_ = (UniversalMarginViewItemModel_) previousModel;
        super.bind((UniversalMarginViewItemModel_) object);
        UniversalMarginViewItem.ViewSize viewSize = this.size_ViewSize;
        if (viewSize == null ? universalMarginViewItemModel_.size_ViewSize != null : !viewSize.equals(universalMarginViewItemModel_.size_ViewSize)) {
            object.setSize(this.size_ViewSize);
        }
        Integer num = this.paddingWithDp_Integer;
        Integer num2 = universalMarginViewItemModel_.paddingWithDp_Integer;
        if (num != null) {
            if (num.equals(num2)) {
                return;
            }
        } else if (num2 == null) {
            return;
        }
        object.setPaddingWithDp(this.paddingWithDp_Integer);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final UniversalMarginViewItem object, int position) {
        OnModelBoundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public UniversalMarginViewItemModel_ onBind(OnModelBoundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(UniversalMarginViewItem object) {
        super.unbind((UniversalMarginViewItemModel_) object);
        OnModelUnboundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public UniversalMarginViewItemModel_ onUnbind(OnModelUnboundListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final UniversalMarginViewItem object) {
        OnModelVisibilityStateChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public UniversalMarginViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final UniversalMarginViewItem object) {
        OnModelVisibilityChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public UniversalMarginViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<UniversalMarginViewItemModel_, UniversalMarginViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public UniversalMarginViewItemModel_ size(UniversalMarginViewItem.ViewSize size) {
        onMutation();
        this.size_ViewSize = size;
        return this;
    }

    public UniversalMarginViewItem.ViewSize size() {
        return this.size_ViewSize;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    public UniversalMarginViewItemModel_ paddingWithDp(Integer paddingWithDp) {
        onMutation();
        this.paddingWithDp_Integer = paddingWithDp;
        return this;
    }

    public Integer paddingWithDp() {
        return this.paddingWithDp_Integer;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: id */
    public UniversalMarginViewItemModel_ mo6640id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: id */
    public UniversalMarginViewItemModel_ mo6645id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: id */
    public UniversalMarginViewItemModel_ mo6641id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: id */
    public UniversalMarginViewItemModel_ mo6642id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: id */
    public UniversalMarginViewItemModel_ mo6644id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: id */
    public UniversalMarginViewItemModel_ mo6643id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UniversalMarginViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public UniversalMarginViewItemModel_ mo6646spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UniversalMarginViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UniversalMarginViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UniversalMarginViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UniversalMarginViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.size_ViewSize = null;
        this.paddingWithDp_Integer = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof UniversalMarginViewItemModel_) && super.equals(o)) {
            UniversalMarginViewItemModel_ universalMarginViewItemModel_ = (UniversalMarginViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (universalMarginViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (universalMarginViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (universalMarginViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (universalMarginViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            UniversalMarginViewItem.ViewSize viewSize = this.size_ViewSize;
            if (viewSize == null ? universalMarginViewItemModel_.size_ViewSize == null : viewSize.equals(universalMarginViewItemModel_.size_ViewSize)) {
                Integer num = this.paddingWithDp_Integer;
                Integer num2 = universalMarginViewItemModel_.paddingWithDp_Integer;
                return num == null ? num2 == null : num.equals(num2);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        UniversalMarginViewItem.ViewSize viewSize = this.size_ViewSize;
        int hashCode2 = (hashCode + (viewSize != null ? viewSize.hashCode() : 0)) * 31;
        Integer num = this.paddingWithDp_Integer;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "UniversalMarginViewItemModel_{size_ViewSize=" + this.size_ViewSize + ", paddingWithDp_Integer=" + this.paddingWithDp_Integer + "}" + super.toString();
    }
}
