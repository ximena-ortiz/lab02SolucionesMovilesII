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
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
/* loaded from: classes6.dex */
public class PrematchLeagueModelModel_ extends EpoxyModel<PrematchLeagueModel> implements GeneratedModel<PrematchLeagueModel>, PrematchLeagueModelModelBuilder {
    private SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague callbackData_NavToEventsFragmentFromTopLeague;
    private OnModelBoundListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(10);
    private boolean showBotSpacer_Boolean = false;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private StringAttributeData totalCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData dataOwnership_StringAttributeData = new StringAttributeData();
    private StringAttributeData lineCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData liveCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData icon_StringAttributeData = new StringAttributeData();
    private View.OnClickListener clickItem_OnClickListener = null;
    private Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> clickAction_Function1 = null;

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

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PrematchLeagueModelModelBuilder clickAction(Function1 clickAction) {
        return clickAction((Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PrematchLeagueModelModelBuilder clickItem(final OnModelClickListener clickItem) {
        return clickItem((OnModelClickListener<PrematchLeagueModelModel_, PrematchLeagueModel>) clickItem);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PrematchLeagueModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PrematchLeagueModelModel_, PrematchLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PrematchLeagueModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PrematchLeagueModelModel_, PrematchLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PrematchLeagueModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ PrematchLeagueModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(7)) {
            throw new IllegalStateException("A value is required for setIcon");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setTotalCount");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setCallbackData");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setDataOwnership");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(6)) {
            throw new IllegalStateException("A value is required for setLiveCount");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            throw new IllegalStateException("A value is required for setLineCount");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PrematchLeagueModel buildView(ViewGroup parent) {
        PrematchLeagueModel prematchLeagueModel = new PrematchLeagueModel(parent.getContext());
        prematchLeagueModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return prematchLeagueModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PrematchLeagueModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PrematchLeagueModel object) {
        super.bind((PrematchLeagueModelModel_) object);
        object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        object.setTotalCount(this.totalCount_StringAttributeData.toString(object.getContext()));
        object.clickItem(this.clickItem_OnClickListener);
        object.setClickAction(this.clickAction_Function1);
        object.setCallbackData(this.callbackData_NavToEventsFragmentFromTopLeague);
        object.setDataOwnership(this.dataOwnership_StringAttributeData.toString(object.getContext()));
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setLiveCount(this.liveCount_StringAttributeData.toString(object.getContext()));
        object.setShowBotSpacer(this.showBotSpacer_Boolean);
        object.setLineCount(this.lineCount_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PrematchLeagueModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PrematchLeagueModelModel_)) {
            bind(object);
            return;
        }
        PrematchLeagueModelModel_ prematchLeagueModelModel_ = (PrematchLeagueModelModel_) previousModel;
        super.bind((PrematchLeagueModelModel_) object);
        StringAttributeData stringAttributeData = this.icon_StringAttributeData;
        if (stringAttributeData == null ? prematchLeagueModelModel_.icon_StringAttributeData != null : !stringAttributeData.equals(prematchLeagueModelModel_.icon_StringAttributeData)) {
            object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
        if (stringAttributeData2 == null ? prematchLeagueModelModel_.totalCount_StringAttributeData != null : !stringAttributeData2.equals(prematchLeagueModelModel_.totalCount_StringAttributeData)) {
            object.setTotalCount(this.totalCount_StringAttributeData.toString(object.getContext()));
        }
        View.OnClickListener onClickListener = this.clickItem_OnClickListener;
        if ((onClickListener == null) != (prematchLeagueModelModel_.clickItem_OnClickListener == null)) {
            object.clickItem(onClickListener);
        }
        Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> function1 = this.clickAction_Function1;
        if ((function1 == null) != (prematchLeagueModelModel_.clickAction_Function1 == null)) {
            object.setClickAction(function1);
        }
        SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague navToEventsFragmentFromTopLeague = this.callbackData_NavToEventsFragmentFromTopLeague;
        if (navToEventsFragmentFromTopLeague == null ? prematchLeagueModelModel_.callbackData_NavToEventsFragmentFromTopLeague != null : !navToEventsFragmentFromTopLeague.equals(prematchLeagueModelModel_.callbackData_NavToEventsFragmentFromTopLeague)) {
            object.setCallbackData(this.callbackData_NavToEventsFragmentFromTopLeague);
        }
        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
        if (stringAttributeData3 == null ? prematchLeagueModelModel_.dataOwnership_StringAttributeData != null : !stringAttributeData3.equals(prematchLeagueModelModel_.dataOwnership_StringAttributeData)) {
            object.setDataOwnership(this.dataOwnership_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData4 = this.title_StringAttributeData;
        if (stringAttributeData4 == null ? prematchLeagueModelModel_.title_StringAttributeData != null : !stringAttributeData4.equals(prematchLeagueModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
        if (stringAttributeData5 == null ? prematchLeagueModelModel_.liveCount_StringAttributeData != null : !stringAttributeData5.equals(prematchLeagueModelModel_.liveCount_StringAttributeData)) {
            object.setLiveCount(this.liveCount_StringAttributeData.toString(object.getContext()));
        }
        boolean z = this.showBotSpacer_Boolean;
        if (z != prematchLeagueModelModel_.showBotSpacer_Boolean) {
            object.setShowBotSpacer(z);
        }
        StringAttributeData stringAttributeData6 = this.lineCount_StringAttributeData;
        StringAttributeData stringAttributeData7 = prematchLeagueModelModel_.lineCount_StringAttributeData;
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
    public void handlePostBind(final PrematchLeagueModel object, int position) {
        OnModelBoundListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ onBind(OnModelBoundListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PrematchLeagueModel object) {
        super.unbind((PrematchLeagueModelModel_) object);
        OnModelUnboundListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clickItem(null);
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ onUnbind(OnModelUnboundListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PrematchLeagueModel object) {
        OnModelVisibilityStateChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PrematchLeagueModel object) {
        OnModelVisibilityChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PrematchLeagueModelModel_, PrematchLeagueModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ callbackData(SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague callbackData) {
        if (callbackData == null) {
            throw new IllegalArgumentException("callbackData cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.callbackData_NavToEventsFragmentFromTopLeague = callbackData;
        return this;
    }

    public SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague callbackData() {
        return this.callbackData_NavToEventsFragmentFromTopLeague;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ showBotSpacer(boolean showBotSpacer) {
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

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getTotalCount(Context context) {
        return this.totalCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ totalCount(CharSequence totalCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        if (totalCount == null) {
            throw new IllegalArgumentException("totalCount cannot be null");
        }
        this.totalCount_StringAttributeData.setValue(totalCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ totalCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.totalCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ totalCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.totalCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ totalCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.totalCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getDataOwnership(Context context) {
        return this.dataOwnership_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ dataOwnership(CharSequence dataOwnership) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (dataOwnership == null) {
            throw new IllegalArgumentException("dataOwnership cannot be null");
        }
        this.dataOwnership_StringAttributeData.setValue(dataOwnership);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ dataOwnership(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.dataOwnership_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ dataOwnership(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.dataOwnership_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ dataOwnershipQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.dataOwnership_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getLineCount(Context context) {
        return this.lineCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ lineCount(CharSequence lineCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        if (lineCount == null) {
            throw new IllegalArgumentException("lineCount cannot be null");
        }
        this.lineCount_StringAttributeData.setValue(lineCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ lineCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.lineCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ lineCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.lineCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ lineCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.lineCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getLiveCount(Context context) {
        return this.liveCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ liveCount(CharSequence liveCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        if (liveCount == null) {
            throw new IllegalArgumentException("liveCount cannot be null");
        }
        this.liveCount_StringAttributeData.setValue(liveCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ liveCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.liveCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ liveCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.liveCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ liveCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.liveCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getIcon(Context context) {
        return this.icon_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ icon(CharSequence icon) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        if (icon == null) {
            throw new IllegalArgumentException("icon cannot be null");
        }
        this.icon_StringAttributeData.setValue(icon);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ icon(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.icon_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ icon(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.icon_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ iconQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.icon_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ clickItem(final OnModelClickListener<PrematchLeagueModelModel_, PrematchLeagueModel> clickItem) {
        onMutation();
        if (clickItem == null) {
            this.clickItem_OnClickListener = null;
        } else {
            this.clickItem_OnClickListener = new WrappedEpoxyModelClickListener(clickItem);
        }
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ clickItem(View.OnClickListener clickItem) {
        onMutation();
        this.clickItem_OnClickListener = clickItem;
        return this;
    }

    public View.OnClickListener clickItem() {
        return this.clickItem_OnClickListener;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    public PrematchLeagueModelModel_ clickAction(Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> clickAction) {
        onMutation();
        this.clickAction_Function1 = clickAction;
        return this;
    }

    public Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> clickAction() {
        return this.clickAction_Function1;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: id */
    public PrematchLeagueModelModel_ mo7017id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: id */
    public PrematchLeagueModelModel_ mo7022id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: id */
    public PrematchLeagueModelModel_ mo7018id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: id */
    public PrematchLeagueModelModel_ mo7019id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: id */
    public PrematchLeagueModelModel_ mo7021id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: id */
    public PrematchLeagueModelModel_ mo7020id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PrematchLeagueModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PrematchLeagueModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PrematchLeagueModelModel_ mo7023spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PrematchLeagueModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PrematchLeagueModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PrematchLeagueModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PrematchLeagueModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.callbackData_NavToEventsFragmentFromTopLeague = null;
        this.showBotSpacer_Boolean = false;
        this.title_StringAttributeData = new StringAttributeData();
        this.totalCount_StringAttributeData = new StringAttributeData();
        this.dataOwnership_StringAttributeData = new StringAttributeData();
        this.lineCount_StringAttributeData = new StringAttributeData();
        this.liveCount_StringAttributeData = new StringAttributeData();
        this.icon_StringAttributeData = new StringAttributeData();
        this.clickItem_OnClickListener = null;
        this.clickAction_Function1 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof PrematchLeagueModelModel_) && super.equals(o)) {
            PrematchLeagueModelModel_ prematchLeagueModelModel_ = (PrematchLeagueModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (prematchLeagueModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (prematchLeagueModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (prematchLeagueModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (prematchLeagueModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague navToEventsFragmentFromTopLeague = this.callbackData_NavToEventsFragmentFromTopLeague;
            if (navToEventsFragmentFromTopLeague == null ? prematchLeagueModelModel_.callbackData_NavToEventsFragmentFromTopLeague == null : navToEventsFragmentFromTopLeague.equals(prematchLeagueModelModel_.callbackData_NavToEventsFragmentFromTopLeague)) {
                if (this.showBotSpacer_Boolean != prematchLeagueModelModel_.showBotSpacer_Boolean) {
                    return false;
                }
                StringAttributeData stringAttributeData = this.title_StringAttributeData;
                if (stringAttributeData == null ? prematchLeagueModelModel_.title_StringAttributeData == null : stringAttributeData.equals(prematchLeagueModelModel_.title_StringAttributeData)) {
                    StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
                    if (stringAttributeData2 == null ? prematchLeagueModelModel_.totalCount_StringAttributeData == null : stringAttributeData2.equals(prematchLeagueModelModel_.totalCount_StringAttributeData)) {
                        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
                        if (stringAttributeData3 == null ? prematchLeagueModelModel_.dataOwnership_StringAttributeData == null : stringAttributeData3.equals(prematchLeagueModelModel_.dataOwnership_StringAttributeData)) {
                            StringAttributeData stringAttributeData4 = this.lineCount_StringAttributeData;
                            if (stringAttributeData4 == null ? prematchLeagueModelModel_.lineCount_StringAttributeData == null : stringAttributeData4.equals(prematchLeagueModelModel_.lineCount_StringAttributeData)) {
                                StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
                                if (stringAttributeData5 == null ? prematchLeagueModelModel_.liveCount_StringAttributeData == null : stringAttributeData5.equals(prematchLeagueModelModel_.liveCount_StringAttributeData)) {
                                    StringAttributeData stringAttributeData6 = this.icon_StringAttributeData;
                                    if (stringAttributeData6 == null ? prematchLeagueModelModel_.icon_StringAttributeData == null : stringAttributeData6.equals(prematchLeagueModelModel_.icon_StringAttributeData)) {
                                        if ((this.clickItem_OnClickListener == null) != (prematchLeagueModelModel_.clickItem_OnClickListener == null)) {
                                            return false;
                                        }
                                        return (this.clickAction_Function1 == null) == (prematchLeagueModelModel_.clickAction_Function1 == null);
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
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague navToEventsFragmentFromTopLeague = this.callbackData_NavToEventsFragmentFromTopLeague;
        int hashCode2 = (((hashCode + (navToEventsFragmentFromTopLeague != null ? navToEventsFragmentFromTopLeague.hashCode() : 0)) * 31) + (this.showBotSpacer_Boolean ? 1 : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        int hashCode3 = (hashCode2 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
        int hashCode4 = (hashCode3 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
        int hashCode5 = (hashCode4 + (stringAttributeData3 != null ? stringAttributeData3.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData4 = this.lineCount_StringAttributeData;
        int hashCode6 = (hashCode5 + (stringAttributeData4 != null ? stringAttributeData4.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
        int hashCode7 = (hashCode6 + (stringAttributeData5 != null ? stringAttributeData5.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData6 = this.icon_StringAttributeData;
        return ((((hashCode7 + (stringAttributeData6 != null ? stringAttributeData6.hashCode() : 0)) * 31) + (this.clickItem_OnClickListener != null ? 1 : 0)) * 31) + (this.clickAction_Function1 == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PrematchLeagueModelModel_{callbackData_NavToEventsFragmentFromTopLeague=" + this.callbackData_NavToEventsFragmentFromTopLeague + ", showBotSpacer_Boolean=" + this.showBotSpacer_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", totalCount_StringAttributeData=" + this.totalCount_StringAttributeData + ", dataOwnership_StringAttributeData=" + this.dataOwnership_StringAttributeData + ", lineCount_StringAttributeData=" + this.lineCount_StringAttributeData + ", liveCount_StringAttributeData=" + this.liveCount_StringAttributeData + ", icon_StringAttributeData=" + this.icon_StringAttributeData + ", clickItem_OnClickListener=" + this.clickItem_OnClickListener + "}" + super.toString();
    }
}
