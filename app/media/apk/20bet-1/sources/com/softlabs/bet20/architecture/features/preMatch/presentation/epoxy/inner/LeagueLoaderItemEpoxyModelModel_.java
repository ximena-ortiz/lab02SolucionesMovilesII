package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner;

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
public class LeagueLoaderItemEpoxyModelModel_ extends EpoxyModel<LeagueLoaderItemEpoxyModel> implements GeneratedModel<LeagueLoaderItemEpoxyModel>, LeagueLoaderItemEpoxyModelModelBuilder {
    private OnModelBoundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ LeagueLoaderItemEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ LeagueLoaderItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ LeagueLoaderItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ LeagueLoaderItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LeagueLoaderItemEpoxyModel buildView(ViewGroup parent) {
        LeagueLoaderItemEpoxyModel leagueLoaderItemEpoxyModel = new LeagueLoaderItemEpoxyModel(parent.getContext());
        leagueLoaderItemEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return leagueLoaderItemEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LeagueLoaderItemEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LeagueLoaderItemEpoxyModel object) {
        super.bind((LeagueLoaderItemEpoxyModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LeagueLoaderItemEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LeagueLoaderItemEpoxyModelModel_)) {
            bind(object);
            return;
        }
        LeagueLoaderItemEpoxyModelModel_ leagueLoaderItemEpoxyModelModel_ = (LeagueLoaderItemEpoxyModelModel_) previousModel;
        super.bind((LeagueLoaderItemEpoxyModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LeagueLoaderItemEpoxyModel object, int position) {
        OnModelBoundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public LeagueLoaderItemEpoxyModelModel_ onBind(OnModelBoundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LeagueLoaderItemEpoxyModel object) {
        super.unbind((LeagueLoaderItemEpoxyModelModel_) object);
        OnModelUnboundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public LeagueLoaderItemEpoxyModelModel_ onUnbind(OnModelUnboundListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LeagueLoaderItemEpoxyModel object) {
        OnModelVisibilityStateChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public LeagueLoaderItemEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LeagueLoaderItemEpoxyModel object) {
        OnModelVisibilityChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    public LeagueLoaderItemEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LeagueLoaderItemEpoxyModelModel_, LeagueLoaderItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public LeagueLoaderItemEpoxyModelModel_ mo7003id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public LeagueLoaderItemEpoxyModelModel_ mo7008id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public LeagueLoaderItemEpoxyModelModel_ mo7004id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public LeagueLoaderItemEpoxyModelModel_ mo7005id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public LeagueLoaderItemEpoxyModelModel_ mo7007id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: id */
    public LeagueLoaderItemEpoxyModelModel_ mo7006id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueLoaderItemEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.LeagueLoaderItemEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public LeagueLoaderItemEpoxyModelModel_ mo7009spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueLoaderItemEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueLoaderItemEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueLoaderItemEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LeagueLoaderItemEpoxyModel> reset() {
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
        if ((o instanceof LeagueLoaderItemEpoxyModelModel_) && super.equals(o)) {
            LeagueLoaderItemEpoxyModelModel_ leagueLoaderItemEpoxyModelModel_ = (LeagueLoaderItemEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (leagueLoaderItemEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (leagueLoaderItemEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (leagueLoaderItemEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (leagueLoaderItemEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LeagueLoaderItemEpoxyModelModel_{}" + super.toString();
    }
}
