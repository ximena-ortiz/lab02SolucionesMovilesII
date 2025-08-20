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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes6.dex */
public class SearchViewItemModel_ extends EpoxyModel<SearchViewItem> implements GeneratedModel<SearchViewItem>, SearchViewItemModelBuilder {
    private Function0<Unit> clickAction_Function0 = null;
    private OnModelBoundListener<SearchViewItemModel_, SearchViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<SearchViewItemModel_, SearchViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<SearchViewItemModel_, SearchViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<SearchViewItemModel_, SearchViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public /* bridge */ /* synthetic */ SearchViewItemModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public /* bridge */ /* synthetic */ SearchViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<SearchViewItemModel_, SearchViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public /* bridge */ /* synthetic */ SearchViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<SearchViewItemModel_, SearchViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public /* bridge */ /* synthetic */ SearchViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<SearchViewItemModel_, SearchViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public /* bridge */ /* synthetic */ SearchViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<SearchViewItemModel_, SearchViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public SearchViewItem buildView(ViewGroup parent) {
        SearchViewItem searchViewItem = new SearchViewItem(parent.getContext());
        searchViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return searchViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final SearchViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SearchViewItem object) {
        super.bind((SearchViewItemModel_) object);
        object.setClickAction(this.clickAction_Function0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SearchViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof SearchViewItemModel_)) {
            bind(object);
            return;
        }
        super.bind((SearchViewItemModel_) object);
        Function0<Unit> function0 = this.clickAction_Function0;
        Function0<Unit> function02 = ((SearchViewItemModel_) previousModel).clickAction_Function0;
        if (function0 != null) {
            if (function0.equals(function02)) {
                return;
            }
        } else if (function02 == null) {
            return;
        }
        object.setClickAction(this.clickAction_Function0);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final SearchViewItem object, int position) {
        OnModelBoundListener<SearchViewItemModel_, SearchViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public SearchViewItemModel_ onBind(OnModelBoundListener<SearchViewItemModel_, SearchViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(SearchViewItem object) {
        super.unbind((SearchViewItemModel_) object);
        OnModelUnboundListener<SearchViewItemModel_, SearchViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public SearchViewItemModel_ onUnbind(OnModelUnboundListener<SearchViewItemModel_, SearchViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final SearchViewItem object) {
        OnModelVisibilityStateChangedListener<SearchViewItemModel_, SearchViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public SearchViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SearchViewItemModel_, SearchViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final SearchViewItem object) {
        OnModelVisibilityChangedListener<SearchViewItemModel_, SearchViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public SearchViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<SearchViewItemModel_, SearchViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    public SearchViewItemModel_ clickAction(Function0<Unit> clickAction) {
        onMutation();
        this.clickAction_Function0 = clickAction;
        return this;
    }

    public Function0<Unit> clickAction() {
        return this.clickAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: id */
    public SearchViewItemModel_ mo6899id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: id */
    public SearchViewItemModel_ mo6904id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: id */
    public SearchViewItemModel_ mo6900id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: id */
    public SearchViewItemModel_ mo6901id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: id */
    public SearchViewItemModel_ mo6903id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: id */
    public SearchViewItemModel_ mo6902id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SearchViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SearchViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public SearchViewItemModel_ mo6905spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SearchViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SearchViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SearchViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SearchViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.clickAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof SearchViewItemModel_) && super.equals(o)) {
            SearchViewItemModel_ searchViewItemModel_ = (SearchViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (searchViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (searchViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (searchViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (searchViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            Function0<Unit> function0 = this.clickAction_Function0;
            Function0<Unit> function02 = searchViewItemModel_.clickAction_Function0;
            return function0 == null ? function02 == null : function0.equals(function02);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        return hashCode + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "SearchViewItemModel_{}" + super.toString();
    }
}
