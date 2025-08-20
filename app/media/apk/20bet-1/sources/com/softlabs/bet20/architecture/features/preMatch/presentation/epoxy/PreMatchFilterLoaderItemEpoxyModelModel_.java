package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
/* loaded from: classes6.dex */
public class PreMatchFilterLoaderItemEpoxyModelModel_ extends EpoxyModel<PreMatchFilterLoaderItemEpoxyModel> implements GeneratedModel<PreMatchFilterLoaderItemEpoxyModel>, PreMatchFilterLoaderItemEpoxyModelModelBuilder {
    private OnModelBoundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterLoaderItemEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterLoaderItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterLoaderItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterLoaderItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PreMatchFilterLoaderItemEpoxyModel buildView(ViewGroup parent) {
        PreMatchFilterLoaderItemEpoxyModel preMatchFilterLoaderItemEpoxyModel = new PreMatchFilterLoaderItemEpoxyModel(parent.getContext());
        preMatchFilterLoaderItemEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return preMatchFilterLoaderItemEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PreMatchFilterLoaderItemEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchFilterLoaderItemEpoxyModel object) {
        super.bind((PreMatchFilterLoaderItemEpoxyModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchFilterLoaderItemEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PreMatchFilterLoaderItemEpoxyModelModel_)) {
            bind(object);
            return;
        }
        PreMatchFilterLoaderItemEpoxyModelModel_ preMatchFilterLoaderItemEpoxyModelModel_ = (PreMatchFilterLoaderItemEpoxyModelModel_) previousModel;
        super.bind((PreMatchFilterLoaderItemEpoxyModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PreMatchFilterLoaderItemEpoxyModel object, int position) {
        OnModelBoundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public PreMatchFilterLoaderItemEpoxyModelModel_ onBind(OnModelBoundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PreMatchFilterLoaderItemEpoxyModel object) {
        super.unbind((PreMatchFilterLoaderItemEpoxyModelModel_) object);
        OnModelUnboundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public PreMatchFilterLoaderItemEpoxyModelModel_ onUnbind(OnModelUnboundListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PreMatchFilterLoaderItemEpoxyModel object) {
        OnModelVisibilityStateChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public PreMatchFilterLoaderItemEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PreMatchFilterLoaderItemEpoxyModel object) {
        OnModelVisibilityChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    public PreMatchFilterLoaderItemEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchFilterLoaderItemEpoxyModelModel_, PreMatchFilterLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6971id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6976id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6972id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6973id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6975id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6974id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterLoaderItemEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterLoaderItemEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PreMatchFilterLoaderItemEpoxyModelModel_ mo6977spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterLoaderItemEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterLoaderItemEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterLoaderItemEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterLoaderItemEpoxyModel> reset() {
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
        if ((o instanceof PreMatchFilterLoaderItemEpoxyModelModel_) && super.equals(o)) {
            PreMatchFilterLoaderItemEpoxyModelModel_ preMatchFilterLoaderItemEpoxyModelModel_ = (PreMatchFilterLoaderItemEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (preMatchFilterLoaderItemEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (preMatchFilterLoaderItemEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (preMatchFilterLoaderItemEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (preMatchFilterLoaderItemEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PreMatchFilterLoaderItemEpoxyModelModel_{}" + super.toString();
    }
}
