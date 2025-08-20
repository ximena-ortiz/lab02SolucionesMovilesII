package com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.airbnb.epoxy.StringAttributeData;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class StakeItemViewModel_ extends EpoxyModel<StakeItemView> implements GeneratedModel<StakeItemView>, StakeItemViewModelBuilder {
    private OnModelBoundListener<StakeItemViewModel_, StakeItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<StakeItemViewModel_, StakeItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<StakeItemViewModel_, StakeItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<StakeItemViewModel_, StakeItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(3);
    private boolean disabled_Boolean = false;
    private Function0<Unit> clickAction_Function0 = null;
    private StringAttributeData stake_StringAttributeData = new StringAttributeData();

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeItemViewModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<StakeItemViewModel_, StakeItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<StakeItemViewModel_, StakeItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<StakeItemViewModel_, StakeItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<StakeItemViewModel_, StakeItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setStake");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public StakeItemView buildView(ViewGroup parent) {
        StakeItemView stakeItemView = new StakeItemView(parent.getContext());
        stakeItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return stakeItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final StakeItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final StakeItemView object) {
        super.bind((StakeItemViewModel_) object);
        object.setClickAction(this.clickAction_Function0);
        object.setDisabled(this.disabled_Boolean);
        object.setStake(this.stake_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final StakeItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof StakeItemViewModel_)) {
            bind(object);
            return;
        }
        StakeItemViewModel_ stakeItemViewModel_ = (StakeItemViewModel_) previousModel;
        super.bind((StakeItemViewModel_) object);
        Function0<Unit> function0 = this.clickAction_Function0;
        if (function0 == null ? stakeItemViewModel_.clickAction_Function0 != null : !function0.equals(stakeItemViewModel_.clickAction_Function0)) {
            object.setClickAction(this.clickAction_Function0);
        }
        boolean z = this.disabled_Boolean;
        if (z != stakeItemViewModel_.disabled_Boolean) {
            object.setDisabled(z);
        }
        StringAttributeData stringAttributeData = this.stake_StringAttributeData;
        StringAttributeData stringAttributeData2 = stakeItemViewModel_.stake_StringAttributeData;
        if (stringAttributeData != null) {
            if (stringAttributeData.equals(stringAttributeData2)) {
                return;
            }
        } else if (stringAttributeData2 == null) {
            return;
        }
        object.setStake(this.stake_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final StakeItemView object, int position) {
        OnModelBoundListener<StakeItemViewModel_, StakeItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ onBind(OnModelBoundListener<StakeItemViewModel_, StakeItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(StakeItemView object) {
        super.unbind((StakeItemViewModel_) object);
        OnModelUnboundListener<StakeItemViewModel_, StakeItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ onUnbind(OnModelUnboundListener<StakeItemViewModel_, StakeItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final StakeItemView object) {
        OnModelVisibilityStateChangedListener<StakeItemViewModel_, StakeItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StakeItemViewModel_, StakeItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final StakeItemView object) {
        OnModelVisibilityChangedListener<StakeItemViewModel_, StakeItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<StakeItemViewModel_, StakeItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ disabled(boolean disabled) {
        onMutation();
        this.disabled_Boolean = disabled;
        return this;
    }

    public boolean disabled() {
        return this.disabled_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ clickAction(Function0<Unit> clickAction) {
        onMutation();
        this.clickAction_Function0 = clickAction;
        return this;
    }

    public Function0<Unit> clickAction() {
        return this.clickAction_Function0;
    }

    public CharSequence getStake(Context context) {
        return this.stake_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ stake(CharSequence stake) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        if (stake == null) {
            throw new IllegalArgumentException("stake cannot be null");
        }
        this.stake_StringAttributeData.setValue(stake);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ stake(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.stake_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ stake(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.stake_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    public StakeItemViewModel_ stakeQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.stake_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: id */
    public StakeItemViewModel_ mo6702id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: id */
    public StakeItemViewModel_ mo6707id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: id */
    public StakeItemViewModel_ mo6703id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: id */
    public StakeItemViewModel_ mo6704id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: id */
    public StakeItemViewModel_ mo6706id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: id */
    public StakeItemViewModel_ mo6705id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public StakeItemViewModel_ mo6708spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeItemView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.disabled_Boolean = false;
        this.clickAction_Function0 = null;
        this.stake_StringAttributeData = new StringAttributeData();
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof StakeItemViewModel_) && super.equals(o)) {
            StakeItemViewModel_ stakeItemViewModel_ = (StakeItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (stakeItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (stakeItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (stakeItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (stakeItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null) && this.disabled_Boolean == stakeItemViewModel_.disabled_Boolean) {
                Function0<Unit> function0 = this.clickAction_Function0;
                if (function0 == null ? stakeItemViewModel_.clickAction_Function0 == null : function0.equals(stakeItemViewModel_.clickAction_Function0)) {
                    StringAttributeData stringAttributeData = this.stake_StringAttributeData;
                    StringAttributeData stringAttributeData2 = stakeItemViewModel_.stake_StringAttributeData;
                    return stringAttributeData == null ? stringAttributeData2 == null : stringAttributeData.equals(stringAttributeData2);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31) + (this.disabled_Boolean ? 1 : 0)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        int hashCode2 = (hashCode + (function0 != null ? function0.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.stake_StringAttributeData;
        return hashCode2 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "StakeItemViewModel_{disabled_Boolean=" + this.disabled_Boolean + ", stake_StringAttributeData=" + this.stake_StringAttributeData + "}" + super.toString();
    }
}
