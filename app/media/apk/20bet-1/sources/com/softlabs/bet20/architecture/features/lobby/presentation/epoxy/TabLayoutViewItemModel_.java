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
import kotlin.jvm.functions.Function1;
/* loaded from: classes6.dex */
public class TabLayoutViewItemModel_ extends EpoxyModel<TabLayoutViewItem> implements GeneratedModel<TabLayoutViewItem>, TabLayoutViewItemModelBuilder {
    private OnModelBoundListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private int selectedTab_Int = 0;
    private Function1<? super Integer, Unit> clickAction_Function1 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public /* bridge */ /* synthetic */ TabLayoutViewItemModelBuilder clickAction(Function1 clickAction) {
        return clickAction((Function1<? super Integer, Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public /* bridge */ /* synthetic */ TabLayoutViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<TabLayoutViewItemModel_, TabLayoutViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public /* bridge */ /* synthetic */ TabLayoutViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<TabLayoutViewItemModel_, TabLayoutViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public /* bridge */ /* synthetic */ TabLayoutViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public /* bridge */ /* synthetic */ TabLayoutViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public TabLayoutViewItem buildView(ViewGroup parent) {
        TabLayoutViewItem tabLayoutViewItem = new TabLayoutViewItem(parent.getContext());
        tabLayoutViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return tabLayoutViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final TabLayoutViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final TabLayoutViewItem object) {
        super.bind((TabLayoutViewItemModel_) object);
        object.setClickAction(this.clickAction_Function1);
        object.setSelectedTab(this.selectedTab_Int);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final TabLayoutViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof TabLayoutViewItemModel_)) {
            bind(object);
            return;
        }
        TabLayoutViewItemModel_ tabLayoutViewItemModel_ = (TabLayoutViewItemModel_) previousModel;
        super.bind((TabLayoutViewItemModel_) object);
        Function1<? super Integer, Unit> function1 = this.clickAction_Function1;
        if (function1 == null ? tabLayoutViewItemModel_.clickAction_Function1 != null : !function1.equals(tabLayoutViewItemModel_.clickAction_Function1)) {
            object.setClickAction(this.clickAction_Function1);
        }
        int i = this.selectedTab_Int;
        if (i != tabLayoutViewItemModel_.selectedTab_Int) {
            object.setSelectedTab(i);
        }
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final TabLayoutViewItem object, int position) {
        OnModelBoundListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public TabLayoutViewItemModel_ onBind(OnModelBoundListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(TabLayoutViewItem object) {
        super.unbind((TabLayoutViewItemModel_) object);
        OnModelUnboundListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public TabLayoutViewItemModel_ onUnbind(OnModelUnboundListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final TabLayoutViewItem object) {
        OnModelVisibilityStateChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public TabLayoutViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final TabLayoutViewItem object) {
        OnModelVisibilityChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public TabLayoutViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<TabLayoutViewItemModel_, TabLayoutViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public TabLayoutViewItemModel_ selectedTab(int selectedTab) {
        onMutation();
        this.selectedTab_Int = selectedTab;
        return this;
    }

    public int selectedTab() {
        return this.selectedTab_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    public TabLayoutViewItemModel_ clickAction(Function1<? super Integer, Unit> clickAction) {
        onMutation();
        this.clickAction_Function1 = clickAction;
        return this;
    }

    public Function1<? super Integer, Unit> clickAction() {
        return this.clickAction_Function1;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: id */
    public TabLayoutViewItemModel_ mo6927id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: id */
    public TabLayoutViewItemModel_ mo6932id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: id */
    public TabLayoutViewItemModel_ mo6928id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: id */
    public TabLayoutViewItemModel_ mo6929id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: id */
    public TabLayoutViewItemModel_ mo6931id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: id */
    public TabLayoutViewItemModel_ mo6930id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TabLayoutViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public TabLayoutViewItemModel_ mo6933spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TabLayoutViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TabLayoutViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TabLayoutViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TabLayoutViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.selectedTab_Int = 0;
        this.clickAction_Function1 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof TabLayoutViewItemModel_) && super.equals(o)) {
            TabLayoutViewItemModel_ tabLayoutViewItemModel_ = (TabLayoutViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (tabLayoutViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (tabLayoutViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (tabLayoutViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (tabLayoutViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null) && this.selectedTab_Int == tabLayoutViewItemModel_.selectedTab_Int) {
                Function1<? super Integer, Unit> function1 = this.clickAction_Function1;
                Function1<? super Integer, Unit> function12 = tabLayoutViewItemModel_.clickAction_Function1;
                return function1 == null ? function12 == null : function1.equals(function12);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31) + this.selectedTab_Int) * 31;
        Function1<? super Integer, Unit> function1 = this.clickAction_Function1;
        return hashCode + (function1 != null ? function1.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "TabLayoutViewItemModel_{selectedTab_Int=" + this.selectedTab_Int + "}" + super.toString();
    }
}
