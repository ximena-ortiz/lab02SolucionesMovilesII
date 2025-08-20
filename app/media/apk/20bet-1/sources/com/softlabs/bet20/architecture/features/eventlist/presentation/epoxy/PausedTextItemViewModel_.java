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
/* loaded from: classes5.dex */
public class PausedTextItemViewModel_ extends EpoxyModel<PausedTextItemView> implements GeneratedModel<PausedTextItemView>, PausedTextItemViewModelBuilder {
    private OnModelBoundListener<PausedTextItemViewModel_, PausedTextItemView> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PausedTextItemViewModel_, PausedTextItemView> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PausedTextItemViewModel_, PausedTextItemView> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PausedTextItemViewModel_, PausedTextItemView> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public /* bridge */ /* synthetic */ PausedTextItemViewModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PausedTextItemViewModel_, PausedTextItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public /* bridge */ /* synthetic */ PausedTextItemViewModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PausedTextItemViewModel_, PausedTextItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public /* bridge */ /* synthetic */ PausedTextItemViewModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PausedTextItemViewModel_, PausedTextItemView>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public /* bridge */ /* synthetic */ PausedTextItemViewModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PausedTextItemViewModel_, PausedTextItemView>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PausedTextItemView buildView(ViewGroup parent) {
        PausedTextItemView pausedTextItemView = new PausedTextItemView(parent.getContext());
        pausedTextItemView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return pausedTextItemView;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PausedTextItemView object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PausedTextItemView object) {
        super.bind((PausedTextItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PausedTextItemView object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PausedTextItemViewModel_)) {
            bind(object);
            return;
        }
        PausedTextItemViewModel_ pausedTextItemViewModel_ = (PausedTextItemViewModel_) previousModel;
        super.bind((PausedTextItemViewModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PausedTextItemView object, int position) {
        OnModelBoundListener<PausedTextItemViewModel_, PausedTextItemView> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public PausedTextItemViewModel_ onBind(OnModelBoundListener<PausedTextItemViewModel_, PausedTextItemView> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PausedTextItemView object) {
        super.unbind((PausedTextItemViewModel_) object);
        OnModelUnboundListener<PausedTextItemViewModel_, PausedTextItemView> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public PausedTextItemViewModel_ onUnbind(OnModelUnboundListener<PausedTextItemViewModel_, PausedTextItemView> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PausedTextItemView object) {
        OnModelVisibilityStateChangedListener<PausedTextItemViewModel_, PausedTextItemView> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public PausedTextItemViewModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PausedTextItemViewModel_, PausedTextItemView> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PausedTextItemView object) {
        OnModelVisibilityChangedListener<PausedTextItemViewModel_, PausedTextItemView> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    public PausedTextItemViewModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PausedTextItemViewModel_, PausedTextItemView> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: id */
    public PausedTextItemViewModel_ mo6776id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: id */
    public PausedTextItemViewModel_ mo6781id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: id */
    public PausedTextItemViewModel_ mo6777id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: id */
    public PausedTextItemViewModel_ mo6778id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: id */
    public PausedTextItemViewModel_ mo6780id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: id */
    public PausedTextItemViewModel_ mo6779id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PausedTextItemView> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.PausedTextItemViewModelBuilder
    /* renamed from: spanSizeOverride */
    public PausedTextItemViewModel_ mo6782spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PausedTextItemView> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PausedTextItemView> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PausedTextItemView> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PausedTextItemView> reset() {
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
        if ((o instanceof PausedTextItemViewModel_) && super.equals(o)) {
            PausedTextItemViewModel_ pausedTextItemViewModel_ = (PausedTextItemViewModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (pausedTextItemViewModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (pausedTextItemViewModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (pausedTextItemViewModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (pausedTextItemViewModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PausedTextItemViewModel_{}" + super.toString();
    }
}
