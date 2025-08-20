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
import com.softlabs.network.model.response.events.MatchStatisticData;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class EventItemViewModel_ extends EpoxyModel<EventItemView> implements GeneratedModel<EventItemView>, EventItemViewModelBuilder {
    private EventListPresentationData.EventStatusPresentation eventStatus_EventStatusPresentation;
    private OnModelBoundListener<EventItemViewModel_, EventItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<EventItemViewModel_, EventItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<EventItemViewModel_, EventItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<EventItemViewModel_, EventItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private EventListPresentationData.StaticData staticData_StaticData;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(6);
    private EventListPresentationData.ScoreFields scoreField_ScoreFields = null;
    private MatchStatisticData redCard_MatchStatisticData = null;
    private Function0<Unit> clickAction_Function0 = null;
    private StringAttributeData timeText_StringAttributeData = new StringAttributeData();

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public /* bridge */ /* synthetic */ EventItemViewModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public /* bridge */ /* synthetic */ EventItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<EventItemViewModel_, EventItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public /* bridge */ /* synthetic */ EventItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<EventItemViewModel_, EventItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public /* bridge */ /* synthetic */ EventItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<EventItemViewModel_, EventItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public /* bridge */ /* synthetic */ EventItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<EventItemViewModel_, EventItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setStaticData");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            throw new IllegalStateException("A value is required for setTimeText");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setEventStatus");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EventItemView buildView(ViewGroup parent) {
        EventItemView eventItemView = new EventItemView(parent.getContext());
        eventItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return eventItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final EventItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final EventItemView object) {
        super.bind((EventItemViewModel_) object);
        object.setStaticData(this.staticData_StaticData);
        object.setRedCard(this.redCard_MatchStatisticData);
        object.setClickAction(this.clickAction_Function0);
        object.setTimeText(this.timeText_StringAttributeData.toString(object.getContext()));
        object.setScoreField(this.scoreField_ScoreFields);
        object.setEventStatus(this.eventStatus_EventStatusPresentation);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final EventItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof EventItemViewModel_)) {
            bind(object);
            return;
        }
        EventItemViewModel_ eventItemViewModel_ = (EventItemViewModel_) previousModel;
        super.bind((EventItemViewModel_) object);
        EventListPresentationData.StaticData staticData = this.staticData_StaticData;
        if (staticData == null ? eventItemViewModel_.staticData_StaticData != null : !staticData.equals(eventItemViewModel_.staticData_StaticData)) {
            object.setStaticData(this.staticData_StaticData);
        }
        MatchStatisticData matchStatisticData = this.redCard_MatchStatisticData;
        if (matchStatisticData == null ? eventItemViewModel_.redCard_MatchStatisticData != null : !matchStatisticData.equals(eventItemViewModel_.redCard_MatchStatisticData)) {
            object.setRedCard(this.redCard_MatchStatisticData);
        }
        Function0<Unit> function0 = this.clickAction_Function0;
        if (function0 == null ? eventItemViewModel_.clickAction_Function0 != null : !function0.equals(eventItemViewModel_.clickAction_Function0)) {
            object.setClickAction(this.clickAction_Function0);
        }
        StringAttributeData stringAttributeData = this.timeText_StringAttributeData;
        if (stringAttributeData == null ? eventItemViewModel_.timeText_StringAttributeData != null : !stringAttributeData.equals(eventItemViewModel_.timeText_StringAttributeData)) {
            object.setTimeText(this.timeText_StringAttributeData.toString(object.getContext()));
        }
        EventListPresentationData.ScoreFields scoreFields = this.scoreField_ScoreFields;
        if (scoreFields == null ? eventItemViewModel_.scoreField_ScoreFields != null : !scoreFields.equals(eventItemViewModel_.scoreField_ScoreFields)) {
            object.setScoreField(this.scoreField_ScoreFields);
        }
        EventListPresentationData.EventStatusPresentation eventStatusPresentation = this.eventStatus_EventStatusPresentation;
        EventListPresentationData.EventStatusPresentation eventStatusPresentation2 = eventItemViewModel_.eventStatus_EventStatusPresentation;
        if (eventStatusPresentation != null) {
            if (eventStatusPresentation.equals(eventStatusPresentation2)) {
                return;
            }
        } else if (eventStatusPresentation2 == null) {
            return;
        }
        object.setEventStatus(this.eventStatus_EventStatusPresentation);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final EventItemView object, int position) {
        OnModelBoundListener<EventItemViewModel_, EventItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ onBind(OnModelBoundListener<EventItemViewModel_, EventItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(EventItemView object) {
        super.unbind((EventItemViewModel_) object);
        OnModelUnboundListener<EventItemViewModel_, EventItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ onUnbind(OnModelUnboundListener<EventItemViewModel_, EventItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final EventItemView object) {
        OnModelVisibilityStateChangedListener<EventItemViewModel_, EventItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<EventItemViewModel_, EventItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final EventItemView object) {
        OnModelVisibilityChangedListener<EventItemViewModel_, EventItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<EventItemViewModel_, EventItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ staticData(EventListPresentationData.StaticData staticData) {
        if (staticData == null) {
            throw new IllegalArgumentException("staticData cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.staticData_StaticData = staticData;
        return this;
    }

    public EventListPresentationData.StaticData staticData() {
        return this.staticData_StaticData;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ scoreField(EventListPresentationData.ScoreFields scoreField) {
        onMutation();
        this.scoreField_ScoreFields = scoreField;
        return this;
    }

    public EventListPresentationData.ScoreFields scoreField() {
        return this.scoreField_ScoreFields;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ eventStatus(EventListPresentationData.EventStatusPresentation eventStatus) {
        if (eventStatus == null) {
            throw new IllegalArgumentException("eventStatus cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.eventStatus_EventStatusPresentation = eventStatus;
        return this;
    }

    public EventListPresentationData.EventStatusPresentation eventStatus() {
        return this.eventStatus_EventStatusPresentation;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ redCard(MatchStatisticData redCard) {
        onMutation();
        this.redCard_MatchStatisticData = redCard;
        return this;
    }

    public MatchStatisticData redCard() {
        return this.redCard_MatchStatisticData;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ clickAction(Function0<Unit> clickAction) {
        onMutation();
        this.clickAction_Function0 = clickAction;
        return this;
    }

    public Function0<Unit> clickAction() {
        return this.clickAction_Function0;
    }

    public CharSequence getTimeText(Context context) {
        return this.timeText_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ timeText(CharSequence timeText) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        if (timeText == null) {
            throw new IllegalArgumentException("timeText cannot be null");
        }
        this.timeText_StringAttributeData.setValue(timeText);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ timeText(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.timeText_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ timeText(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.timeText_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    public EventItemViewModel_ timeTextQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.timeText_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: id */
    public EventItemViewModel_ mo6734id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: id */
    public EventItemViewModel_ mo6739id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: id */
    public EventItemViewModel_ mo6735id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: id */
    public EventItemViewModel_ mo6736id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: id */
    public EventItemViewModel_ mo6738id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: id */
    public EventItemViewModel_ mo6737id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.EventItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public EventItemViewModel_ mo6740spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<EventItemView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.staticData_StaticData = null;
        this.scoreField_ScoreFields = null;
        this.eventStatus_EventStatusPresentation = null;
        this.redCard_MatchStatisticData = null;
        this.clickAction_Function0 = null;
        this.timeText_StringAttributeData = new StringAttributeData();
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof EventItemViewModel_) && super.equals(o)) {
            EventItemViewModel_ eventItemViewModel_ = (EventItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (eventItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (eventItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (eventItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (eventItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            EventListPresentationData.StaticData staticData = this.staticData_StaticData;
            if (staticData == null ? eventItemViewModel_.staticData_StaticData == null : staticData.equals(eventItemViewModel_.staticData_StaticData)) {
                EventListPresentationData.ScoreFields scoreFields = this.scoreField_ScoreFields;
                if (scoreFields == null ? eventItemViewModel_.scoreField_ScoreFields == null : scoreFields.equals(eventItemViewModel_.scoreField_ScoreFields)) {
                    EventListPresentationData.EventStatusPresentation eventStatusPresentation = this.eventStatus_EventStatusPresentation;
                    if (eventStatusPresentation == null ? eventItemViewModel_.eventStatus_EventStatusPresentation == null : eventStatusPresentation.equals(eventItemViewModel_.eventStatus_EventStatusPresentation)) {
                        MatchStatisticData matchStatisticData = this.redCard_MatchStatisticData;
                        if (matchStatisticData == null ? eventItemViewModel_.redCard_MatchStatisticData == null : matchStatisticData.equals(eventItemViewModel_.redCard_MatchStatisticData)) {
                            Function0<Unit> function0 = this.clickAction_Function0;
                            if (function0 == null ? eventItemViewModel_.clickAction_Function0 == null : function0.equals(eventItemViewModel_.clickAction_Function0)) {
                                StringAttributeData stringAttributeData = this.timeText_StringAttributeData;
                                StringAttributeData stringAttributeData2 = eventItemViewModel_.timeText_StringAttributeData;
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
        EventListPresentationData.StaticData staticData = this.staticData_StaticData;
        int hashCode2 = (hashCode + (staticData != null ? staticData.hashCode() : 0)) * 31;
        EventListPresentationData.ScoreFields scoreFields = this.scoreField_ScoreFields;
        int hashCode3 = (hashCode2 + (scoreFields != null ? scoreFields.hashCode() : 0)) * 31;
        EventListPresentationData.EventStatusPresentation eventStatusPresentation = this.eventStatus_EventStatusPresentation;
        int hashCode4 = (hashCode3 + (eventStatusPresentation != null ? eventStatusPresentation.hashCode() : 0)) * 31;
        MatchStatisticData matchStatisticData = this.redCard_MatchStatisticData;
        int hashCode5 = (hashCode4 + (matchStatisticData != null ? matchStatisticData.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        int hashCode6 = (hashCode5 + (function0 != null ? function0.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.timeText_StringAttributeData;
        return hashCode6 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "EventItemViewModel_{staticData_StaticData=" + this.staticData_StaticData + ", scoreField_ScoreFields=" + this.scoreField_ScoreFields + ", eventStatus_EventStatusPresentation=" + this.eventStatus_EventStatusPresentation + ", redCard_MatchStatisticData=" + this.redCard_MatchStatisticData + ", timeText_StringAttributeData=" + this.timeText_StringAttributeData + "}" + super.toString();
    }
}
