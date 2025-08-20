package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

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
import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import java.util.BitSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class ForecastHistoryItemViewModel_ extends EpoxyModel<ForecastHistoryItemView> implements GeneratedModel<ForecastHistoryItemView>, ForecastHistoryItemViewModelBuilder {
    private OnModelBoundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private OutcomesStatusWithForecastStatus outcomesStatus_OutcomesStatusWithForecastStatus;
    private ForecastHistoryStatus status_ForecastHistoryStatus;
    private List<String> winningAmount_List;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(8);
    private List<String> sportIcons_List = null;
    private int outcomesNumber_Int = 0;
    private Function0<Unit> clickOpenForecast_Function0 = null;
    private StringAttributeData time_StringAttributeData = new StringAttributeData((CharSequence) null);
    private StringAttributeData idForecastHistory_StringAttributeData = new StringAttributeData((CharSequence) null);

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder clickOpenForecast(Function0 clickOpenForecast) {
        return clickOpenForecast((Function0<Unit>) clickOpenForecast);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder sportIcons(List sportIcons) {
        return sportIcons((List<String>) sportIcons);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public /* bridge */ /* synthetic */ ForecastHistoryItemViewModelBuilder winningAmount(List winningAmount) {
        return winningAmount((List<String>) winningAmount);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setWinningAmount");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setOutcomesStatus");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setStatus");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public ForecastHistoryItemView buildView(ViewGroup parent) {
        ForecastHistoryItemView forecastHistoryItemView = new ForecastHistoryItemView(parent.getContext());
        forecastHistoryItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return forecastHistoryItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final ForecastHistoryItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ForecastHistoryItemView object) {
        super.bind((ForecastHistoryItemViewModel_) object);
        object.setClickOpenForecast(this.clickOpenForecast_Function0);
        object.setIdForecastHistory(this.idForecastHistory_StringAttributeData.toString(object.getContext()));
        object.setWinningAmount(this.winningAmount_List);
        object.setSportIcons(this.sportIcons_List);
        object.setOutcomesStatus(this.outcomesStatus_OutcomesStatusWithForecastStatus);
        object.setOutcomesNumber(this.outcomesNumber_Int);
        object.setStatus(this.status_ForecastHistoryStatus);
        object.setTime(this.time_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ForecastHistoryItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof ForecastHistoryItemViewModel_)) {
            bind(object);
            return;
        }
        ForecastHistoryItemViewModel_ forecastHistoryItemViewModel_ = (ForecastHistoryItemViewModel_) previousModel;
        super.bind((ForecastHistoryItemViewModel_) object);
        Function0<Unit> function0 = this.clickOpenForecast_Function0;
        if (function0 == null ? forecastHistoryItemViewModel_.clickOpenForecast_Function0 != null : !function0.equals(forecastHistoryItemViewModel_.clickOpenForecast_Function0)) {
            object.setClickOpenForecast(this.clickOpenForecast_Function0);
        }
        StringAttributeData stringAttributeData = this.idForecastHistory_StringAttributeData;
        if (stringAttributeData == null ? forecastHistoryItemViewModel_.idForecastHistory_StringAttributeData != null : !stringAttributeData.equals(forecastHistoryItemViewModel_.idForecastHistory_StringAttributeData)) {
            object.setIdForecastHistory(this.idForecastHistory_StringAttributeData.toString(object.getContext()));
        }
        List<String> list = this.winningAmount_List;
        if (list == null ? forecastHistoryItemViewModel_.winningAmount_List != null : !list.equals(forecastHistoryItemViewModel_.winningAmount_List)) {
            object.setWinningAmount(this.winningAmount_List);
        }
        List<String> list2 = this.sportIcons_List;
        if (list2 == null ? forecastHistoryItemViewModel_.sportIcons_List != null : !list2.equals(forecastHistoryItemViewModel_.sportIcons_List)) {
            object.setSportIcons(this.sportIcons_List);
        }
        OutcomesStatusWithForecastStatus outcomesStatusWithForecastStatus = this.outcomesStatus_OutcomesStatusWithForecastStatus;
        if (outcomesStatusWithForecastStatus == null ? forecastHistoryItemViewModel_.outcomesStatus_OutcomesStatusWithForecastStatus != null : !outcomesStatusWithForecastStatus.equals(forecastHistoryItemViewModel_.outcomesStatus_OutcomesStatusWithForecastStatus)) {
            object.setOutcomesStatus(this.outcomesStatus_OutcomesStatusWithForecastStatus);
        }
        int i = this.outcomesNumber_Int;
        if (i != forecastHistoryItemViewModel_.outcomesNumber_Int) {
            object.setOutcomesNumber(i);
        }
        ForecastHistoryStatus forecastHistoryStatus = this.status_ForecastHistoryStatus;
        if (forecastHistoryStatus == null ? forecastHistoryItemViewModel_.status_ForecastHistoryStatus != null : !forecastHistoryStatus.equals(forecastHistoryItemViewModel_.status_ForecastHistoryStatus)) {
            object.setStatus(this.status_ForecastHistoryStatus);
        }
        StringAttributeData stringAttributeData2 = this.time_StringAttributeData;
        StringAttributeData stringAttributeData3 = forecastHistoryItemViewModel_.time_StringAttributeData;
        if (stringAttributeData2 != null) {
            if (stringAttributeData2.equals(stringAttributeData3)) {
                return;
            }
        } else if (stringAttributeData3 == null) {
            return;
        }
        object.setTime(this.time_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final ForecastHistoryItemView object, int position) {
        OnModelBoundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ onBind(OnModelBoundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(ForecastHistoryItemView object) {
        super.unbind((ForecastHistoryItemViewModel_) object);
        OnModelUnboundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickOpenForecast(null);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ onUnbind(OnModelUnboundListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final ForecastHistoryItemView object) {
        OnModelVisibilityStateChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final ForecastHistoryItemView object) {
        OnModelVisibilityChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<ForecastHistoryItemViewModel_, ForecastHistoryItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ winningAmount(List<String> winningAmount) {
        if (winningAmount == null) {
            throw new IllegalArgumentException("winningAmount cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.winningAmount_List = winningAmount;
        return this;
    }

    public List<String> winningAmount() {
        return this.winningAmount_List;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ sportIcons(List<String> sportIcons) {
        onMutation();
        this.sportIcons_List = sportIcons;
        return this;
    }

    public List<String> sportIcons() {
        return this.sportIcons_List;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ outcomesNumber(int outcomesNumber) {
        onMutation();
        this.outcomesNumber_Int = outcomesNumber;
        return this;
    }

    public int outcomesNumber() {
        return this.outcomesNumber_Int;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ status(ForecastHistoryStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("status cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        onMutation();
        this.status_ForecastHistoryStatus = status;
        return this;
    }

    public ForecastHistoryStatus status() {
        return this.status_ForecastHistoryStatus;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ outcomesStatus(OutcomesStatusWithForecastStatus outcomesStatus) {
        if (outcomesStatus == null) {
            throw new IllegalArgumentException("outcomesStatus cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        onMutation();
        this.outcomesStatus_OutcomesStatusWithForecastStatus = outcomesStatus;
        return this;
    }

    public OutcomesStatusWithForecastStatus outcomesStatus() {
        return this.outcomesStatus_OutcomesStatusWithForecastStatus;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ clickOpenForecast(Function0<Unit> clickOpenForecast) {
        onMutation();
        this.clickOpenForecast_Function0 = clickOpenForecast;
        return this;
    }

    public Function0<Unit> clickOpenForecast() {
        return this.clickOpenForecast_Function0;
    }

    public CharSequence getTime(Context context) {
        return this.time_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ time(CharSequence time) {
        onMutation();
        this.time_StringAttributeData.setValue(time);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ time(int stringRes) {
        onMutation();
        this.time_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ time(int stringRes, Object... formatArgs) {
        onMutation();
        this.time_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ timeQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.time_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getIdForecastHistory(Context context) {
        return this.idForecastHistory_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ idForecastHistory(CharSequence idForecastHistory) {
        onMutation();
        this.idForecastHistory_StringAttributeData.setValue(idForecastHistory);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ idForecastHistory(int stringRes) {
        onMutation();
        this.idForecastHistory_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ idForecastHistory(int stringRes, Object... formatArgs) {
        onMutation();
        this.idForecastHistory_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    public ForecastHistoryItemViewModel_ idForecastHistoryQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.idForecastHistory_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public ForecastHistoryItemViewModel_ mo6783id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public ForecastHistoryItemViewModel_ mo6788id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public ForecastHistoryItemViewModel_ mo6784id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public ForecastHistoryItemViewModel_ mo6785id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public ForecastHistoryItemViewModel_ mo6787id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: id */
    public ForecastHistoryItemViewModel_ mo6786id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastHistoryItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model.ForecastHistoryItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public ForecastHistoryItemViewModel_ mo6789spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastHistoryItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastHistoryItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastHistoryItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ForecastHistoryItemView> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.winningAmount_List = null;
        this.sportIcons_List = null;
        this.outcomesNumber_Int = 0;
        this.status_ForecastHistoryStatus = null;
        this.outcomesStatus_OutcomesStatusWithForecastStatus = null;
        this.clickOpenForecast_Function0 = null;
        this.time_StringAttributeData = new StringAttributeData((CharSequence) null);
        this.idForecastHistory_StringAttributeData = new StringAttributeData((CharSequence) null);
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof ForecastHistoryItemViewModel_) && super.equals(o)) {
            ForecastHistoryItemViewModel_ forecastHistoryItemViewModel_ = (ForecastHistoryItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (forecastHistoryItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (forecastHistoryItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (forecastHistoryItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (forecastHistoryItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            List<String> list = this.winningAmount_List;
            if (list == null ? forecastHistoryItemViewModel_.winningAmount_List == null : list.equals(forecastHistoryItemViewModel_.winningAmount_List)) {
                List<String> list2 = this.sportIcons_List;
                if (list2 == null ? forecastHistoryItemViewModel_.sportIcons_List == null : list2.equals(forecastHistoryItemViewModel_.sportIcons_List)) {
                    if (this.outcomesNumber_Int != forecastHistoryItemViewModel_.outcomesNumber_Int) {
                        return false;
                    }
                    ForecastHistoryStatus forecastHistoryStatus = this.status_ForecastHistoryStatus;
                    if (forecastHistoryStatus == null ? forecastHistoryItemViewModel_.status_ForecastHistoryStatus == null : forecastHistoryStatus.equals(forecastHistoryItemViewModel_.status_ForecastHistoryStatus)) {
                        OutcomesStatusWithForecastStatus outcomesStatusWithForecastStatus = this.outcomesStatus_OutcomesStatusWithForecastStatus;
                        if (outcomesStatusWithForecastStatus == null ? forecastHistoryItemViewModel_.outcomesStatus_OutcomesStatusWithForecastStatus == null : outcomesStatusWithForecastStatus.equals(forecastHistoryItemViewModel_.outcomesStatus_OutcomesStatusWithForecastStatus)) {
                            Function0<Unit> function0 = this.clickOpenForecast_Function0;
                            if (function0 == null ? forecastHistoryItemViewModel_.clickOpenForecast_Function0 == null : function0.equals(forecastHistoryItemViewModel_.clickOpenForecast_Function0)) {
                                StringAttributeData stringAttributeData = this.time_StringAttributeData;
                                if (stringAttributeData == null ? forecastHistoryItemViewModel_.time_StringAttributeData == null : stringAttributeData.equals(forecastHistoryItemViewModel_.time_StringAttributeData)) {
                                    StringAttributeData stringAttributeData2 = this.idForecastHistory_StringAttributeData;
                                    StringAttributeData stringAttributeData3 = forecastHistoryItemViewModel_.idForecastHistory_StringAttributeData;
                                    return stringAttributeData2 == null ? stringAttributeData3 == null : stringAttributeData2.equals(stringAttributeData3);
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
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        List<String> list = this.winningAmount_List;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.sportIcons_List;
        int hashCode3 = (((hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.outcomesNumber_Int) * 31;
        ForecastHistoryStatus forecastHistoryStatus = this.status_ForecastHistoryStatus;
        int hashCode4 = (hashCode3 + (forecastHistoryStatus != null ? forecastHistoryStatus.hashCode() : 0)) * 31;
        OutcomesStatusWithForecastStatus outcomesStatusWithForecastStatus = this.outcomesStatus_OutcomesStatusWithForecastStatus;
        int hashCode5 = (hashCode4 + (outcomesStatusWithForecastStatus != null ? outcomesStatusWithForecastStatus.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.clickOpenForecast_Function0;
        int hashCode6 = (hashCode5 + (function0 != null ? function0.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.time_StringAttributeData;
        int hashCode7 = (hashCode6 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.idForecastHistory_StringAttributeData;
        return hashCode7 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "ForecastHistoryItemViewModel_{winningAmount_List=" + this.winningAmount_List + ", sportIcons_List=" + this.sportIcons_List + ", outcomesNumber_Int=" + this.outcomesNumber_Int + ", status_ForecastHistoryStatus=" + this.status_ForecastHistoryStatus + ", outcomesStatus_OutcomesStatusWithForecastStatus=" + this.outcomesStatus_OutcomesStatusWithForecastStatus + ", time_StringAttributeData=" + this.time_StringAttributeData + ", idForecastHistory_StringAttributeData=" + this.idForecastHistory_StringAttributeData + "}" + super.toString();
    }
}
