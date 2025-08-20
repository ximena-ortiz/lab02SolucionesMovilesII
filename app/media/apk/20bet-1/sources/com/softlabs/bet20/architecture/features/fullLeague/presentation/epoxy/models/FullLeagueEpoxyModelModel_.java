package com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models;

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
import com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventOutcomeStatus;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.OddsWithAnimation;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.TouchListenerState;
import java.util.BitSet;
/* loaded from: classes5.dex */
public class FullLeagueEpoxyModelModel_ extends EpoxyModel<FullLeagueEpoxyModel> implements GeneratedModel<FullLeagueEpoxyModel>, FullLeagueEpoxyModelModelBuilder {
    private FullEventOutcomeStatus backgroundToRoot_FullEventOutcomeStatus;
    private OddsWithAnimation odds_OddsWithAnimation;
    private OnModelBoundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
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

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ FullLeagueEpoxyModelModelBuilder clickItem(final OnModelClickListener clickItem) {
        return clickItem((OnModelClickListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel>) clickItem);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ FullLeagueEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ FullLeagueEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ FullLeagueEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ FullLeagueEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setOdds");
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
    public FullLeagueEpoxyModel buildView(ViewGroup parent) {
        FullLeagueEpoxyModel fullLeagueEpoxyModel = new FullLeagueEpoxyModel(parent.getContext());
        fullLeagueEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return fullLeagueEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final FullLeagueEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final FullLeagueEpoxyModel object) {
        super.bind((FullLeagueEpoxyModelModel_) object);
        object.clickItem(this.clickItem_OnClickListener);
        object.setOdds(this.odds_OddsWithAnimation);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setTouchListener(this.touchListener_TouchListenerState);
        object.isShowAnimation(this.isShowAnimation_Boolean);
        object.setBackgroundToRoot(this.backgroundToRoot_FullEventOutcomeStatus);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final FullLeagueEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof FullLeagueEpoxyModelModel_)) {
            bind(object);
            return;
        }
        FullLeagueEpoxyModelModel_ fullLeagueEpoxyModelModel_ = (FullLeagueEpoxyModelModel_) previousModel;
        super.bind((FullLeagueEpoxyModelModel_) object);
        View.OnClickListener onClickListener = this.clickItem_OnClickListener;
        if ((onClickListener == null) != (fullLeagueEpoxyModelModel_.clickItem_OnClickListener == null)) {
            object.clickItem(onClickListener);
        }
        OddsWithAnimation oddsWithAnimation = this.odds_OddsWithAnimation;
        if (oddsWithAnimation == null ? fullLeagueEpoxyModelModel_.odds_OddsWithAnimation != null : !oddsWithAnimation.equals(fullLeagueEpoxyModelModel_.odds_OddsWithAnimation)) {
            object.setOdds(this.odds_OddsWithAnimation);
        }
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        if (stringAttributeData == null ? fullLeagueEpoxyModelModel_.title_StringAttributeData != null : !stringAttributeData.equals(fullLeagueEpoxyModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        TouchListenerState touchListenerState = this.touchListener_TouchListenerState;
        if (touchListenerState == null ? fullLeagueEpoxyModelModel_.touchListener_TouchListenerState != null : !touchListenerState.equals(fullLeagueEpoxyModelModel_.touchListener_TouchListenerState)) {
            object.setTouchListener(this.touchListener_TouchListenerState);
        }
        boolean z = this.isShowAnimation_Boolean;
        if (z != fullLeagueEpoxyModelModel_.isShowAnimation_Boolean) {
            object.isShowAnimation(z);
        }
        FullEventOutcomeStatus fullEventOutcomeStatus = this.backgroundToRoot_FullEventOutcomeStatus;
        FullEventOutcomeStatus fullEventOutcomeStatus2 = fullLeagueEpoxyModelModel_.backgroundToRoot_FullEventOutcomeStatus;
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
    public void handlePostBind(final FullLeagueEpoxyModel object, int position) {
        OnModelBoundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ onBind(OnModelBoundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(FullLeagueEpoxyModel object) {
        super.unbind((FullLeagueEpoxyModelModel_) object);
        OnModelUnboundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clickItem(null);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ onUnbind(OnModelUnboundListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final FullLeagueEpoxyModel object) {
        OnModelVisibilityStateChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final FullLeagueEpoxyModel object) {
        OnModelVisibilityChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ odds(OddsWithAnimation odds) {
        if (odds == null) {
            throw new IllegalArgumentException("odds cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.odds_OddsWithAnimation = odds;
        return this;
    }

    public OddsWithAnimation odds() {
        return this.odds_OddsWithAnimation;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ backgroundToRoot(FullEventOutcomeStatus backgroundToRoot) {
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

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ touchListener(TouchListenerState touchListener) {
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

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ isShowAnimation(boolean isShowAnimation) {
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

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ clickItem(final OnModelClickListener<FullLeagueEpoxyModelModel_, FullLeagueEpoxyModel> clickItem) {
        onMutation();
        if (clickItem == null) {
            this.clickItem_OnClickListener = null;
        } else {
            this.clickItem_OnClickListener = new WrappedEpoxyModelClickListener(clickItem);
        }
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    public FullLeagueEpoxyModelModel_ clickItem(View.OnClickListener clickItem) {
        onMutation();
        this.clickItem_OnClickListener = clickItem;
        return this;
    }

    public View.OnClickListener clickItem() {
        return this.clickItem_OnClickListener;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: id */
    public FullLeagueEpoxyModelModel_ mo6840id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: id */
    public FullLeagueEpoxyModelModel_ mo6845id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: id */
    public FullLeagueEpoxyModelModel_ mo6841id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: id */
    public FullLeagueEpoxyModelModel_ mo6842id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: id */
    public FullLeagueEpoxyModelModel_ mo6844id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: id */
    public FullLeagueEpoxyModelModel_ mo6843id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<FullLeagueEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.models.FullLeagueEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public FullLeagueEpoxyModelModel_ mo6846spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<FullLeagueEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<FullLeagueEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<FullLeagueEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<FullLeagueEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.odds_OddsWithAnimation = null;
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
        if ((o instanceof FullLeagueEpoxyModelModel_) && super.equals(o)) {
            FullLeagueEpoxyModelModel_ fullLeagueEpoxyModelModel_ = (FullLeagueEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (fullLeagueEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (fullLeagueEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (fullLeagueEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (fullLeagueEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            OddsWithAnimation oddsWithAnimation = this.odds_OddsWithAnimation;
            if (oddsWithAnimation == null ? fullLeagueEpoxyModelModel_.odds_OddsWithAnimation == null : oddsWithAnimation.equals(fullLeagueEpoxyModelModel_.odds_OddsWithAnimation)) {
                FullEventOutcomeStatus fullEventOutcomeStatus = this.backgroundToRoot_FullEventOutcomeStatus;
                if (fullEventOutcomeStatus == null ? fullLeagueEpoxyModelModel_.backgroundToRoot_FullEventOutcomeStatus == null : fullEventOutcomeStatus.equals(fullLeagueEpoxyModelModel_.backgroundToRoot_FullEventOutcomeStatus)) {
                    TouchListenerState touchListenerState = this.touchListener_TouchListenerState;
                    if (touchListenerState == null ? fullLeagueEpoxyModelModel_.touchListener_TouchListenerState == null : touchListenerState.equals(fullLeagueEpoxyModelModel_.touchListener_TouchListenerState)) {
                        if (this.isShowAnimation_Boolean != fullLeagueEpoxyModelModel_.isShowAnimation_Boolean) {
                            return false;
                        }
                        StringAttributeData stringAttributeData = this.title_StringAttributeData;
                        if (stringAttributeData == null ? fullLeagueEpoxyModelModel_.title_StringAttributeData == null : stringAttributeData.equals(fullLeagueEpoxyModelModel_.title_StringAttributeData)) {
                            return (this.clickItem_OnClickListener == null) == (fullLeagueEpoxyModelModel_.clickItem_OnClickListener == null);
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
        OddsWithAnimation oddsWithAnimation = this.odds_OddsWithAnimation;
        int hashCode2 = (hashCode + (oddsWithAnimation != null ? oddsWithAnimation.hashCode() : 0)) * 31;
        FullEventOutcomeStatus fullEventOutcomeStatus = this.backgroundToRoot_FullEventOutcomeStatus;
        int hashCode3 = (hashCode2 + (fullEventOutcomeStatus != null ? fullEventOutcomeStatus.hashCode() : 0)) * 31;
        TouchListenerState touchListenerState = this.touchListener_TouchListenerState;
        int hashCode4 = (((hashCode3 + (touchListenerState != null ? touchListenerState.hashCode() : 0)) * 31) + (this.isShowAnimation_Boolean ? 1 : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        return ((hashCode4 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31) + (this.clickItem_OnClickListener == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "FullLeagueEpoxyModelModel_{odds_OddsWithAnimation=" + this.odds_OddsWithAnimation + ", backgroundToRoot_FullEventOutcomeStatus=" + this.backgroundToRoot_FullEventOutcomeStatus + ", touchListener_TouchListenerState=" + this.touchListener_TouchListenerState + ", isShowAnimation_Boolean=" + this.isShowAnimation_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", clickItem_OnClickListener=" + this.clickItem_OnClickListener + "}" + super.toString();
    }
}
