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
import com.softlabs.core.domain.enums.BonusType;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class StakeBonusItemViewModel_ extends EpoxyModel<StakeBonusItemView> implements GeneratedModel<StakeBonusItemView>, StakeBonusItemViewModelBuilder {
    private OnModelBoundListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private BonusType type_BonusType;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(4);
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

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeBonusItemViewModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeBonusItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<StakeBonusItemViewModel_, StakeBonusItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeBonusItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<StakeBonusItemViewModel_, StakeBonusItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeBonusItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<StakeBonusItemViewModel_, StakeBonusItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public /* bridge */ /* synthetic */ StakeBonusItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<StakeBonusItemViewModel_, StakeBonusItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setType");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setStake");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public StakeBonusItemView buildView(ViewGroup parent) {
        StakeBonusItemView stakeBonusItemView = new StakeBonusItemView(parent.getContext());
        stakeBonusItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return stakeBonusItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final StakeBonusItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final StakeBonusItemView object) {
        super.bind((StakeBonusItemViewModel_) object);
        object.setClickAction(this.clickAction_Function0);
        object.setDisabled(this.disabled_Boolean);
        object.setType(this.type_BonusType);
        object.setStake(this.stake_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final StakeBonusItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof StakeBonusItemViewModel_)) {
            bind(object);
            return;
        }
        StakeBonusItemViewModel_ stakeBonusItemViewModel_ = (StakeBonusItemViewModel_) previousModel;
        super.bind((StakeBonusItemViewModel_) object);
        Function0<Unit> function0 = this.clickAction_Function0;
        if (function0 == null ? stakeBonusItemViewModel_.clickAction_Function0 != null : !function0.equals(stakeBonusItemViewModel_.clickAction_Function0)) {
            object.setClickAction(this.clickAction_Function0);
        }
        boolean z = this.disabled_Boolean;
        if (z != stakeBonusItemViewModel_.disabled_Boolean) {
            object.setDisabled(z);
        }
        BonusType bonusType = this.type_BonusType;
        if (bonusType == null ? stakeBonusItemViewModel_.type_BonusType != null : !bonusType.equals(stakeBonusItemViewModel_.type_BonusType)) {
            object.setType(this.type_BonusType);
        }
        StringAttributeData stringAttributeData = this.stake_StringAttributeData;
        StringAttributeData stringAttributeData2 = stakeBonusItemViewModel_.stake_StringAttributeData;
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
    public void handlePostBind(final StakeBonusItemView object, int position) {
        OnModelBoundListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ onBind(OnModelBoundListener<StakeBonusItemViewModel_, StakeBonusItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(StakeBonusItemView object) {
        super.unbind((StakeBonusItemViewModel_) object);
        OnModelUnboundListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ onUnbind(OnModelUnboundListener<StakeBonusItemViewModel_, StakeBonusItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final StakeBonusItemView object) {
        OnModelVisibilityStateChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final StakeBonusItemView object) {
        OnModelVisibilityChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<StakeBonusItemViewModel_, StakeBonusItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ type(BonusType type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.type_BonusType = type;
        return this;
    }

    public BonusType type() {
        return this.type_BonusType;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ disabled(boolean disabled) {
        onMutation();
        this.disabled_Boolean = disabled;
        return this;
    }

    public boolean disabled() {
        return this.disabled_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ clickAction(Function0<Unit> clickAction) {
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

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ stake(CharSequence stake) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        if (stake == null) {
            throw new IllegalArgumentException("stake cannot be null");
        }
        this.stake_StringAttributeData.setValue(stake);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ stake(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.stake_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ stake(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.stake_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    public StakeBonusItemViewModel_ stakeQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.stake_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: id */
    public StakeBonusItemViewModel_ mo6695id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: id */
    public StakeBonusItemViewModel_ mo6700id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: id */
    public StakeBonusItemViewModel_ mo6696id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: id */
    public StakeBonusItemViewModel_ mo6697id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: id */
    public StakeBonusItemViewModel_ mo6699id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: id */
    public StakeBonusItemViewModel_ mo6698id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeBonusItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public StakeBonusItemViewModel_ mo6701spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeBonusItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeBonusItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeBonusItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<StakeBonusItemView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.type_BonusType = null;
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
        if ((o instanceof StakeBonusItemViewModel_) && super.equals(o)) {
            StakeBonusItemViewModel_ stakeBonusItemViewModel_ = (StakeBonusItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (stakeBonusItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (stakeBonusItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (stakeBonusItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (stakeBonusItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            BonusType bonusType = this.type_BonusType;
            if (bonusType == null ? stakeBonusItemViewModel_.type_BonusType == null : bonusType.equals(stakeBonusItemViewModel_.type_BonusType)) {
                if (this.disabled_Boolean != stakeBonusItemViewModel_.disabled_Boolean) {
                    return false;
                }
                Function0<Unit> function0 = this.clickAction_Function0;
                if (function0 == null ? stakeBonusItemViewModel_.clickAction_Function0 == null : function0.equals(stakeBonusItemViewModel_.clickAction_Function0)) {
                    StringAttributeData stringAttributeData = this.stake_StringAttributeData;
                    StringAttributeData stringAttributeData2 = stakeBonusItemViewModel_.stake_StringAttributeData;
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
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        BonusType bonusType = this.type_BonusType;
        int hashCode2 = (((hashCode + (bonusType != null ? bonusType.hashCode() : 0)) * 31) + (this.disabled_Boolean ? 1 : 0)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        int hashCode3 = (hashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.stake_StringAttributeData;
        return hashCode3 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "StakeBonusItemViewModel_{type_BonusType=" + this.type_BonusType + ", disabled_Boolean=" + this.disabled_Boolean + ", stake_StringAttributeData=" + this.stake_StringAttributeData + "}" + super.toString();
    }
}
