package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
/* loaded from: classes5.dex */
public class SmallLoaderModelModel_ extends EpoxyModel<SmallLoaderModel> implements GeneratedModel<SmallLoaderModel>, SmallLoaderModelModelBuilder {
    private OnModelBoundListener<SmallLoaderModelModel_, SmallLoaderModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<SmallLoaderModelModel_, SmallLoaderModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<SmallLoaderModelModel_, SmallLoaderModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<SmallLoaderModelModel_, SmallLoaderModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public /* bridge */ /* synthetic */ SmallLoaderModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<SmallLoaderModelModel_, SmallLoaderModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public /* bridge */ /* synthetic */ SmallLoaderModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<SmallLoaderModelModel_, SmallLoaderModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public /* bridge */ /* synthetic */ SmallLoaderModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<SmallLoaderModelModel_, SmallLoaderModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public /* bridge */ /* synthetic */ SmallLoaderModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<SmallLoaderModelModel_, SmallLoaderModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public SmallLoaderModel buildView(ViewGroup parent) {
        SmallLoaderModel smallLoaderModel = new SmallLoaderModel(parent.getContext());
        smallLoaderModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return smallLoaderModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final SmallLoaderModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SmallLoaderModel object) {
        super.bind((SmallLoaderModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SmallLoaderModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof SmallLoaderModelModel_)) {
            bind(object);
            return;
        }
        SmallLoaderModelModel_ smallLoaderModelModel_ = (SmallLoaderModelModel_) previousModel;
        super.bind((SmallLoaderModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final SmallLoaderModel object, int position) {
        OnModelBoundListener<SmallLoaderModelModel_, SmallLoaderModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public SmallLoaderModelModel_ onBind(OnModelBoundListener<SmallLoaderModelModel_, SmallLoaderModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(SmallLoaderModel object) {
        super.unbind((SmallLoaderModelModel_) object);
        OnModelUnboundListener<SmallLoaderModelModel_, SmallLoaderModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public SmallLoaderModelModel_ onUnbind(OnModelUnboundListener<SmallLoaderModelModel_, SmallLoaderModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final SmallLoaderModel object) {
        OnModelVisibilityStateChangedListener<SmallLoaderModelModel_, SmallLoaderModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public SmallLoaderModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SmallLoaderModelModel_, SmallLoaderModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final SmallLoaderModel object) {
        OnModelVisibilityChangedListener<SmallLoaderModelModel_, SmallLoaderModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    public SmallLoaderModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<SmallLoaderModelModel_, SmallLoaderModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: id */
    public SmallLoaderModelModel_ mo6722id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: id */
    public SmallLoaderModelModel_ mo6727id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: id */
    public SmallLoaderModelModel_ mo6723id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: id */
    public SmallLoaderModelModel_ mo6724id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: id */
    public SmallLoaderModelModel_ mo6726id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: id */
    public SmallLoaderModelModel_ mo6725id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SmallLoaderModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders.SmallLoaderModelModelBuilder
    /* renamed from: spanSizeOverride */
    public SmallLoaderModelModel_ mo6728spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SmallLoaderModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SmallLoaderModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SmallLoaderModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SmallLoaderModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof SmallLoaderModelModel_) && super.equals(o)) {
            SmallLoaderModelModel_ smallLoaderModelModel_ = (SmallLoaderModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (smallLoaderModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (smallLoaderModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (smallLoaderModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (smallLoaderModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "SmallLoaderModelModel_{}" + super.toString();
    }
}
