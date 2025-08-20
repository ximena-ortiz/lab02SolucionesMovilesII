package com.softlabs.bet20.architecture.core.common.base;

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
/* loaded from: classes5.dex */
public class PlaceHolderModelWHModel_ extends EpoxyModel<PlaceHolderModelWH> implements GeneratedModel<PlaceHolderModelWH>, PlaceHolderModelWHModelBuilder {
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(1);
    private PlaceHolderModel data_PlaceHolderModel;
    private OnModelBoundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelWHModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelWHModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelWHModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelWHModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH>) listener);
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
    public PlaceHolderModelWH buildView(ViewGroup parent) {
        PlaceHolderModelWH placeHolderModelWH = new PlaceHolderModelWH(parent.getContext());
        placeHolderModelWH.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return placeHolderModelWH;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PlaceHolderModelWH object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PlaceHolderModelWH object) {
        super.bind((PlaceHolderModelWHModel_) object);
        object.setData(this.data_PlaceHolderModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PlaceHolderModelWH object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PlaceHolderModelWHModel_)) {
            bind(object);
            return;
        }
        super.bind((PlaceHolderModelWHModel_) object);
        PlaceHolderModel placeHolderModel = this.data_PlaceHolderModel;
        PlaceHolderModel placeHolderModel2 = ((PlaceHolderModelWHModel_) previousModel).data_PlaceHolderModel;
        if (placeHolderModel != null) {
            if (placeHolderModel.equals(placeHolderModel2)) {
                return;
            }
        } else if (placeHolderModel2 == null) {
            return;
        }
        object.setData(this.data_PlaceHolderModel);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PlaceHolderModelWH object, int position) {
        OnModelBoundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public PlaceHolderModelWHModel_ onBind(OnModelBoundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PlaceHolderModelWH object) {
        super.unbind((PlaceHolderModelWHModel_) object);
        OnModelUnboundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public PlaceHolderModelWHModel_ onUnbind(OnModelUnboundListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PlaceHolderModelWH object) {
        OnModelVisibilityStateChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public PlaceHolderModelWHModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PlaceHolderModelWH object) {
        OnModelVisibilityChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public PlaceHolderModelWHModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PlaceHolderModelWHModel_, PlaceHolderModelWH> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    public PlaceHolderModelWHModel_ data(PlaceHolderModel data) {
        if (data == null) {
            throw new IllegalArgumentException("data cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.data_PlaceHolderModel = data;
        return this;
    }

    public PlaceHolderModel data() {
        return this.data_PlaceHolderModel;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelWHModel_ mo6601id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelWHModel_ mo6606id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelWHModel_ mo6602id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelWHModel_ mo6603id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelWHModel_ mo6605id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelWHModel_ mo6604id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelWH> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelWHModelBuilder
    /* renamed from: spanSizeOverride */
    public PlaceHolderModelWHModel_ mo6607spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelWH> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelWH> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelWH> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelWH> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.data_PlaceHolderModel = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof PlaceHolderModelWHModel_) && super.equals(o)) {
            PlaceHolderModelWHModel_ placeHolderModelWHModel_ = (PlaceHolderModelWHModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (placeHolderModelWHModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (placeHolderModelWHModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (placeHolderModelWHModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (placeHolderModelWHModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            PlaceHolderModel placeHolderModel = this.data_PlaceHolderModel;
            PlaceHolderModel placeHolderModel2 = placeHolderModelWHModel_.data_PlaceHolderModel;
            return placeHolderModel == null ? placeHolderModel2 == null : placeHolderModel.equals(placeHolderModel2);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        PlaceHolderModel placeHolderModel = this.data_PlaceHolderModel;
        return hashCode + (placeHolderModel != null ? placeHolderModel.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PlaceHolderModelWHModel_{data_PlaceHolderModel=" + this.data_PlaceHolderModel + "}" + super.toString();
    }
}
