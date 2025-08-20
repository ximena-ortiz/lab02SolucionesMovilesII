package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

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
import com.softlabs.bet20.architecture.features.lobby.presentation.LobbyViewModel;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
/* loaded from: classes6.dex */
public class LobbyLeagueModelModel_ extends EpoxyModel<LobbyLeagueModel> implements GeneratedModel<LobbyLeagueModel>, LobbyLeagueModelModelBuilder {
    private LobbyViewModel.Navigation.NavToEventsFragment callbackData_NavToEventsFragment;
    private OnModelBoundListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(10);
    private boolean showBotSpacer_Boolean = false;
    private StringAttributeData title_StringAttributeData = new StringAttributeData();
    private StringAttributeData totalCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData dataOwnership_StringAttributeData = new StringAttributeData();
    private StringAttributeData lineCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData liveCount_StringAttributeData = new StringAttributeData();
    private StringAttributeData icon_StringAttributeData = new StringAttributeData();
    private View.OnClickListener clickItem_OnClickListener = null;
    private Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> clickAction_Function1 = null;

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

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ LobbyLeagueModelModelBuilder clickAction(Function1 clickAction) {
        return clickAction((Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ LobbyLeagueModelModelBuilder clickItem(final OnModelClickListener clickItem) {
        return clickItem((OnModelClickListener<LobbyLeagueModelModel_, LobbyLeagueModel>) clickItem);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ LobbyLeagueModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LobbyLeagueModelModel_, LobbyLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ LobbyLeagueModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LobbyLeagueModelModel_, LobbyLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ LobbyLeagueModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public /* bridge */ /* synthetic */ LobbyLeagueModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel>) listener);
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
    public LobbyLeagueModel buildView(ViewGroup parent) {
        LobbyLeagueModel lobbyLeagueModel = new LobbyLeagueModel(parent.getContext());
        lobbyLeagueModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return lobbyLeagueModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LobbyLeagueModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LobbyLeagueModel object) {
        super.bind((LobbyLeagueModelModel_) object);
        object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        object.setTotalCount(this.totalCount_StringAttributeData.toString(object.getContext()));
        object.clickItem(this.clickItem_OnClickListener);
        object.setClickAction(this.clickAction_Function1);
        object.setCallbackData(this.callbackData_NavToEventsFragment);
        object.setDataOwnership(this.dataOwnership_StringAttributeData.toString(object.getContext()));
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setLiveCount(this.liveCount_StringAttributeData.toString(object.getContext()));
        object.setShowBotSpacer(this.showBotSpacer_Boolean);
        object.setLineCount(this.lineCount_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LobbyLeagueModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LobbyLeagueModelModel_)) {
            bind(object);
            return;
        }
        LobbyLeagueModelModel_ lobbyLeagueModelModel_ = (LobbyLeagueModelModel_) previousModel;
        super.bind((LobbyLeagueModelModel_) object);
        StringAttributeData stringAttributeData = this.icon_StringAttributeData;
        if (stringAttributeData == null ? lobbyLeagueModelModel_.icon_StringAttributeData != null : !stringAttributeData.equals(lobbyLeagueModelModel_.icon_StringAttributeData)) {
            object.setIcon(this.icon_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
        if (stringAttributeData2 == null ? lobbyLeagueModelModel_.totalCount_StringAttributeData != null : !stringAttributeData2.equals(lobbyLeagueModelModel_.totalCount_StringAttributeData)) {
            object.setTotalCount(this.totalCount_StringAttributeData.toString(object.getContext()));
        }
        View.OnClickListener onClickListener = this.clickItem_OnClickListener;
        if ((onClickListener == null) != (lobbyLeagueModelModel_.clickItem_OnClickListener == null)) {
            object.clickItem(onClickListener);
        }
        Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> function1 = this.clickAction_Function1;
        if ((function1 == null) != (lobbyLeagueModelModel_.clickAction_Function1 == null)) {
            object.setClickAction(function1);
        }
        LobbyViewModel.Navigation.NavToEventsFragment navToEventsFragment = this.callbackData_NavToEventsFragment;
        if (navToEventsFragment == null ? lobbyLeagueModelModel_.callbackData_NavToEventsFragment != null : !navToEventsFragment.equals(lobbyLeagueModelModel_.callbackData_NavToEventsFragment)) {
            object.setCallbackData(this.callbackData_NavToEventsFragment);
        }
        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
        if (stringAttributeData3 == null ? lobbyLeagueModelModel_.dataOwnership_StringAttributeData != null : !stringAttributeData3.equals(lobbyLeagueModelModel_.dataOwnership_StringAttributeData)) {
            object.setDataOwnership(this.dataOwnership_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData4 = this.title_StringAttributeData;
        if (stringAttributeData4 == null ? lobbyLeagueModelModel_.title_StringAttributeData != null : !stringAttributeData4.equals(lobbyLeagueModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
        if (stringAttributeData5 == null ? lobbyLeagueModelModel_.liveCount_StringAttributeData != null : !stringAttributeData5.equals(lobbyLeagueModelModel_.liveCount_StringAttributeData)) {
            object.setLiveCount(this.liveCount_StringAttributeData.toString(object.getContext()));
        }
        boolean z = this.showBotSpacer_Boolean;
        if (z != lobbyLeagueModelModel_.showBotSpacer_Boolean) {
            object.setShowBotSpacer(z);
        }
        StringAttributeData stringAttributeData6 = this.lineCount_StringAttributeData;
        StringAttributeData stringAttributeData7 = lobbyLeagueModelModel_.lineCount_StringAttributeData;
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
    public void handlePostBind(final LobbyLeagueModel object, int position) {
        OnModelBoundListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ onBind(OnModelBoundListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LobbyLeagueModel object) {
        super.unbind((LobbyLeagueModelModel_) object);
        OnModelUnboundListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clickItem(null);
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ onUnbind(OnModelUnboundListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LobbyLeagueModel object) {
        OnModelVisibilityStateChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LobbyLeagueModel object) {
        OnModelVisibilityChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LobbyLeagueModelModel_, LobbyLeagueModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ callbackData(LobbyViewModel.Navigation.NavToEventsFragment callbackData) {
        if (callbackData == null) {
            throw new IllegalArgumentException("callbackData cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.callbackData_NavToEventsFragment = callbackData;
        return this;
    }

    public LobbyViewModel.Navigation.NavToEventsFragment callbackData() {
        return this.callbackData_NavToEventsFragment;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ showBotSpacer(boolean showBotSpacer) {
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

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getTotalCount(Context context) {
        return this.totalCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ totalCount(CharSequence totalCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        if (totalCount == null) {
            throw new IllegalArgumentException("totalCount cannot be null");
        }
        this.totalCount_StringAttributeData.setValue(totalCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ totalCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.totalCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ totalCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.totalCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ totalCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.totalCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getDataOwnership(Context context) {
        return this.dataOwnership_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ dataOwnership(CharSequence dataOwnership) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        if (dataOwnership == null) {
            throw new IllegalArgumentException("dataOwnership cannot be null");
        }
        this.dataOwnership_StringAttributeData.setValue(dataOwnership);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ dataOwnership(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.dataOwnership_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ dataOwnership(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.dataOwnership_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ dataOwnershipQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.dataOwnership_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getLineCount(Context context) {
        return this.lineCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ lineCount(CharSequence lineCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        if (lineCount == null) {
            throw new IllegalArgumentException("lineCount cannot be null");
        }
        this.lineCount_StringAttributeData.setValue(lineCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ lineCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.lineCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ lineCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.lineCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ lineCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.lineCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getLiveCount(Context context) {
        return this.liveCount_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ liveCount(CharSequence liveCount) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        if (liveCount == null) {
            throw new IllegalArgumentException("liveCount cannot be null");
        }
        this.liveCount_StringAttributeData.setValue(liveCount);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ liveCount(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.liveCount_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ liveCount(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.liveCount_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ liveCountQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.liveCount_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getIcon(Context context) {
        return this.icon_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ icon(CharSequence icon) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        if (icon == null) {
            throw new IllegalArgumentException("icon cannot be null");
        }
        this.icon_StringAttributeData.setValue(icon);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ icon(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.icon_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ icon(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.icon_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ iconQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(7);
        this.icon_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ clickItem(final OnModelClickListener<LobbyLeagueModelModel_, LobbyLeagueModel> clickItem) {
        onMutation();
        if (clickItem == null) {
            this.clickItem_OnClickListener = null;
        } else {
            this.clickItem_OnClickListener = new WrappedEpoxyModelClickListener(clickItem);
        }
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ clickItem(View.OnClickListener clickItem) {
        onMutation();
        this.clickItem_OnClickListener = clickItem;
        return this;
    }

    public View.OnClickListener clickItem() {
        return this.clickItem_OnClickListener;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    public LobbyLeagueModelModel_ clickAction(Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> clickAction) {
        onMutation();
        this.clickAction_Function1 = clickAction;
        return this;
    }

    public Function1<? super LobbyViewModel.Navigation.NavToEventsFragment, Unit> clickAction() {
        return this.clickAction_Function1;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: id */
    public LobbyLeagueModelModel_ mo6892id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: id */
    public LobbyLeagueModelModel_ mo6897id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: id */
    public LobbyLeagueModelModel_ mo6893id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: id */
    public LobbyLeagueModelModel_ mo6894id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: id */
    public LobbyLeagueModelModel_ mo6896id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: id */
    public LobbyLeagueModelModel_ mo6895id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyLeagueModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyLeagueModelModelBuilder
    /* renamed from: spanSizeOverride */
    public LobbyLeagueModelModel_ mo6898spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyLeagueModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyLeagueModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyLeagueModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyLeagueModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.callbackData_NavToEventsFragment = null;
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
        if ((o instanceof LobbyLeagueModelModel_) && super.equals(o)) {
            LobbyLeagueModelModel_ lobbyLeagueModelModel_ = (LobbyLeagueModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (lobbyLeagueModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (lobbyLeagueModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (lobbyLeagueModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (lobbyLeagueModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            LobbyViewModel.Navigation.NavToEventsFragment navToEventsFragment = this.callbackData_NavToEventsFragment;
            if (navToEventsFragment == null ? lobbyLeagueModelModel_.callbackData_NavToEventsFragment == null : navToEventsFragment.equals(lobbyLeagueModelModel_.callbackData_NavToEventsFragment)) {
                if (this.showBotSpacer_Boolean != lobbyLeagueModelModel_.showBotSpacer_Boolean) {
                    return false;
                }
                StringAttributeData stringAttributeData = this.title_StringAttributeData;
                if (stringAttributeData == null ? lobbyLeagueModelModel_.title_StringAttributeData == null : stringAttributeData.equals(lobbyLeagueModelModel_.title_StringAttributeData)) {
                    StringAttributeData stringAttributeData2 = this.totalCount_StringAttributeData;
                    if (stringAttributeData2 == null ? lobbyLeagueModelModel_.totalCount_StringAttributeData == null : stringAttributeData2.equals(lobbyLeagueModelModel_.totalCount_StringAttributeData)) {
                        StringAttributeData stringAttributeData3 = this.dataOwnership_StringAttributeData;
                        if (stringAttributeData3 == null ? lobbyLeagueModelModel_.dataOwnership_StringAttributeData == null : stringAttributeData3.equals(lobbyLeagueModelModel_.dataOwnership_StringAttributeData)) {
                            StringAttributeData stringAttributeData4 = this.lineCount_StringAttributeData;
                            if (stringAttributeData4 == null ? lobbyLeagueModelModel_.lineCount_StringAttributeData == null : stringAttributeData4.equals(lobbyLeagueModelModel_.lineCount_StringAttributeData)) {
                                StringAttributeData stringAttributeData5 = this.liveCount_StringAttributeData;
                                if (stringAttributeData5 == null ? lobbyLeagueModelModel_.liveCount_StringAttributeData == null : stringAttributeData5.equals(lobbyLeagueModelModel_.liveCount_StringAttributeData)) {
                                    StringAttributeData stringAttributeData6 = this.icon_StringAttributeData;
                                    if (stringAttributeData6 == null ? lobbyLeagueModelModel_.icon_StringAttributeData == null : stringAttributeData6.equals(lobbyLeagueModelModel_.icon_StringAttributeData)) {
                                        if ((this.clickItem_OnClickListener == null) != (lobbyLeagueModelModel_.clickItem_OnClickListener == null)) {
                                            return false;
                                        }
                                        return (this.clickAction_Function1 == null) == (lobbyLeagueModelModel_.clickAction_Function1 == null);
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
        LobbyViewModel.Navigation.NavToEventsFragment navToEventsFragment = this.callbackData_NavToEventsFragment;
        int hashCode2 = (((hashCode + (navToEventsFragment != null ? navToEventsFragment.hashCode() : 0)) * 31) + (this.showBotSpacer_Boolean ? 1 : 0)) * 31;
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
        return "LobbyLeagueModelModel_{callbackData_NavToEventsFragment=" + this.callbackData_NavToEventsFragment + ", showBotSpacer_Boolean=" + this.showBotSpacer_Boolean + ", title_StringAttributeData=" + this.title_StringAttributeData + ", totalCount_StringAttributeData=" + this.totalCount_StringAttributeData + ", dataOwnership_StringAttributeData=" + this.dataOwnership_StringAttributeData + ", lineCount_StringAttributeData=" + this.lineCount_StringAttributeData + ", liveCount_StringAttributeData=" + this.liveCount_StringAttributeData + ", icon_StringAttributeData=" + this.icon_StringAttributeData + ", clickItem_OnClickListener=" + this.clickItem_OnClickListener + "}" + super.toString();
    }
}
