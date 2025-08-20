package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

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
import java.util.BitSet;
/* loaded from: classes6.dex */
public class PreMatchAndLeagueModelModel_ extends EpoxyModel<PreMatchAndLeagueModel> implements GeneratedModel<PreMatchAndLeagueModel>, PreMatchAndLeagueModelModelBuilder {
    private OnModelBoundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(10);
    private boolean showBotSpacer_Boolean = false;
    private boolean showBotSecondSpacer_Boolean = false;
    private boolean roundedSpacer_Boolean = false;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private StringAttributeData totalCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData dataOwnership_StringAttributeData = new StringAttributeData();
    private StringAttributeData lineCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData liveCount_StringAttributeData = new StringAttributeData();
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

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean shouldSaveViewState() {
        return true;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchAndLeagueModelModelBuilder clickItem(final OnModelClickListener clickItem) {
        return clickItem((OnModelClickListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel>) clickItem);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchAndLeagueModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchAndLeagueModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchAndLeagueModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchAndLeagueModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(8)) {
            throw new IllegalStateException("A value is required for setIcon");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setTotalCount");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            throw new IllegalStateException("A value is required for setDataOwnership");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(7)) {
            throw new IllegalStateException("A value is required for setLiveCount");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(6)) {
            throw new IllegalStateException("A value is required for setLineCount");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PreMatchAndLeagueModel buildView(ViewGroup parent) {
        PreMatchAndLeagueModel preMatchAndLeagueModel = new PreMatchAndLeagueModel(parent.getContext());
        preMatchAndLeagueModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return preMatchAndLeagueModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PreMatchAndLeagueModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchAndLeagueModel object) {
        super.bind((PreMatchAndLeagueModelModel_) object);
        object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        object.setTotalCount(this.totalCount_StringAttributeData.toString(object.getContext()));
        object.clickItem(this.clickItem_OnClickListener);
        object.setRoundedSpacer(this.roundedSpacer_Boolean);
        object.setDataOwnership(this.dataOwnership_StringAttributeData.toString(object.getContext()));
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setLiveCount(this.liveCount_StringAttributeData.toString(object.getContext()));
        object.setShowBotSpacer(this.showBotSpacer_Boolean);
        object.setShowBotSecondSpacer(this.showBotSecondSpacer_Boolean);
        object.setLineCount(this.lineCount_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchAndLeagueModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PreMatchAndLeagueModelModel_)) {
            bind(object);
            return;
        }
        PreMatchAndLeagueModelModel_ preMatchAndLeagueModelModel_ = (PreMatchAndLeagueModelModel_) previousModel;
        super.bind((PreMatchAndLeagueModelModel_) object);
        StringAttributeData stringAttributeData = this.icon_StringAttributeData;
        if (stringAttributeData == null ? preMatchAndLeagueModelModel_.icon_StringAttributeData != null : !stringAttributeData.equals(preMatchAndLeagueModelModel_.icon_StringAttributeData)) {
            object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
        if (stringAttributeData2 == null ? preMatchAndLeagueModelModel_.totalCount_StringAttributeData != null : !stringAttributeData2.equals(preMatchAndLeagueModelModel_.totalCount_StringAttributeData)) {
            object.setTotalCount(this.totalCount_StringAttributeData.toString(object.getContext()));
        }
        View.OnClickListener onClickListener = this.clickItem_OnClickListener;
        if ((onClickListener == null) != (preMatchAndLeagueModelModel_.clickItem_OnClickListener == null)) {
            object.clickItem(onClickListener);
        }
        boolean z = this.roundedSpacer_Boolean;
        if (z != preMatchAndLeagueModelModel_.roundedSpacer_Boolean) {
            object.setRoundedSpacer(z);
        }
        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
        if (stringAttributeData3 == null ? preMatchAndLeagueModelModel_.dataOwnership_StringAttributeData != null : !stringAttributeData3.equals(preMatchAndLeagueModelModel_.dataOwnership_StringAttributeData)) {
            object.setDataOwnership(this.dataOwnership_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData4 = this.title_StringAttributeData;
        if (stringAttributeData4 == null ? preMatchAndLeagueModelModel_.title_StringAttributeData != null : !stringAttributeData4.equals(preMatchAndLeagueModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
        if (stringAttributeData5 == null ? preMatchAndLeagueModelModel_.liveCount_StringAttributeData != null : !stringAttributeData5.equals(preMatchAndLeagueModelModel_.liveCount_StringAttributeData)) {
            object.setLiveCount(this.liveCount_StringAttributeData.toString(object.getContext()));
        }
        boolean z2 = this.showBotSpacer_Boolean;
        if (z2 != preMatchAndLeagueModelModel_.showBotSpacer_Boolean) {
            object.setShowBotSpacer(z2);
        }
        boolean z3 = this.showBotSecondSpacer_Boolean;
        if (z3 != preMatchAndLeagueModelModel_.showBotSecondSpacer_Boolean) {
            object.setShowBotSecondSpacer(z3);
        }
        StringAttributeData stringAttributeData6 = this.lineCount_StringAttributeData;
        StringAttributeData stringAttributeData7 = preMatchAndLeagueModelModel_.lineCount_StringAttributeData;
        if (stringAttributeData6 != null) {
            if (stringAttributeData6.equals(stringAttributeData7)) {
                return;
            }
        } else if (stringAttributeData7 == null) {
            return;
        }
        object.setLineCount(this.lineCount_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PreMatchAndLeagueModel object, int position) {
        OnModelBoundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ onBind(OnModelBoundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PreMatchAndLeagueModel object) {
        super.unbind((PreMatchAndLeagueModelModel_) object);
        OnModelUnboundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clickItem(null);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ onUnbind(OnModelUnboundListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PreMatchAndLeagueModel object) {
        OnModelVisibilityStateChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PreMatchAndLeagueModel object) {
        OnModelVisibilityChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ showBotSpacer(boolean showBotSpacer) {
        onMutation();
        this.showBotSpacer_Boolean = showBotSpacer;
        return this;
    }

    public boolean showBotSpacer() {
        return this.showBotSpacer_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ showBotSecondSpacer(boolean showBotSecondSpacer) {
        onMutation();
        this.showBotSecondSpacer_Boolean = showBotSecondSpacer;
        return this;
    }

    public boolean showBotSecondSpacer() {
        return this.showBotSecondSpacer_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ roundedSpacer(boolean roundedSpacer) {
        onMutation();
        this.roundedSpacer_Boolean = roundedSpacer;
        return this;
    }

    public boolean roundedSpacer() {
        return this.roundedSpacer_Boolean;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getTotalCount(Context context) {
        return this.totalCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ totalCount(CharSequence totalCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (totalCount == null) {
            throw new IllegalArgumentException("totalCount cannot be null");
        }
        this.totalCount_StringAttributeData.setValue(totalCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ totalCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.totalCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ totalCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.totalCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ totalCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.totalCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getDataOwnership(Context context) {
        return this.dataOwnership_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ dataOwnership(CharSequence dataOwnership) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        if (dataOwnership == null) {
            throw new IllegalArgumentException("dataOwnership cannot be null");
        }
        this.dataOwnership_StringAttributeData.setValue(dataOwnership);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ dataOwnership(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.dataOwnership_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ dataOwnership(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.dataOwnership_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ dataOwnershipQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.dataOwnership_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getLineCount(Context context) {
        return this.lineCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ lineCount(CharSequence lineCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        if (lineCount == null) {
            throw new IllegalArgumentException("lineCount cannot be null");
        }
        this.lineCount_StringAttributeData.setValue(lineCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ lineCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.lineCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ lineCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.lineCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ lineCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.lineCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getLiveCount(Context context) {
        return this.liveCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ liveCount(CharSequence liveCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        if (liveCount == null) {
            throw new IllegalArgumentException("liveCount cannot be null");
        }
        this.liveCount_StringAttributeData.setValue(liveCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ liveCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.liveCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ liveCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.liveCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ liveCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.liveCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getIcon(Context context) {
        return this.icon_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ icon(CharSequence icon) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(8);
        if (icon == null) {
            throw new IllegalArgumentException("icon cannot be null");
        }
        this.icon_StringAttributeData.setValue(icon);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ icon(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(8);
        this.icon_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ icon(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(8);
        this.icon_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ iconQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(8);
        this.icon_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ clickItem(final OnModelClickListener<PreMatchAndLeagueModelModel_, PreMatchAndLeagueModel> clickItem) {
        onMutation();
        if (clickItem == null) {
            this.clickItem_OnClickListener = null;
        } else {
            this.clickItem_OnClickListener = new WrappedEpoxyModelClickListener(clickItem);
        }
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    public PreMatchAndLeagueModelModel_ clickItem(View.OnClickListener clickItem) {
        onMutation();
        this.clickItem_OnClickListener = clickItem;
        return this;
    }

    public View.OnClickListener clickItem() {
        return this.clickItem_OnClickListener;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: id */
    public PreMatchAndLeagueModelModel_ mo7010id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: id */
    public PreMatchAndLeagueModelModel_ mo7015id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: id */
    public PreMatchAndLeagueModelModel_ mo7011id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: id */
    public PreMatchAndLeagueModelModel_ mo7012id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: id */
    public PreMatchAndLeagueModelModel_ mo7014id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: id */
    public PreMatchAndLeagueModelModel_ mo7013id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchAndLeagueModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PreMatchAndLeagueModelModel_ mo7016spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchAndLeagueModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchAndLeagueModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchAndLeagueModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchAndLeagueModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.showBotSpacer_Boolean = false;
        this.showBotSecondSpacer_Boolean = false;
        this.roundedSpacer_Boolean = false;
        this.title_StringAttributeData = new StringAttributeData();
        this.totalCount_StringAttributeData = new StringAttributeData();
        this.dataOwnership_StringAttributeData = new StringAttributeData();
        this.lineCount_StringAttributeData = new StringAttributeData();
        this.liveCount_StringAttributeData = new StringAttributeData();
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
        if ((o instanceof PreMatchAndLeagueModelModel_) && super.equals(o)) {
            PreMatchAndLeagueModelModel_ preMatchAndLeagueModelModel_ = (PreMatchAndLeagueModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (preMatchAndLeagueModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (preMatchAndLeagueModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (preMatchAndLeagueModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (preMatchAndLeagueModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null) && this.showBotSpacer_Boolean == preMatchAndLeagueModelModel_.showBotSpacer_Boolean && this.showBotSecondSpacer_Boolean == preMatchAndLeagueModelModel_.showBotSecondSpacer_Boolean && this.roundedSpacer_Boolean == preMatchAndLeagueModelModel_.roundedSpacer_Boolean) {
                StringAttributeData stringAttributeData = this.title_StringAttributeData;
                if (stringAttributeData == null ? preMatchAndLeagueModelModel_.title_StringAttributeData == null : stringAttributeData.equals(preMatchAndLeagueModelModel_.title_StringAttributeData)) {
                    StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
                    if (stringAttributeData2 == null ? preMatchAndLeagueModelModel_.totalCount_StringAttributeData == null : stringAttributeData2.equals(preMatchAndLeagueModelModel_.totalCount_StringAttributeData)) {
                        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
                        if (stringAttributeData3 == null ? preMatchAndLeagueModelModel_.dataOwnership_StringAttributeData == null : stringAttributeData3.equals(preMatchAndLeagueModelModel_.dataOwnership_StringAttributeData)) {
                            StringAttributeData stringAttributeData4 = this.lineCount_StringAttributeData;
                            if (stringAttributeData4 == null ? preMatchAndLeagueModelModel_.lineCount_StringAttributeData == null : stringAttributeData4.equals(preMatchAndLeagueModelModel_.lineCount_StringAttributeData)) {
                                StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
                                if (stringAttributeData5 == null ? preMatchAndLeagueModelModel_.liveCount_StringAttributeData == null : stringAttributeData5.equals(preMatchAndLeagueModelModel_.liveCount_StringAttributeData)) {
                                    StringAttributeData stringAttributeData6 = this.icon_StringAttributeData;
                                    if (stringAttributeData6 == null ? preMatchAndLeagueModelModel_.icon_StringAttributeData == null : stringAttributeData6.equals(preMatchAndLeagueModelModel_.icon_StringAttributeData)) {
                                        return (this.clickItem_OnClickListener == null) == (preMatchAndLeagueModelModel_.clickItem_OnClickListener == null);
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
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.showBotSpacer_Boolean ? 1 : 0)) * 31) + (this.showBotSecondSpacer_Boolean ? 1 : 0)) * 31) + (this.roundedSpacer_Boolean ? 1 : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        int hashCode2 = (hashCode + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
        int hashCode3 = (hashCode2 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
        int hashCode4 = (hashCode3 + (stringAttributeData3 != null ? stringAttributeData3.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData4 = this.lineCount_StringAttributeData;
        int hashCode5 = (hashCode4 + (stringAttributeData4 != null ? stringAttributeData4.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
        int hashCode6 = (hashCode5 + (stringAttributeData5 != null ? stringAttributeData5.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData6 = this.icon_StringAttributeData;
        return ((hashCode6 + (stringAttributeData6 != null ? stringAttributeData6.hashCode() : 0)) * 31) + (this.clickItem_OnClickListener == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PreMatchAndLeagueModelModel_{showBotSpacer_Boolean=" + this.showBotSpacer_Boolean + ", showBotSecondSpacer_Boolean=" + this.showBotSecondSpacer_Boolean + ", roundedSpacer_Boolean=" + this.roundedSpacer_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", totalCount_StringAttributeData=" + this.totalCount_StringAttributeData + ", dataOwnership_StringAttributeData=" + this.dataOwnership_StringAttributeData + ", lineCount_StringAttributeData=" + this.lineCount_StringAttributeData + ", liveCount_StringAttributeData=" + this.liveCount_StringAttributeData + ", icon_StringAttributeData=" + this.icon_StringAttributeData + ", clickItem_OnClickListener=" + this.clickItem_OnClickListener + "}" + super.toString();
    }
}
