package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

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
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
import java.util.BitSet;
/* loaded from: classes6.dex */
public class SportDataModelModel_ extends EpoxyModel<SportDataModel> implements GeneratedModel<SportDataModel>, SportDataModelModelBuilder {
    private SportsDiscipline data_SportsDiscipline;
    private OnModelBoundListener<SportDataModelModel_, SportDataModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<SportDataModelModel_, SportDataModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<SportDataModelModel_, SportDataModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<SportDataModelModel_, SportDataModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(6);
    private boolean isCircleBottom_Boolean = false;
    private boolean showBotSpacer_Boolean = false;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private StringAttributeData icon_StringAttributeData = new StringAttributeData();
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

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public /* bridge */ /* synthetic */ SportDataModelModelBuilder clickItem(final OnModelClickListener clickItem) {
        return clickItem((OnModelClickListener<SportDataModelModel_, SportDataModel>) clickItem);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public /* bridge */ /* synthetic */ SportDataModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<SportDataModelModel_, SportDataModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public /* bridge */ /* synthetic */ SportDataModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<SportDataModelModel_, SportDataModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public /* bridge */ /* synthetic */ SportDataModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<SportDataModelModel_, SportDataModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public /* bridge */ /* synthetic */ SportDataModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<SportDataModelModel_, SportDataModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setIcon");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setData");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public SportDataModel buildView(ViewGroup parent) {
        SportDataModel sportDataModel = new SportDataModel(parent.getContext());
        sportDataModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return sportDataModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final SportDataModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SportDataModel object) {
        super.bind((SportDataModelModel_) object);
        object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        object.clickItem(this.clickItem_OnClickListener);
        object.isCircleBottom(this.isCircleBottom_Boolean);
        object.setData(this.data_SportsDiscipline);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setShowBotSpacer(this.showBotSpacer_Boolean);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SportDataModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof SportDataModelModel_)) {
            bind(object);
            return;
        }
        SportDataModelModel_ sportDataModelModel_ = (SportDataModelModel_) previousModel;
        super.bind((SportDataModelModel_) object);
        StringAttributeData stringAttributeData = this.icon_StringAttributeData;
        if (stringAttributeData == null ? sportDataModelModel_.icon_StringAttributeData != null : !stringAttributeData.equals(sportDataModelModel_.icon_StringAttributeData)) {
            object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        }
        View.OnClickListener onClickListener = this.clickItem_OnClickListener;
        if ((onClickListener == null) != (sportDataModelModel_.clickItem_OnClickListener == null)) {
            object.clickItem(onClickListener);
        }
        boolean z = this.isCircleBottom_Boolean;
        if (z != sportDataModelModel_.isCircleBottom_Boolean) {
            object.isCircleBottom(z);
        }
        SportsDiscipline sportsDiscipline = this.data_SportsDiscipline;
        if (sportsDiscipline == null ? sportDataModelModel_.data_SportsDiscipline != null : !sportsDiscipline.equals(sportDataModelModel_.data_SportsDiscipline)) {
            object.setData(this.data_SportsDiscipline);
        }
        StringAttributeData stringAttributeData2 = this.title_StringAttributeData;
        if (stringAttributeData2 == null ? sportDataModelModel_.title_StringAttributeData != null : !stringAttributeData2.equals(sportDataModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        boolean z2 = this.showBotSpacer_Boolean;
        if (z2 != sportDataModelModel_.showBotSpacer_Boolean) {
            object.setShowBotSpacer(z2);
        }
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final SportDataModel object, int position) {
        OnModelBoundListener<SportDataModelModel_, SportDataModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ onBind(OnModelBoundListener<SportDataModelModel_, SportDataModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(SportDataModel object) {
        super.unbind((SportDataModelModel_) object);
        OnModelUnboundListener<SportDataModelModel_, SportDataModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clickItem(null);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ onUnbind(OnModelUnboundListener<SportDataModelModel_, SportDataModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final SportDataModel object) {
        OnModelVisibilityStateChangedListener<SportDataModelModel_, SportDataModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SportDataModelModel_, SportDataModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final SportDataModel object) {
        OnModelVisibilityChangedListener<SportDataModelModel_, SportDataModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<SportDataModelModel_, SportDataModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ data(SportsDiscipline data) {
        if (data == null) {
            throw new IllegalArgumentException("data cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.data_SportsDiscipline = data;
        return this;
    }

    public SportsDiscipline data() {
        return this.data_SportsDiscipline;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ isCircleBottom(boolean isCircleBottom) {
        onMutation();
        this.isCircleBottom_Boolean = isCircleBottom;
        return this;
    }

    public boolean isCircleBottom() {
        return this.isCircleBottom_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ showBotSpacer(boolean showBotSpacer) {
        onMutation();
        this.showBotSpacer_Boolean = showBotSpacer;
        return this;
    }

    public boolean showBotSpacer() {
        return this.showBotSpacer_Boolean;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getIcon(Context context) {
        return this.icon_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ icon(CharSequence icon) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (icon == null) {
            throw new IllegalArgumentException("icon cannot be null");
        }
        this.icon_StringAttributeData.setValue(icon);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ icon(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.icon_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ icon(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.icon_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ iconQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.icon_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ clickItem(final OnModelClickListener<SportDataModelModel_, SportDataModel> clickItem) {
        onMutation();
        if (clickItem == null) {
            this.clickItem_OnClickListener = null;
        } else {
            this.clickItem_OnClickListener = new WrappedEpoxyModelClickListener(clickItem);
        }
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    public SportDataModelModel_ clickItem(View.OnClickListener clickItem) {
        onMutation();
        this.clickItem_OnClickListener = clickItem;
        return this;
    }

    public View.OnClickListener clickItem() {
        return this.clickItem_OnClickListener;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: id */
    public SportDataModelModel_ mo6994id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: id */
    public SportDataModelModel_ mo6999id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: id */
    public SportDataModelModel_ mo6995id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: id */
    public SportDataModelModel_ mo6996id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: id */
    public SportDataModelModel_ mo6998id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: id */
    public SportDataModelModel_ mo6997id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportDataModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.SportDataModelModelBuilder
    /* renamed from: spanSizeOverride */
    public SportDataModelModel_ mo7000spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportDataModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportDataModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportDataModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportDataModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.data_SportsDiscipline = null;
        this.isCircleBottom_Boolean = false;
        this.showBotSpacer_Boolean = false;
        this.title_StringAttributeData = new StringAttributeData();
        this.icon_StringAttributeData = new StringAttributeData();
        this.clickItem_OnClickListener = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof SportDataModelModel_) && super.equals(o)) {
            SportDataModelModel_ sportDataModelModel_ = (SportDataModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (sportDataModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (sportDataModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (sportDataModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (sportDataModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            SportsDiscipline sportsDiscipline = this.data_SportsDiscipline;
            if (sportsDiscipline == null ? sportDataModelModel_.data_SportsDiscipline == null : sportsDiscipline.equals(sportDataModelModel_.data_SportsDiscipline)) {
                if (this.isCircleBottom_Boolean == sportDataModelModel_.isCircleBottom_Boolean && this.showBotSpacer_Boolean == sportDataModelModel_.showBotSpacer_Boolean) {
                    StringAttributeData stringAttributeData = this.title_StringAttributeData;
                    if (stringAttributeData == null ? sportDataModelModel_.title_StringAttributeData == null : stringAttributeData.equals(sportDataModelModel_.title_StringAttributeData)) {
                        StringAttributeData stringAttributeData2 = this.icon_StringAttributeData;
                        if (stringAttributeData2 == null ? sportDataModelModel_.icon_StringAttributeData == null : stringAttributeData2.equals(sportDataModelModel_.icon_StringAttributeData)) {
                            return (this.clickItem_OnClickListener == null) == (sportDataModelModel_.clickItem_OnClickListener == null);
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
        SportsDiscipline sportsDiscipline = this.data_SportsDiscipline;
        int hashCode2 = (((((hashCode + (sportsDiscipline != null ? sportsDiscipline.hashCode() : 0)) * 31) + (this.isCircleBottom_Boolean ? 1 : 0)) * 31) + (this.showBotSpacer_Boolean ? 1 : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        int hashCode3 = (hashCode2 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.icon_StringAttributeData;
        return ((hashCode3 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0)) * 31) + (this.clickItem_OnClickListener == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "SportDataModelModel_{data_SportsDiscipline=" + this.data_SportsDiscipline + ", isCircleBottom_Boolean=" + this.isCircleBottom_Boolean + ", showBotSpacer_Boolean=" + this.showBotSpacer_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", icon_StringAttributeData=" + this.icon_StringAttributeData + ", clickItem_OnClickListener=" + this.clickItem_OnClickListener + "}" + super.toString();
    }
}
