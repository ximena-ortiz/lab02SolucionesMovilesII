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
import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes6.dex */
public class LiveViewItemModel_ extends EpoxyModel<LiveViewItem> implements GeneratedModel<LiveViewItem>, LiveViewItemModelBuilder {
    private OnModelBoundListener<LiveViewItemModel_, LiveViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LiveViewItemModel_, LiveViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LiveViewItemModel_, LiveViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LiveViewItemModel_, LiveViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private NumberOfSports liveData_NumberOfSports = null;
    private Function0<Unit> liveClickAction_Function0 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public /* bridge */ /* synthetic */ LiveViewItemModelBuilder liveClickAction(Function0 liveClickAction) {
        return liveClickAction((Function0<Unit>) liveClickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public /* bridge */ /* synthetic */ LiveViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LiveViewItemModel_, LiveViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public /* bridge */ /* synthetic */ LiveViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LiveViewItemModel_, LiveViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public /* bridge */ /* synthetic */ LiveViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LiveViewItemModel_, LiveViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public /* bridge */ /* synthetic */ LiveViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LiveViewItemModel_, LiveViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LiveViewItem buildView(ViewGroup parent) {
        LiveViewItem liveViewItem = new LiveViewItem(parent.getContext());
        liveViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return liveViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LiveViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LiveViewItem object) {
        super.bind((LiveViewItemModel_) object);
        object.setLiveData(this.liveData_NumberOfSports);
        object.setLiveClickAction(this.liveClickAction_Function0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LiveViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LiveViewItemModel_)) {
            bind(object);
            return;
        }
        LiveViewItemModel_ liveViewItemModel_ = (LiveViewItemModel_) previousModel;
        super.bind((LiveViewItemModel_) object);
        NumberOfSports numberOfSports = this.liveData_NumberOfSports;
        if (numberOfSports == null ? liveViewItemModel_.liveData_NumberOfSports != null : !numberOfSports.equals(liveViewItemModel_.liveData_NumberOfSports)) {
            object.setLiveData(this.liveData_NumberOfSports);
        }
        Function0<Unit> function0 = this.liveClickAction_Function0;
        Function0<Unit> function02 = liveViewItemModel_.liveClickAction_Function0;
        if (function0 != null) {
            if (function0.equals(function02)) {
                return;
            }
        } else if (function02 == null) {
            return;
        }
        object.setLiveClickAction(this.liveClickAction_Function0);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LiveViewItem object, int position) {
        OnModelBoundListener<LiveViewItemModel_, LiveViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public LiveViewItemModel_ onBind(OnModelBoundListener<LiveViewItemModel_, LiveViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LiveViewItem object) {
        super.unbind((LiveViewItemModel_) object);
        OnModelUnboundListener<LiveViewItemModel_, LiveViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setLiveClickAction(null);
        object.clear();
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public LiveViewItemModel_ onUnbind(OnModelUnboundListener<LiveViewItemModel_, LiveViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LiveViewItem object) {
        OnModelVisibilityStateChangedListener<LiveViewItemModel_, LiveViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public LiveViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LiveViewItemModel_, LiveViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LiveViewItem object) {
        OnModelVisibilityChangedListener<LiveViewItemModel_, LiveViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public LiveViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LiveViewItemModel_, LiveViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public LiveViewItemModel_ liveData(NumberOfSports liveData) {
        onMutation();
        this.liveData_NumberOfSports = liveData;
        return this;
    }

    public NumberOfSports liveData() {
        return this.liveData_NumberOfSports;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    public LiveViewItemModel_ liveClickAction(Function0<Unit> liveClickAction) {
        onMutation();
        this.liveClickAction_Function0 = liveClickAction;
        return this;
    }

    public Function0<Unit> liveClickAction() {
        return this.liveClickAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: id */
    public LiveViewItemModel_ mo6876id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: id */
    public LiveViewItemModel_ mo6881id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: id */
    public LiveViewItemModel_ mo6877id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: id */
    public LiveViewItemModel_ mo6878id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: id */
    public LiveViewItemModel_ mo6880id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: id */
    public LiveViewItemModel_ mo6879id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LiveViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.LiveViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public LiveViewItemModel_ mo6882spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LiveViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LiveViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LiveViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LiveViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.liveData_NumberOfSports = null;
        this.liveClickAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof LiveViewItemModel_) && super.equals(o)) {
            LiveViewItemModel_ liveViewItemModel_ = (LiveViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (liveViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (liveViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (liveViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (liveViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            NumberOfSports numberOfSports = this.liveData_NumberOfSports;
            if (numberOfSports == null ? liveViewItemModel_.liveData_NumberOfSports == null : numberOfSports.equals(liveViewItemModel_.liveData_NumberOfSports)) {
                Function0<Unit> function0 = this.liveClickAction_Function0;
                Function0<Unit> function02 = liveViewItemModel_.liveClickAction_Function0;
                return function0 == null ? function02 == null : function0.equals(function02);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        NumberOfSports numberOfSports = this.liveData_NumberOfSports;
        int hashCode2 = (hashCode + (numberOfSports != null ? numberOfSports.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.liveClickAction_Function0;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LiveViewItemModel_{liveData_NumberOfSports=" + this.liveData_NumberOfSports + "}" + super.toString();
    }
}
