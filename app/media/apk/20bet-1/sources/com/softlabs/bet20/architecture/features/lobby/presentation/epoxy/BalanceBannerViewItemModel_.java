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
public class BalanceBannerViewItemModel_ extends EpoxyModel<BalanceBannerViewItem> implements GeneratedModel<BalanceBannerViewItem>, BalanceBannerViewItemModelBuilder {
    private OnModelBoundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private String data_String = null;
    private Function0<Unit> clickRootAction_Function0 = null;
    private Function0<Unit> clickDepositAction_Function0 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public /* bridge */ /* synthetic */ BalanceBannerViewItemModelBuilder clickDepositAction(Function0 clickDepositAction) {
        return clickDepositAction((Function0<Unit>) clickDepositAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public /* bridge */ /* synthetic */ BalanceBannerViewItemModelBuilder clickRootAction(Function0 clickRootAction) {
        return clickRootAction((Function0<Unit>) clickRootAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public /* bridge */ /* synthetic */ BalanceBannerViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public /* bridge */ /* synthetic */ BalanceBannerViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public /* bridge */ /* synthetic */ BalanceBannerViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public /* bridge */ /* synthetic */ BalanceBannerViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public BalanceBannerViewItem buildView(ViewGroup parent) {
        BalanceBannerViewItem balanceBannerViewItem = new BalanceBannerViewItem(parent.getContext());
        balanceBannerViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return balanceBannerViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final BalanceBannerViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final BalanceBannerViewItem object) {
        super.bind((BalanceBannerViewItemModel_) object);
        object.setData(this.data_String);
        object.setClickDepositAction(this.clickDepositAction_Function0);
        object.setClickRootAction(this.clickRootAction_Function0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final BalanceBannerViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof BalanceBannerViewItemModel_)) {
            bind(object);
            return;
        }
        BalanceBannerViewItemModel_ balanceBannerViewItemModel_ = (BalanceBannerViewItemModel_) previousModel;
        super.bind((BalanceBannerViewItemModel_) object);
        String str = this.data_String;
        if (str == null ? balanceBannerViewItemModel_.data_String != null : !str.equals(balanceBannerViewItemModel_.data_String)) {
            object.setData(this.data_String);
        }
        Function0<Unit> function0 = this.clickDepositAction_Function0;
        if (function0 == null ? balanceBannerViewItemModel_.clickDepositAction_Function0 != null : !function0.equals(balanceBannerViewItemModel_.clickDepositAction_Function0)) {
            object.setClickDepositAction(this.clickDepositAction_Function0);
        }
        Function0<Unit> function02 = this.clickRootAction_Function0;
        Function0<Unit> function03 = balanceBannerViewItemModel_.clickRootAction_Function0;
        if (function02 != null) {
            if (function02.equals(function03)) {
                return;
            }
        } else if (function03 == null) {
            return;
        }
        object.setClickRootAction(this.clickRootAction_Function0);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final BalanceBannerViewItem object, int position) {
        OnModelBoundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ onBind(OnModelBoundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(BalanceBannerViewItem object) {
        super.unbind((BalanceBannerViewItemModel_) object);
        OnModelUnboundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickRootAction(null);
        object.setClickDepositAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ onUnbind(OnModelUnboundListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final BalanceBannerViewItem object) {
        OnModelVisibilityStateChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final BalanceBannerViewItem object) {
        OnModelVisibilityChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<BalanceBannerViewItemModel_, BalanceBannerViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ data(String data) {
        onMutation();
        this.data_String = data;
        return this;
    }

    public String data() {
        return this.data_String;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ clickRootAction(Function0<Unit> clickRootAction) {
        onMutation();
        this.clickRootAction_Function0 = clickRootAction;
        return this;
    }

    public Function0<Unit> clickRootAction() {
        return this.clickRootAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    public BalanceBannerViewItemModel_ clickDepositAction(Function0<Unit> clickDepositAction) {
        onMutation();
        this.clickDepositAction_Function0 = clickDepositAction;
        return this;
    }

    public Function0<Unit> clickDepositAction() {
        return this.clickDepositAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: id */
    public BalanceBannerViewItemModel_ mo6862id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: id */
    public BalanceBannerViewItemModel_ mo6867id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: id */
    public BalanceBannerViewItemModel_ mo6863id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: id */
    public BalanceBannerViewItemModel_ mo6864id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: id */
    public BalanceBannerViewItemModel_ mo6866id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: id */
    public BalanceBannerViewItemModel_ mo6865id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BalanceBannerViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public BalanceBannerViewItemModel_ mo6868spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BalanceBannerViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BalanceBannerViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BalanceBannerViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<BalanceBannerViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.data_String = null;
        this.clickRootAction_Function0 = null;
        this.clickDepositAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof BalanceBannerViewItemModel_) && super.equals(o)) {
            BalanceBannerViewItemModel_ balanceBannerViewItemModel_ = (BalanceBannerViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (balanceBannerViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (balanceBannerViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (balanceBannerViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (balanceBannerViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            String str = this.data_String;
            if (str == null ? balanceBannerViewItemModel_.data_String == null : str.equals(balanceBannerViewItemModel_.data_String)) {
                Function0<Unit> function0 = this.clickRootAction_Function0;
                if (function0 == null ? balanceBannerViewItemModel_.clickRootAction_Function0 == null : function0.equals(balanceBannerViewItemModel_.clickRootAction_Function0)) {
                    Function0<Unit> function02 = this.clickDepositAction_Function0;
                    Function0<Unit> function03 = balanceBannerViewItemModel_.clickDepositAction_Function0;
                    return function02 == null ? function03 == null : function02.equals(function03);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        String str = this.data_String;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.clickRootAction_Function0;
        int hashCode3 = (hashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31;
        Function0<Unit> function02 = this.clickDepositAction_Function0;
        return hashCode3 + (function02 != null ? function02.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "BalanceBannerViewItemModel_{data_String=" + this.data_String + "}" + super.toString();
    }
}
