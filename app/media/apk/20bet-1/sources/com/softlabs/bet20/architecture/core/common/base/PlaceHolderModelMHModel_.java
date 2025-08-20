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
public class PlaceHolderModelMHModel_ extends EpoxyModel<PlaceHolderModelMH> implements GeneratedModel<PlaceHolderModelMH>, PlaceHolderModelMHModelBuilder {
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(1);
    private PlaceHolderModel data_PlaceHolderModel;
    private OnModelBoundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelMHModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelMHModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelMHModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public /* bridge */ /* synthetic */ PlaceHolderModelMHModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH>) listener);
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
    public PlaceHolderModelMH buildView(ViewGroup parent) {
        PlaceHolderModelMH placeHolderModelMH = new PlaceHolderModelMH(parent.getContext());
        placeHolderModelMH.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return placeHolderModelMH;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PlaceHolderModelMH object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PlaceHolderModelMH object) {
        super.bind((PlaceHolderModelMHModel_) object);
        object.setData(this.data_PlaceHolderModel);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PlaceHolderModelMH object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PlaceHolderModelMHModel_)) {
            bind(object);
            return;
        }
        super.bind((PlaceHolderModelMHModel_) object);
        PlaceHolderModel placeHolderModel = this.data_PlaceHolderModel;
        PlaceHolderModel placeHolderModel2 = ((PlaceHolderModelMHModel_) previousModel).data_PlaceHolderModel;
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
    public void handlePostBind(final PlaceHolderModelMH object, int position) {
        OnModelBoundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public PlaceHolderModelMHModel_ onBind(OnModelBoundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PlaceHolderModelMH object) {
        super.unbind((PlaceHolderModelMHModel_) object);
        OnModelUnboundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public PlaceHolderModelMHModel_ onUnbind(OnModelUnboundListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PlaceHolderModelMH object) {
        OnModelVisibilityStateChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public PlaceHolderModelMHModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PlaceHolderModelMH object) {
        OnModelVisibilityChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public PlaceHolderModelMHModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PlaceHolderModelMHModel_, PlaceHolderModelMH> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    public PlaceHolderModelMHModel_ data(PlaceHolderModel data) {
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

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelMHModel_ mo6594id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelMHModel_ mo6599id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelMHModel_ mo6595id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelMHModel_ mo6596id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelMHModel_ mo6598id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: id */
    public PlaceHolderModelMHModel_ mo6597id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelMH> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.PlaceHolderModelMHModelBuilder
    /* renamed from: spanSizeOverride */
    public PlaceHolderModelMHModel_ mo6600spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelMH> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelMH> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelMH> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PlaceHolderModelMH> reset() {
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
        if ((o instanceof PlaceHolderModelMHModel_) && super.equals(o)) {
            PlaceHolderModelMHModel_ placeHolderModelMHModel_ = (PlaceHolderModelMHModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (placeHolderModelMHModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (placeHolderModelMHModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (placeHolderModelMHModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (placeHolderModelMHModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            PlaceHolderModel placeHolderModel = this.data_PlaceHolderModel;
            PlaceHolderModel placeHolderModel2 = placeHolderModelMHModel_.data_PlaceHolderModel;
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
        return "PlaceHolderModelMHModel_{data_PlaceHolderModel=" + this.data_PlaceHolderModel + "}" + super.toString();
    }
}
