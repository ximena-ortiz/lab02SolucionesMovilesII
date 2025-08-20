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
import com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemView;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes6.dex */
public class LobbyBannerItemViewModel_ extends EpoxyModel<LobbyBannerItemView> implements GeneratedModel<LobbyBannerItemView>, LobbyBannerItemViewModelBuilder {
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(2);
    private Function0<Unit> clickAction_Function0 = null;
    private LobbyBannerItemView.LobbyBannerData data_LobbyBannerData;
    private OnModelBoundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public /* bridge */ /* synthetic */ LobbyBannerItemViewModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public /* bridge */ /* synthetic */ LobbyBannerItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LobbyBannerItemViewModel_, LobbyBannerItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public /* bridge */ /* synthetic */ LobbyBannerItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LobbyBannerItemViewModel_, LobbyBannerItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public /* bridge */ /* synthetic */ LobbyBannerItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public /* bridge */ /* synthetic */ LobbyBannerItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setData");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LobbyBannerItemView buildView(ViewGroup parent) {
        LobbyBannerItemView lobbyBannerItemView = new LobbyBannerItemView(parent.getContext());
        lobbyBannerItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return lobbyBannerItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LobbyBannerItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LobbyBannerItemView object) {
        super.bind((LobbyBannerItemViewModel_) object);
        object.setClickAction(this.clickAction_Function0);
        object.setData(this.data_LobbyBannerData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LobbyBannerItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LobbyBannerItemViewModel_)) {
            bind(object);
            return;
        }
        LobbyBannerItemViewModel_ lobbyBannerItemViewModel_ = (LobbyBannerItemViewModel_) previousModel;
        super.bind((LobbyBannerItemViewModel_) object);
        Function0<Unit> function0 = this.clickAction_Function0;
        if (function0 == null ? lobbyBannerItemViewModel_.clickAction_Function0 != null : !function0.equals(lobbyBannerItemViewModel_.clickAction_Function0)) {
            object.setClickAction(this.clickAction_Function0);
        }
        LobbyBannerItemView.LobbyBannerData lobbyBannerData = this.data_LobbyBannerData;
        LobbyBannerItemView.LobbyBannerData lobbyBannerData2 = lobbyBannerItemViewModel_.data_LobbyBannerData;
        if (lobbyBannerData != null) {
            if (lobbyBannerData.equals(lobbyBannerData2)) {
                return;
            }
        } else if (lobbyBannerData2 == null) {
            return;
        }
        object.setData(this.data_LobbyBannerData);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LobbyBannerItemView object, int position) {
        OnModelBoundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public LobbyBannerItemViewModel_ onBind(OnModelBoundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LobbyBannerItemView object) {
        super.unbind((LobbyBannerItemViewModel_) object);
        OnModelUnboundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public LobbyBannerItemViewModel_ onUnbind(OnModelUnboundListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LobbyBannerItemView object) {
        OnModelVisibilityStateChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public LobbyBannerItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LobbyBannerItemView object) {
        OnModelVisibilityChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public LobbyBannerItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LobbyBannerItemViewModel_, LobbyBannerItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public LobbyBannerItemViewModel_ data(LobbyBannerItemView.LobbyBannerData data) {
        if (data == null) {
            throw new IllegalArgumentException("data cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.data_LobbyBannerData = data;
        return this;
    }

    public LobbyBannerItemView.LobbyBannerData data() {
        return this.data_LobbyBannerData;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    public LobbyBannerItemViewModel_ clickAction(Function0<Unit> clickAction) {
        onMutation();
        this.clickAction_Function0 = clickAction;
        return this;
    }

    public Function0<Unit> clickAction() {
        return this.clickAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: id */
    public LobbyBannerItemViewModel_ mo6884id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: id */
    public LobbyBannerItemViewModel_ mo6889id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: id */
    public LobbyBannerItemViewModel_ mo6885id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: id */
    public LobbyBannerItemViewModel_ mo6886id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: id */
    public LobbyBannerItemViewModel_ mo6888id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: id */
    public LobbyBannerItemViewModel_ mo6887id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyBannerItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LobbyBannerItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public LobbyBannerItemViewModel_ mo6890spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyBannerItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyBannerItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyBannerItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LobbyBannerItemView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.data_LobbyBannerData = null;
        this.clickAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof LobbyBannerItemViewModel_) && super.equals(o)) {
            LobbyBannerItemViewModel_ lobbyBannerItemViewModel_ = (LobbyBannerItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (lobbyBannerItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (lobbyBannerItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (lobbyBannerItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (lobbyBannerItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            LobbyBannerItemView.LobbyBannerData lobbyBannerData = this.data_LobbyBannerData;
            if (lobbyBannerData == null ? lobbyBannerItemViewModel_.data_LobbyBannerData == null : lobbyBannerData.equals(lobbyBannerItemViewModel_.data_LobbyBannerData)) {
                Function0<Unit> function0 = this.clickAction_Function0;
                Function0<Unit> function02 = lobbyBannerItemViewModel_.clickAction_Function0;
                return function0 == null ? function02 == null : function0.equals(function02);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        LobbyBannerItemView.LobbyBannerData lobbyBannerData = this.data_LobbyBannerData;
        int hashCode2 = (hashCode + (lobbyBannerData != null ? lobbyBannerData.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LobbyBannerItemViewModel_{data_LobbyBannerData=" + this.data_LobbyBannerData + "}" + super.toString();
    }
}
