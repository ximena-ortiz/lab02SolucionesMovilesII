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
import java.util.BitSet;
import java.util.List;
/* loaded from: classes5.dex */
public class EventListCarouselModel_ extends EpoxyModel<EventListCarousel> implements GeneratedModel<EventListCarousel>, EventListCarouselModelBuilder {
    private List<? extends EpoxyModel<?>> models_List;
    private OnModelBoundListener<EventListCarouselModel_, EventListCarousel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<EventListCarouselModel_, EventListCarousel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<EventListCarouselModel_, EventListCarousel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<EventListCarouselModel_, EventListCarousel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(6);
    private int amount_Int = 0;
    private CharSequence market1Name_CharSequence = null;
    private CharSequence market2Name_CharSequence = null;
    private CharSequence market3Name_CharSequence = null;
    private CharSequence market4Name_CharSequence = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public /* bridge */ /* synthetic */ EventListCarouselModelBuilder models(List models) {
        return models((List<? extends EpoxyModel<?>>) models);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public /* bridge */ /* synthetic */ EventListCarouselModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<EventListCarouselModel_, EventListCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public /* bridge */ /* synthetic */ EventListCarouselModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<EventListCarouselModel_, EventListCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public /* bridge */ /* synthetic */ EventListCarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<EventListCarouselModel_, EventListCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public /* bridge */ /* synthetic */ EventListCarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<EventListCarouselModel_, EventListCarousel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            throw new IllegalStateException("A value is required for setModels");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EventListCarousel buildView(ViewGroup parent) {
        EventListCarousel eventListCarousel = new EventListCarousel(parent.getContext());
        eventListCarousel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return eventListCarousel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final EventListCarousel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final EventListCarousel object) {
        super.bind((EventListCarouselModel_) object);
        object.setMarket4Name(this.market4Name_CharSequence);
        object.setMarket3Name(this.market3Name_CharSequence);
        object.setMarket1Name(this.market1Name_CharSequence);
        object.setModels(this.models_List);
        object.setAmount(this.amount_Int);
        object.setMarket2Name(this.market2Name_CharSequence);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final EventListCarousel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof EventListCarouselModel_)) {
            bind(object);
            return;
        }
        EventListCarouselModel_ eventListCarouselModel_ = (EventListCarouselModel_) previousModel;
        super.bind((EventListCarouselModel_) object);
        CharSequence charSequence = this.market4Name_CharSequence;
        if (charSequence == null ? eventListCarouselModel_.market4Name_CharSequence != null : !charSequence.equals(eventListCarouselModel_.market4Name_CharSequence)) {
            object.setMarket4Name(this.market4Name_CharSequence);
        }
        CharSequence charSequence2 = this.market3Name_CharSequence;
        if (charSequence2 == null ? eventListCarouselModel_.market3Name_CharSequence != null : !charSequence2.equals(eventListCarouselModel_.market3Name_CharSequence)) {
            object.setMarket3Name(this.market3Name_CharSequence);
        }
        CharSequence charSequence3 = this.market1Name_CharSequence;
        if (charSequence3 == null ? eventListCarouselModel_.market1Name_CharSequence != null : !charSequence3.equals(eventListCarouselModel_.market1Name_CharSequence)) {
            object.setMarket1Name(this.market1Name_CharSequence);
        }
        List<? extends EpoxyModel<?>> list = this.models_List;
        if (list == null ? eventListCarouselModel_.models_List != null : !list.equals(eventListCarouselModel_.models_List)) {
            object.setModels(this.models_List);
        }
        int i = this.amount_Int;
        if (i != eventListCarouselModel_.amount_Int) {
            object.setAmount(i);
        }
        CharSequence charSequence4 = this.market2Name_CharSequence;
        CharSequence charSequence5 = eventListCarouselModel_.market2Name_CharSequence;
        if (charSequence4 != null) {
            if (charSequence4.equals(charSequence5)) {
                return;
            }
        } else if (charSequence5 == null) {
            return;
        }
        object.setMarket2Name(this.market2Name_CharSequence);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final EventListCarousel object, int position) {
        OnModelBoundListener<EventListCarouselModel_, EventListCarousel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ onBind(OnModelBoundListener<EventListCarouselModel_, EventListCarousel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(EventListCarousel object) {
        super.unbind((EventListCarouselModel_) object);
        OnModelUnboundListener<EventListCarouselModel_, EventListCarousel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clear();
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ onUnbind(OnModelUnboundListener<EventListCarouselModel_, EventListCarousel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final EventListCarousel object) {
        OnModelVisibilityStateChangedListener<EventListCarouselModel_, EventListCarousel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<EventListCarouselModel_, EventListCarousel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final EventListCarousel object) {
        OnModelVisibilityChangedListener<EventListCarouselModel_, EventListCarousel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ onVisibilityChanged(OnModelVisibilityChangedListener<EventListCarouselModel_, EventListCarousel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ amount(int amount) {
        onMutation();
        this.amount_Int = amount;
        return this;
    }

    public int amount() {
        return this.amount_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ market1Name(CharSequence market1Name) {
        onMutation();
        this.market1Name_CharSequence = market1Name;
        return this;
    }

    public CharSequence market1Name() {
        return this.market1Name_CharSequence;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ market2Name(CharSequence market2Name) {
        onMutation();
        this.market2Name_CharSequence = market2Name;
        return this;
    }

    public CharSequence market2Name() {
        return this.market2Name_CharSequence;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ market3Name(CharSequence market3Name) {
        onMutation();
        this.market3Name_CharSequence = market3Name;
        return this;
    }

    public CharSequence market3Name() {
        return this.market3Name_CharSequence;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ market4Name(CharSequence market4Name) {
        onMutation();
        this.market4Name_CharSequence = market4Name;
        return this;
    }

    public CharSequence market4Name() {
        return this.market4Name_CharSequence;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    public EventListCarouselModel_ models(List<? extends EpoxyModel<?>> models) {
        if (models == null) {
            throw new IllegalArgumentException("models cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        onMutation();
        this.models_List = models;
        return this;
    }

    public List<? extends EpoxyModel<?>> models() {
        return this.models_List;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: id */
    public EventListCarouselModel_ mo6741id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: id */
    public EventListCarouselModel_ mo6746id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: id */
    public EventListCarouselModel_ mo6742id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: id */
    public EventListCarouselModel_ mo6743id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: id */
    public EventListCarouselModel_ mo6745id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: id */
    public EventListCarouselModel_ mo6744id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventListCarousel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventListCarouselModelBuilder
    /* renamed from: spanSizeOverride */
    public EventListCarouselModel_ mo6747spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventListCarousel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventListCarousel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventListCarousel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventListCarousel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.amount_Int = 0;
        this.market1Name_CharSequence = null;
        this.market2Name_CharSequence = null;
        this.market3Name_CharSequence = null;
        this.market4Name_CharSequence = null;
        this.models_List = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof EventListCarouselModel_) && super.equals(o)) {
            EventListCarouselModel_ eventListCarouselModel_ = (EventListCarouselModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (eventListCarouselModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (eventListCarouselModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (eventListCarouselModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (eventListCarouselModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null) && this.amount_Int == eventListCarouselModel_.amount_Int) {
                CharSequence charSequence = this.market1Name_CharSequence;
                if (charSequence == null ? eventListCarouselModel_.market1Name_CharSequence == null : charSequence.equals(eventListCarouselModel_.market1Name_CharSequence)) {
                    CharSequence charSequence2 = this.market2Name_CharSequence;
                    if (charSequence2 == null ? eventListCarouselModel_.market2Name_CharSequence == null : charSequence2.equals(eventListCarouselModel_.market2Name_CharSequence)) {
                        CharSequence charSequence3 = this.market3Name_CharSequence;
                        if (charSequence3 == null ? eventListCarouselModel_.market3Name_CharSequence == null : charSequence3.equals(eventListCarouselModel_.market3Name_CharSequence)) {
                            CharSequence charSequence4 = this.market4Name_CharSequence;
                            if (charSequence4 == null ? eventListCarouselModel_.market4Name_CharSequence == null : charSequence4.equals(eventListCarouselModel_.market4Name_CharSequence)) {
                                List<? extends EpoxyModel<?>> list = this.models_List;
                                List<? extends EpoxyModel<?>> list2 = eventListCarouselModel_.models_List;
                                return list == null ? list2 == null : list.equals(list2);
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
        int hashCode = ((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31) + this.amount_Int) * 31;
        CharSequence charSequence = this.market1Name_CharSequence;
        int hashCode2 = (hashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31;
        CharSequence charSequence2 = this.market2Name_CharSequence;
        int hashCode3 = (hashCode2 + (charSequence2 != null ? charSequence2.hashCode() : 0)) * 31;
        CharSequence charSequence3 = this.market3Name_CharSequence;
        int hashCode4 = (hashCode3 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31;
        CharSequence charSequence4 = this.market4Name_CharSequence;
        int hashCode5 = (hashCode4 + (charSequence4 != null ? charSequence4.hashCode() : 0)) * 31;
        List<? extends EpoxyModel<?>> list = this.models_List;
        return hashCode5 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "EventListCarouselModel_{amount_Int=" + this.amount_Int + ", market1Name_CharSequence=" + ((Object) this.market1Name_CharSequence) + ", market2Name_CharSequence=" + ((Object) this.market2Name_CharSequence) + ", market3Name_CharSequence=" + ((Object) this.market3Name_CharSequence) + ", market4Name_CharSequence=" + ((Object) this.market4Name_CharSequence) + ", models_List=" + this.models_List + "}" + super.toString();
    }
}
