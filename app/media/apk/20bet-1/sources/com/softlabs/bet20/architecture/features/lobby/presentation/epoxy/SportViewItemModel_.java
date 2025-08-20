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
public class SportViewItemModel_ extends EpoxyModel<SportViewItem> implements GeneratedModel<SportViewItem>, SportViewItemModelBuilder {
    private OnModelBoundListener<SportViewItemModel_, SportViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<SportViewItemModel_, SportViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<SportViewItemModel_, SportViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<SportViewItemModel_, SportViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private NumberOfSports sportData_NumberOfSports = null;
    private Function0<Unit> sportClickAction_Function0 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public /* bridge */ /* synthetic */ SportViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<SportViewItemModel_, SportViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public /* bridge */ /* synthetic */ SportViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<SportViewItemModel_, SportViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public /* bridge */ /* synthetic */ SportViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<SportViewItemModel_, SportViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public /* bridge */ /* synthetic */ SportViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<SportViewItemModel_, SportViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public /* bridge */ /* synthetic */ SportViewItemModelBuilder sportClickAction(Function0 sportClickAction) {
        return sportClickAction((Function0<Unit>) sportClickAction);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public SportViewItem buildView(ViewGroup parent) {
        SportViewItem sportViewItem = new SportViewItem(parent.getContext());
        sportViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return sportViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final SportViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SportViewItem object) {
        super.bind((SportViewItemModel_) object);
        object.setSportClickAction(this.sportClickAction_Function0);
        object.setSportData(this.sportData_NumberOfSports);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SportViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof SportViewItemModel_)) {
            bind(object);
            return;
        }
        SportViewItemModel_ sportViewItemModel_ = (SportViewItemModel_) previousModel;
        super.bind((SportViewItemModel_) object);
        Function0<Unit> function0 = this.sportClickAction_Function0;
        if (function0 == null ? sportViewItemModel_.sportClickAction_Function0 != null : !function0.equals(sportViewItemModel_.sportClickAction_Function0)) {
            object.setSportClickAction(this.sportClickAction_Function0);
        }
        NumberOfSports numberOfSports = this.sportData_NumberOfSports;
        NumberOfSports numberOfSports2 = sportViewItemModel_.sportData_NumberOfSports;
        if (numberOfSports != null) {
            if (numberOfSports.equals(numberOfSports2)) {
                return;
            }
        } else if (numberOfSports2 == null) {
            return;
        }
        object.setSportData(this.sportData_NumberOfSports);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final SportViewItem object, int position) {
        OnModelBoundListener<SportViewItemModel_, SportViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public SportViewItemModel_ onBind(OnModelBoundListener<SportViewItemModel_, SportViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(SportViewItem object) {
        super.unbind((SportViewItemModel_) object);
        OnModelUnboundListener<SportViewItemModel_, SportViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setSportClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public SportViewItemModel_ onUnbind(OnModelUnboundListener<SportViewItemModel_, SportViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final SportViewItem object) {
        OnModelVisibilityStateChangedListener<SportViewItemModel_, SportViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public SportViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SportViewItemModel_, SportViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final SportViewItem object) {
        OnModelVisibilityChangedListener<SportViewItemModel_, SportViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public SportViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<SportViewItemModel_, SportViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public SportViewItemModel_ sportData(NumberOfSports sportData) {
        onMutation();
        this.sportData_NumberOfSports = sportData;
        return this;
    }

    public NumberOfSports sportData() {
        return this.sportData_NumberOfSports;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    public SportViewItemModel_ sportClickAction(Function0<Unit> sportClickAction) {
        onMutation();
        this.sportClickAction_Function0 = sportClickAction;
        return this;
    }

    public Function0<Unit> sportClickAction() {
        return this.sportClickAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: id */
    public SportViewItemModel_ mo6913id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: id */
    public SportViewItemModel_ mo6918id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: id */
    public SportViewItemModel_ mo6914id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: id */
    public SportViewItemModel_ mo6915id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: id */
    public SportViewItemModel_ mo6917id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: id */
    public SportViewItemModel_ mo6916id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public SportViewItemModel_ mo6919spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SportViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.sportData_NumberOfSports = null;
        this.sportClickAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof SportViewItemModel_) && super.equals(o)) {
            SportViewItemModel_ sportViewItemModel_ = (SportViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (sportViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (sportViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (sportViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (sportViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            NumberOfSports numberOfSports = this.sportData_NumberOfSports;
            if (numberOfSports == null ? sportViewItemModel_.sportData_NumberOfSports == null : numberOfSports.equals(sportViewItemModel_.sportData_NumberOfSports)) {
                Function0<Unit> function0 = this.sportClickAction_Function0;
                Function0<Unit> function02 = sportViewItemModel_.sportClickAction_Function0;
                return function0 == null ? function02 == null : function0.equals(function02);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        NumberOfSports numberOfSports = this.sportData_NumberOfSports;
        int hashCode2 = (hashCode + (numberOfSports != null ? numberOfSports.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.sportClickAction_Function0;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "SportViewItemModel_{sportData_NumberOfSports=" + this.sportData_NumberOfSports + "}" + super.toString();
    }
}
