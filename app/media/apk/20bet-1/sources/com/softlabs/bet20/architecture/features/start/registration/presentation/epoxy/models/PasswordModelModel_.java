package com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models;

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
public class PasswordModelModel_ extends EpoxyModel<PasswordModel> implements GeneratedModel<PasswordModel>, PasswordModelModelBuilder {
    private OnModelBoundListener<PasswordModelModel_, PasswordModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PasswordModelModel_, PasswordModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PasswordModelModel_, PasswordModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PasswordModelModel_, PasswordModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public /* bridge */ /* synthetic */ PasswordModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PasswordModelModel_, PasswordModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public /* bridge */ /* synthetic */ PasswordModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PasswordModelModel_, PasswordModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public /* bridge */ /* synthetic */ PasswordModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PasswordModelModel_, PasswordModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public /* bridge */ /* synthetic */ PasswordModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PasswordModelModel_, PasswordModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PasswordModel buildView(ViewGroup parent) {
        PasswordModel passwordModel = new PasswordModel(parent.getContext());
        passwordModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return passwordModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PasswordModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PasswordModel object) {
        super.bind((PasswordModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PasswordModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PasswordModelModel_)) {
            bind(object);
            return;
        }
        PasswordModelModel_ passwordModelModel_ = (PasswordModelModel_) previousModel;
        super.bind((PasswordModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PasswordModel object, int position) {
        OnModelBoundListener<PasswordModelModel_, PasswordModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public PasswordModelModel_ onBind(OnModelBoundListener<PasswordModelModel_, PasswordModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PasswordModel object) {
        super.unbind((PasswordModelModel_) object);
        OnModelUnboundListener<PasswordModelModel_, PasswordModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public PasswordModelModel_ onUnbind(OnModelUnboundListener<PasswordModelModel_, PasswordModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PasswordModel object) {
        OnModelVisibilityStateChangedListener<PasswordModelModel_, PasswordModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public PasswordModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PasswordModelModel_, PasswordModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PasswordModel object) {
        OnModelVisibilityChangedListener<PasswordModelModel_, PasswordModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    public PasswordModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PasswordModelModel_, PasswordModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: id */
    public PasswordModelModel_ mo7078id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: id */
    public PasswordModelModel_ mo7083id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: id */
    public PasswordModelModel_ mo7079id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: id */
    public PasswordModelModel_ mo7080id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: id */
    public PasswordModelModel_ mo7082id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: id */
    public PasswordModelModel_ mo7081id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PasswordModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PasswordModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PasswordModelModel_ mo7084spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PasswordModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PasswordModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PasswordModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PasswordModel> reset() {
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
        if ((o instanceof PasswordModelModel_) && super.equals(o)) {
            PasswordModelModel_ passwordModelModel_ = (PasswordModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (passwordModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (passwordModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (passwordModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (passwordModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PasswordModelModel_{}" + super.toString();
    }
}
