package com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model;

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
/* loaded from: classes6.dex */
public class CurrencyEpoxyModelModel_ extends EpoxyModel<CurrencyEpoxyModel> implements GeneratedModel<CurrencyEpoxyModel>, CurrencyEpoxyModelModelBuilder {
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(1);
    private CurrencyData currencyData_CurrencyData;
    private OnModelBoundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ CurrencyEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ CurrencyEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ CurrencyEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ CurrencyEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setCurrencyData");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public CurrencyEpoxyModel buildView(ViewGroup parent) {
        CurrencyEpoxyModel currencyEpoxyModel = new CurrencyEpoxyModel(parent.getContext());
        currencyEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return currencyEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final CurrencyEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final CurrencyEpoxyModel object) {
        super.bind((CurrencyEpoxyModelModel_) object);
        object.setCurrencyData(this.currencyData_CurrencyData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final CurrencyEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof CurrencyEpoxyModelModel_)) {
            bind(object);
            return;
        }
        super.bind((CurrencyEpoxyModelModel_) object);
        CurrencyData currencyData = this.currencyData_CurrencyData;
        CurrencyData currencyData2 = ((CurrencyEpoxyModelModel_) previousModel).currencyData_CurrencyData;
        if (currencyData != null) {
            if (currencyData.equals(currencyData2)) {
                return;
            }
        } else if (currencyData2 == null) {
            return;
        }
        object.setCurrencyData(this.currencyData_CurrencyData);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final CurrencyEpoxyModel object, int position) {
        OnModelBoundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public CurrencyEpoxyModelModel_ onBind(OnModelBoundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(CurrencyEpoxyModel object) {
        super.unbind((CurrencyEpoxyModelModel_) object);
        OnModelUnboundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public CurrencyEpoxyModelModel_ onUnbind(OnModelUnboundListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final CurrencyEpoxyModel object) {
        OnModelVisibilityStateChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public CurrencyEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final CurrencyEpoxyModel object) {
        OnModelVisibilityChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public CurrencyEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<CurrencyEpoxyModelModel_, CurrencyEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    public CurrencyEpoxyModelModel_ currencyData(CurrencyData currencyData) {
        if (currencyData == null) {
            throw new IllegalArgumentException("currencyData cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.currencyData_CurrencyData = currencyData;
        return this;
    }

    public CurrencyData currencyData() {
        return this.currencyData_CurrencyData;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: id */
    public CurrencyEpoxyModelModel_ mo7104id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: id */
    public CurrencyEpoxyModelModel_ mo7109id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: id */
    public CurrencyEpoxyModelModel_ mo7105id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: id */
    public CurrencyEpoxyModelModel_ mo7106id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: id */
    public CurrencyEpoxyModelModel_ mo7108id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: id */
    public CurrencyEpoxyModelModel_ mo7107id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<CurrencyEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public CurrencyEpoxyModelModel_ mo7110spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<CurrencyEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<CurrencyEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<CurrencyEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<CurrencyEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.currencyData_CurrencyData = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof CurrencyEpoxyModelModel_) && super.equals(o)) {
            CurrencyEpoxyModelModel_ currencyEpoxyModelModel_ = (CurrencyEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (currencyEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (currencyEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (currencyEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (currencyEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            CurrencyData currencyData = this.currencyData_CurrencyData;
            CurrencyData currencyData2 = currencyEpoxyModelModel_.currencyData_CurrencyData;
            return currencyData == null ? currencyData2 == null : currencyData.equals(currencyData2);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        CurrencyData currencyData = this.currencyData_CurrencyData;
        return hashCode + (currencyData != null ? currencyData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "CurrencyEpoxyModelModel_{currencyData_CurrencyData=" + this.currencyData_CurrencyData + "}" + super.toString();
    }
}
