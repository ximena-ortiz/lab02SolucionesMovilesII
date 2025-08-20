package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import java.util.BitSet;
/* loaded from: classes5.dex */
public class LeagueViewItemModel_ extends EpoxyModel<LeagueViewItem> implements GeneratedModel<LeagueViewItem>, LeagueViewItemModelBuilder {
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(1);
    private OnModelBoundListener<LeagueViewItemModel_, LeagueViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LeagueViewItemModel_, LeagueViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LeagueViewItemModel_, LeagueViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LeagueViewItemModel_, LeagueViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private EventListPresentationData.LeagueStaticData staticData_LeagueStaticData;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public /* bridge */ /* synthetic */ LeagueViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LeagueViewItemModel_, LeagueViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public /* bridge */ /* synthetic */ LeagueViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LeagueViewItemModel_, LeagueViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public /* bridge */ /* synthetic */ LeagueViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LeagueViewItemModel_, LeagueViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public /* bridge */ /* synthetic */ LeagueViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LeagueViewItemModel_, LeagueViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setStaticData");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LeagueViewItem buildView(ViewGroup parent) {
        LeagueViewItem leagueViewItem = new LeagueViewItem(parent.getContext());
        leagueViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return leagueViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LeagueViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LeagueViewItem object) {
        super.bind((LeagueViewItemModel_) object);
        object.setStaticData(this.staticData_LeagueStaticData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LeagueViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LeagueViewItemModel_)) {
            bind(object);
            return;
        }
        super.bind((LeagueViewItemModel_) object);
        EventListPresentationData.LeagueStaticData leagueStaticData = this.staticData_LeagueStaticData;
        EventListPresentationData.LeagueStaticData leagueStaticData2 = ((LeagueViewItemModel_) previousModel).staticData_LeagueStaticData;
        if (leagueStaticData != null) {
            if (leagueStaticData.equals(leagueStaticData2)) {
                return;
            }
        } else if (leagueStaticData2 == null) {
            return;
        }
        object.setStaticData(this.staticData_LeagueStaticData);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LeagueViewItem object, int position) {
        OnModelBoundListener<LeagueViewItemModel_, LeagueViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public LeagueViewItemModel_ onBind(OnModelBoundListener<LeagueViewItemModel_, LeagueViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LeagueViewItem object) {
        super.unbind((LeagueViewItemModel_) object);
        OnModelUnboundListener<LeagueViewItemModel_, LeagueViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public LeagueViewItemModel_ onUnbind(OnModelUnboundListener<LeagueViewItemModel_, LeagueViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LeagueViewItem object) {
        OnModelVisibilityStateChangedListener<LeagueViewItemModel_, LeagueViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public LeagueViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LeagueViewItemModel_, LeagueViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LeagueViewItem object) {
        OnModelVisibilityChangedListener<LeagueViewItemModel_, LeagueViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public LeagueViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LeagueViewItemModel_, LeagueViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    public LeagueViewItemModel_ staticData(EventListPresentationData.LeagueStaticData staticData) {
        if (staticData == null) {
            throw new IllegalArgumentException("staticData cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.staticData_LeagueStaticData = staticData;
        return this;
    }

    public EventListPresentationData.LeagueStaticData staticData() {
        return this.staticData_LeagueStaticData;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: id */
    public LeagueViewItemModel_ mo6748id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: id */
    public LeagueViewItemModel_ mo6753id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: id */
    public LeagueViewItemModel_ mo6749id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: id */
    public LeagueViewItemModel_ mo6750id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: id */
    public LeagueViewItemModel_ mo6752id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: id */
    public LeagueViewItemModel_ mo6751id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.LeagueViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public LeagueViewItemModel_ mo6754spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.staticData_LeagueStaticData = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof LeagueViewItemModel_) && super.equals(o)) {
            LeagueViewItemModel_ leagueViewItemModel_ = (LeagueViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (leagueViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (leagueViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (leagueViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (leagueViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            EventListPresentationData.LeagueStaticData leagueStaticData = this.staticData_LeagueStaticData;
            EventListPresentationData.LeagueStaticData leagueStaticData2 = leagueViewItemModel_.staticData_LeagueStaticData;
            return leagueStaticData == null ? leagueStaticData2 == null : leagueStaticData.equals(leagueStaticData2);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        EventListPresentationData.LeagueStaticData leagueStaticData = this.staticData_LeagueStaticData;
        return hashCode + (leagueStaticData != null ? leagueStaticData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LeagueViewItemModel_{staticData_LeagueStaticData=" + this.staticData_LeagueStaticData + "}" + super.toString();
    }
}
