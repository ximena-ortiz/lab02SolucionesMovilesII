package com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.airbnb.epoxy.StringAttributeData;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.bet20.architecture.features.fullEvent.data.OutcomeMode;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
/* loaded from: classes5.dex */
public class OutcomeViewModel_ extends EpoxyModel<OutcomeView> implements GeneratedModel<OutcomeView>, OutcomeViewModelBuilder {
    private OutcomeMode modeOutcome_OutcomeMode;
    private EventListPresentationData.Outcome.Odds odd_Odds;
    private OnModelBoundListener<OutcomeViewModel_, OutcomeView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<OutcomeViewModel_, OutcomeView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<OutcomeViewModel_, OutcomeView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<OutcomeViewModel_, OutcomeView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(7);
    private EventListPresentationData.Outcome.OutcomeStatus isSelected_OutcomeStatus = null;
    private int amount_Int = 0;
    private EventListPresentationData.Outcome.OutcomeClick onClick_OutcomeClick = null;
    private Function1<? super Integer, Unit> onTouch_Function1 = null;
    private StringAttributeData header_StringAttributeData = new StringAttributeData();

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public /* bridge */ /* synthetic */ OutcomeViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<OutcomeViewModel_, OutcomeView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public /* bridge */ /* synthetic */ OutcomeViewModelBuilder onTouch(Function1 onTouch) {
        return onTouch((Function1<? super Integer, Unit>) onTouch);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public /* bridge */ /* synthetic */ OutcomeViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<OutcomeViewModel_, OutcomeView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public /* bridge */ /* synthetic */ OutcomeViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<OutcomeViewModel_, OutcomeView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public /* bridge */ /* synthetic */ OutcomeViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<OutcomeViewModel_, OutcomeView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            throw new IllegalStateException("A value is required for setModeOutcome");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(6)) {
            throw new IllegalStateException("A value is required for setHeader");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setOdd");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public OutcomeView buildView(ViewGroup parent) {
        OutcomeView outcomeView = new OutcomeView(parent.getContext());
        outcomeView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        return outcomeView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final OutcomeView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final OutcomeView object) {
        super.bind((OutcomeViewModel_) object);
        object.setIsSelected(this.isSelected_OutcomeStatus);
        object.setOnTouch(this.onTouch_Function1);
        object.setModeOutcome(this.modeOutcome_OutcomeMode);
        object.setAmount(this.amount_Int);
        object.setOnClick(this.onClick_OutcomeClick);
        object.setHeader(this.header_StringAttributeData.toString(object.getContext()));
        object.setOdd(this.odd_Odds);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final OutcomeView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof OutcomeViewModel_)) {
            bind(object);
            return;
        }
        OutcomeViewModel_ outcomeViewModel_ = (OutcomeViewModel_) previousModel;
        super.bind((OutcomeViewModel_) object);
        EventListPresentationData.Outcome.OutcomeStatus outcomeStatus = this.isSelected_OutcomeStatus;
        if (outcomeStatus == null ? outcomeViewModel_.isSelected_OutcomeStatus != null : !outcomeStatus.equals(outcomeViewModel_.isSelected_OutcomeStatus)) {
            object.setIsSelected(this.isSelected_OutcomeStatus);
        }
        Function1<? super Integer, Unit> function1 = this.onTouch_Function1;
        if (function1 == null ? outcomeViewModel_.onTouch_Function1 != null : !function1.equals(outcomeViewModel_.onTouch_Function1)) {
            object.setOnTouch(this.onTouch_Function1);
        }
        OutcomeMode outcomeMode = this.modeOutcome_OutcomeMode;
        if (outcomeMode == null ? outcomeViewModel_.modeOutcome_OutcomeMode != null : !outcomeMode.equals(outcomeViewModel_.modeOutcome_OutcomeMode)) {
            object.setModeOutcome(this.modeOutcome_OutcomeMode);
        }
        int i = this.amount_Int;
        if (i != outcomeViewModel_.amount_Int) {
            object.setAmount(i);
        }
        EventListPresentationData.Outcome.OutcomeClick outcomeClick = this.onClick_OutcomeClick;
        if (outcomeClick == null ? outcomeViewModel_.onClick_OutcomeClick != null : !outcomeClick.equals(outcomeViewModel_.onClick_OutcomeClick)) {
            object.setOnClick(this.onClick_OutcomeClick);
        }
        StringAttributeData stringAttributeData = this.header_StringAttributeData;
        if (stringAttributeData == null ? outcomeViewModel_.header_StringAttributeData != null : !stringAttributeData.equals(outcomeViewModel_.header_StringAttributeData)) {
            object.setHeader(this.header_StringAttributeData.toString(object.getContext()));
        }
        EventListPresentationData.Outcome.Odds odds = this.odd_Odds;
        EventListPresentationData.Outcome.Odds odds2 = outcomeViewModel_.odd_Odds;
        if (odds != null) {
            if (odds.equals(odds2)) {
                return;
            }
        } else if (odds2 == null) {
            return;
        }
        object.setOdd(this.odd_Odds);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final OutcomeView object, int position) {
        OnModelBoundListener<OutcomeViewModel_, OutcomeView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ onBind(OnModelBoundListener<OutcomeViewModel_, OutcomeView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(OutcomeView object) {
        super.unbind((OutcomeViewModel_) object);
        OnModelUnboundListener<OutcomeViewModel_, OutcomeView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setOnTouch(null);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ onUnbind(OnModelUnboundListener<OutcomeViewModel_, OutcomeView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final OutcomeView object) {
        OnModelVisibilityStateChangedListener<OutcomeViewModel_, OutcomeView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OutcomeViewModel_, OutcomeView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final OutcomeView object) {
        OnModelVisibilityChangedListener<OutcomeViewModel_, OutcomeView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<OutcomeViewModel_, OutcomeView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ isSelected(EventListPresentationData.Outcome.OutcomeStatus isSelected) {
        onMutation();
        this.isSelected_OutcomeStatus = isSelected;
        return this;
    }

    public EventListPresentationData.Outcome.OutcomeStatus isSelected() {
        return this.isSelected_OutcomeStatus;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ amount(int amount) {
        onMutation();
        this.amount_Int = amount;
        return this;
    }

    public int amount() {
        return this.amount_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ odd(EventListPresentationData.Outcome.Odds odd) {
        if (odd == null) {
            throw new IllegalArgumentException("odd cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.odd_Odds = odd;
        return this;
    }

    public EventListPresentationData.Outcome.Odds odd() {
        return this.odd_Odds;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ onClick(EventListPresentationData.Outcome.OutcomeClick onClick) {
        onMutation();
        this.onClick_OutcomeClick = onClick;
        return this;
    }

    public EventListPresentationData.Outcome.OutcomeClick onClick() {
        return this.onClick_OutcomeClick;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ onTouch(Function1<? super Integer, Unit> onTouch) {
        onMutation();
        this.onTouch_Function1 = onTouch;
        return this;
    }

    public Function1<? super Integer, Unit> onTouch() {
        return this.onTouch_Function1;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ modeOutcome(OutcomeMode modeOutcome) {
        if (modeOutcome == null) {
            throw new IllegalArgumentException("modeOutcome cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        onMutation();
        this.modeOutcome_OutcomeMode = modeOutcome;
        return this;
    }

    public OutcomeMode modeOutcome() {
        return this.modeOutcome_OutcomeMode;
    }

    public CharSequence getHeader(Context context) {
        return this.header_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ header(CharSequence header) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        if (header == null) {
            throw new IllegalArgumentException("header cannot be null");
        }
        this.header_StringAttributeData.setValue(header);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ header(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.header_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ header(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.header_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    public OutcomeViewModel_ headerQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.header_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: id */
    public OutcomeViewModel_ mo6762id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: id */
    public OutcomeViewModel_ mo6767id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: id */
    public OutcomeViewModel_ mo6763id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: id */
    public OutcomeViewModel_ mo6764id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: id */
    public OutcomeViewModel_ mo6766id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: id */
    public OutcomeViewModel_ mo6765id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutcomeView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutcomeViewModelBuilder
    /* renamed from: spanSizeOverride */
    public OutcomeViewModel_ mo6768spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutcomeView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutcomeView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutcomeView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutcomeView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.isSelected_OutcomeStatus = null;
        this.amount_Int = 0;
        this.odd_Odds = null;
        this.onClick_OutcomeClick = null;
        this.onTouch_Function1 = null;
        this.modeOutcome_OutcomeMode = null;
        this.header_StringAttributeData = new StringAttributeData();
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof OutcomeViewModel_) && super.equals(o)) {
            OutcomeViewModel_ outcomeViewModel_ = (OutcomeViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (outcomeViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (outcomeViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (outcomeViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (outcomeViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            EventListPresentationData.Outcome.OutcomeStatus outcomeStatus = this.isSelected_OutcomeStatus;
            if (outcomeStatus == null ? outcomeViewModel_.isSelected_OutcomeStatus == null : outcomeStatus.equals(outcomeViewModel_.isSelected_OutcomeStatus)) {
                if (this.amount_Int != outcomeViewModel_.amount_Int) {
                    return false;
                }
                EventListPresentationData.Outcome.Odds odds = this.odd_Odds;
                if (odds == null ? outcomeViewModel_.odd_Odds == null : odds.equals(outcomeViewModel_.odd_Odds)) {
                    EventListPresentationData.Outcome.OutcomeClick outcomeClick = this.onClick_OutcomeClick;
                    if (outcomeClick == null ? outcomeViewModel_.onClick_OutcomeClick == null : outcomeClick.equals(outcomeViewModel_.onClick_OutcomeClick)) {
                        Function1<? super Integer, Unit> function1 = this.onTouch_Function1;
                        if (function1 == null ? outcomeViewModel_.onTouch_Function1 == null : function1.equals(outcomeViewModel_.onTouch_Function1)) {
                            OutcomeMode outcomeMode = this.modeOutcome_OutcomeMode;
                            if (outcomeMode == null ? outcomeViewModel_.modeOutcome_OutcomeMode == null : outcomeMode.equals(outcomeViewModel_.modeOutcome_OutcomeMode)) {
                                StringAttributeData stringAttributeData = this.header_StringAttributeData;
                                StringAttributeData stringAttributeData2 = outcomeViewModel_.header_StringAttributeData;
                                return stringAttributeData == null ? stringAttributeData2 == null : stringAttributeData.equals(stringAttributeData2);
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
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        EventListPresentationData.Outcome.OutcomeStatus outcomeStatus = this.isSelected_OutcomeStatus;
        int hashCode2 = (((hashCode + (outcomeStatus != null ? outcomeStatus.hashCode() : 0)) * 31) + this.amount_Int) * 31;
        EventListPresentationData.Outcome.Odds odds = this.odd_Odds;
        int hashCode3 = (hashCode2 + (odds != null ? odds.hashCode() : 0)) * 31;
        EventListPresentationData.Outcome.OutcomeClick outcomeClick = this.onClick_OutcomeClick;
        int hashCode4 = (hashCode3 + (outcomeClick != null ? outcomeClick.hashCode() : 0)) * 31;
        Function1<? super Integer, Unit> function1 = this.onTouch_Function1;
        int hashCode5 = (hashCode4 + (function1 != null ? function1.hashCode() : 0)) * 31;
        OutcomeMode outcomeMode = this.modeOutcome_OutcomeMode;
        int hashCode6 = (hashCode5 + (outcomeMode != null ? outcomeMode.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.header_StringAttributeData;
        return hashCode6 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "OutcomeViewModel_{isSelected_OutcomeStatus=" + this.isSelected_OutcomeStatus + ", amount_Int=" + this.amount_Int + ", odd_Odds=" + this.odd_Odds + ", onClick_OutcomeClick=" + this.onClick_OutcomeClick + ", modeOutcome_OutcomeMode=" + this.modeOutcome_OutcomeMode + ", header_StringAttributeData=" + this.header_StringAttributeData + "}" + super.toString();
    }
}
