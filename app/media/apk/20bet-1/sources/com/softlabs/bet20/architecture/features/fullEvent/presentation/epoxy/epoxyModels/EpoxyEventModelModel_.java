package com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelClickListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.airbnb.epoxy.StringAttributeData;
import com.airbnb.epoxy.WrappedEpoxyModelClickListener;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.CoefWithAnimation;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventOutcomeStatus;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.TouchListenerState;
import java.util.BitSet;
/* loaded from: classes5.dex */
public class EpoxyEventModelModel_ extends EpoxyModel<EpoxyEventModel> implements GeneratedModel<EpoxyEventModel>, EpoxyEventModelModelBuilder {
    private FullEventOutcomeStatus backgroundToRoot_FullEventOutcomeStatus;
    private CoefWithAnimation coef_CoefWithAnimation;
    private OnModelBoundListener<EpoxyEventModelModel_, EpoxyEventModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<EpoxyEventModelModel_, EpoxyEventModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<EpoxyEventModelModel_, EpoxyEventModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<EpoxyEventModelModel_, EpoxyEventModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private TouchListenerState touchListener_TouchListenerState;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(6);
    private boolean isShowAnimation_Boolean = false;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private View.OnClickListener clickItem_OnClickListener = null;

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

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public /* bridge */ /* synthetic */ EpoxyEventModelModelBuilder clickItem(final OnModelClickListener clickItem) {
        return clickItem((OnModelClickListener<EpoxyEventModelModel_, EpoxyEventModel>) clickItem);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public /* bridge */ /* synthetic */ EpoxyEventModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<EpoxyEventModelModel_, EpoxyEventModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public /* bridge */ /* synthetic */ EpoxyEventModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<EpoxyEventModelModel_, EpoxyEventModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public /* bridge */ /* synthetic */ EpoxyEventModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<EpoxyEventModelModel_, EpoxyEventModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public /* bridge */ /* synthetic */ EpoxyEventModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<EpoxyEventModelModel_, EpoxyEventModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setCoef");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setTouchListener");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(1)) {
            throw new IllegalStateException("A value is required for setBackgroundToRoot");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyEventModel buildView(ViewGroup parent) {
        EpoxyEventModel epoxyEventModel = new EpoxyEventModel(parent.getContext());
        epoxyEventModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return epoxyEventModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final EpoxyEventModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final EpoxyEventModel object) {
        super.bind((EpoxyEventModelModel_) object);
        object.clickItem(this.clickItem_OnClickListener);
        object.setCoef(this.coef_CoefWithAnimation);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setTouchListener(this.touchListener_TouchListenerState);
        object.isShowAnimation(this.isShowAnimation_Boolean);
        object.setBackgroundToRoot(this.backgroundToRoot_FullEventOutcomeStatus);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final EpoxyEventModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof EpoxyEventModelModel_)) {
            bind(object);
            return;
        }
        EpoxyEventModelModel_ epoxyEventModelModel_ = (EpoxyEventModelModel_) previousModel;
        super.bind((EpoxyEventModelModel_) object);
        View.OnClickListener onClickListener = this.clickItem_OnClickListener;
        if ((onClickListener == null) != (epoxyEventModelModel_.clickItem_OnClickListener == null)) {
            object.clickItem(onClickListener);
        }
        CoefWithAnimation coefWithAnimation = this.coef_CoefWithAnimation;
        if (coefWithAnimation == null ? epoxyEventModelModel_.coef_CoefWithAnimation != null : !coefWithAnimation.equals(epoxyEventModelModel_.coef_CoefWithAnimation)) {
            object.setCoef(this.coef_CoefWithAnimation);
        }
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        if (stringAttributeData == null ? epoxyEventModelModel_.title_StringAttributeData != null : !stringAttributeData.equals(epoxyEventModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        TouchListenerState touchListenerState = this.touchListener_TouchListenerState;
        if (touchListenerState == null ? epoxyEventModelModel_.touchListener_TouchListenerState != null : !touchListenerState.equals(epoxyEventModelModel_.touchListener_TouchListenerState)) {
            object.setTouchListener(this.touchListener_TouchListenerState);
        }
        boolean z = this.isShowAnimation_Boolean;
        if (z != epoxyEventModelModel_.isShowAnimation_Boolean) {
            object.isShowAnimation(z);
        }
        FullEventOutcomeStatus fullEventOutcomeStatus = this.backgroundToRoot_FullEventOutcomeStatus;
        FullEventOutcomeStatus fullEventOutcomeStatus2 = epoxyEventModelModel_.backgroundToRoot_FullEventOutcomeStatus;
        if (fullEventOutcomeStatus != null) {
            if (fullEventOutcomeStatus.equals(fullEventOutcomeStatus2)) {
                return;
            }
        } else if (fullEventOutcomeStatus2 == null) {
            return;
        }
        object.setBackgroundToRoot(this.backgroundToRoot_FullEventOutcomeStatus);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final EpoxyEventModel object, int position) {
        OnModelBoundListener<EpoxyEventModelModel_, EpoxyEventModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ onBind(OnModelBoundListener<EpoxyEventModelModel_, EpoxyEventModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(EpoxyEventModel object) {
        super.unbind((EpoxyEventModelModel_) object);
        OnModelUnboundListener<EpoxyEventModelModel_, EpoxyEventModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clickItem(null);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ onUnbind(OnModelUnboundListener<EpoxyEventModelModel_, EpoxyEventModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final EpoxyEventModel object) {
        OnModelVisibilityStateChangedListener<EpoxyEventModelModel_, EpoxyEventModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<EpoxyEventModelModel_, EpoxyEventModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final EpoxyEventModel object) {
        OnModelVisibilityChangedListener<EpoxyEventModelModel_, EpoxyEventModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<EpoxyEventModelModel_, EpoxyEventModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ coef(CoefWithAnimation coef) {
        if (coef == null) {
            throw new IllegalArgumentException("coef cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.coef_CoefWithAnimation = coef;
        return this;
    }

    public CoefWithAnimation coef() {
        return this.coef_CoefWithAnimation;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ backgroundToRoot(FullEventOutcomeStatus backgroundToRoot) {
        if (backgroundToRoot == null) {
            throw new IllegalArgumentException("backgroundToRoot cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(1);
        onMutation();
        this.backgroundToRoot_FullEventOutcomeStatus = backgroundToRoot;
        return this;
    }

    public FullEventOutcomeStatus backgroundToRoot() {
        return this.backgroundToRoot_FullEventOutcomeStatus;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ touchListener(TouchListenerState touchListener) {
        if (touchListener == null) {
            throw new IllegalArgumentException("touchListener cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.touchListener_TouchListenerState = touchListener;
        return this;
    }

    public TouchListenerState touchListener() {
        return this.touchListener_TouchListenerState;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ isShowAnimation(boolean isShowAnimation) {
        onMutation();
        this.isShowAnimation_Boolean = isShowAnimation;
        return this;
    }

    public boolean isShowAnimation() {
        return this.isShowAnimation_Boolean;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ clickItem(final OnModelClickListener<EpoxyEventModelModel_, EpoxyEventModel> clickItem) {
        onMutation();
        if (clickItem == null) {
            this.clickItem_OnClickListener = null;
        } else {
            this.clickItem_OnClickListener = new WrappedEpoxyModelClickListener(clickItem);
        }
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    public EpoxyEventModelModel_ clickItem(View.OnClickListener clickItem) {
        onMutation();
        this.clickItem_OnClickListener = clickItem;
        return this;
    }

    public View.OnClickListener clickItem() {
        return this.clickItem_OnClickListener;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: id */
    public EpoxyEventModelModel_ mo6817id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: id */
    public EpoxyEventModelModel_ mo6822id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: id */
    public EpoxyEventModelModel_ mo6818id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: id */
    public EpoxyEventModelModel_ mo6819id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: id */
    public EpoxyEventModelModel_ mo6821id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: id */
    public EpoxyEventModelModel_ mo6820id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EpoxyEventModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.EpoxyEventModelModelBuilder
    /* renamed from: spanSizeOverride */
    public EpoxyEventModelModel_ mo6823spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EpoxyEventModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EpoxyEventModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EpoxyEventModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EpoxyEventModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.coef_CoefWithAnimation = null;
        this.backgroundToRoot_FullEventOutcomeStatus = null;
        this.touchListener_TouchListenerState = null;
        this.isShowAnimation_Boolean = false;
        this.title_StringAttributeData = new StringAttributeData();
        this.clickItem_OnClickListener = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof EpoxyEventModelModel_) && super.equals(o)) {
            EpoxyEventModelModel_ epoxyEventModelModel_ = (EpoxyEventModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (epoxyEventModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (epoxyEventModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (epoxyEventModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (epoxyEventModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            CoefWithAnimation coefWithAnimation = this.coef_CoefWithAnimation;
            if (coefWithAnimation == null ? epoxyEventModelModel_.coef_CoefWithAnimation == null : coefWithAnimation.equals(epoxyEventModelModel_.coef_CoefWithAnimation)) {
                FullEventOutcomeStatus fullEventOutcomeStatus = this.backgroundToRoot_FullEventOutcomeStatus;
                if (fullEventOutcomeStatus == null ? epoxyEventModelModel_.backgroundToRoot_FullEventOutcomeStatus == null : fullEventOutcomeStatus.equals(epoxyEventModelModel_.backgroundToRoot_FullEventOutcomeStatus)) {
                    TouchListenerState touchListenerState = this.touchListener_TouchListenerState;
                    if (touchListenerState == null ? epoxyEventModelModel_.touchListener_TouchListenerState == null : touchListenerState.equals(epoxyEventModelModel_.touchListener_TouchListenerState)) {
                        if (this.isShowAnimation_Boolean != epoxyEventModelModel_.isShowAnimation_Boolean) {
                            return false;
                        }
                        StringAttributeData stringAttributeData = this.title_StringAttributeData;
                        if (stringAttributeData == null ? epoxyEventModelModel_.title_StringAttributeData == null : stringAttributeData.equals(epoxyEventModelModel_.title_StringAttributeData)) {
                            return (this.clickItem_OnClickListener == null) == (epoxyEventModelModel_.clickItem_OnClickListener == null);
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        CoefWithAnimation coefWithAnimation = this.coef_CoefWithAnimation;
        int hashCode2 = (hashCode + (coefWithAnimation != null ? coefWithAnimation.hashCode() : 0)) * 31;
        FullEventOutcomeStatus fullEventOutcomeStatus = this.backgroundToRoot_FullEventOutcomeStatus;
        int hashCode3 = (hashCode2 + (fullEventOutcomeStatus != null ? fullEventOutcomeStatus.hashCode() : 0)) * 31;
        TouchListenerState touchListenerState = this.touchListener_TouchListenerState;
        int hashCode4 = (((hashCode3 + (touchListenerState != null ? touchListenerState.hashCode() : 0)) * 31) + (this.isShowAnimation_Boolean ? 1 : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        return ((hashCode4 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31) + (this.clickItem_OnClickListener == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "EpoxyEventModelModel_{coef_CoefWithAnimation=" + this.coef_CoefWithAnimation + ", backgroundToRoot_FullEventOutcomeStatus=" + this.backgroundToRoot_FullEventOutcomeStatus + ", touchListener_TouchListenerState=" + this.touchListener_TouchListenerState + ", isShowAnimation_Boolean=" + this.isShowAnimation_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", clickItem_OnClickListener=" + this.clickItem_OnClickListener + "}" + super.toString();
    }
}
