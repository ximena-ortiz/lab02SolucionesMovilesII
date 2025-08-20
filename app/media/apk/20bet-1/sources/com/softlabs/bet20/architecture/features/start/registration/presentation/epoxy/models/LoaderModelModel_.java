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
public class LoaderModelModel_ extends EpoxyModel<LoaderModel> implements GeneratedModel<LoaderModel>, LoaderModelModelBuilder {
    private OnModelBoundListener<LoaderModelModel_, LoaderModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<LoaderModelModel_, LoaderModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<LoaderModelModel_, LoaderModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<LoaderModelModel_, LoaderModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public /* bridge */ /* synthetic */ LoaderModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<LoaderModelModel_, LoaderModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public /* bridge */ /* synthetic */ LoaderModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<LoaderModelModel_, LoaderModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public /* bridge */ /* synthetic */ LoaderModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<LoaderModelModel_, LoaderModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public /* bridge */ /* synthetic */ LoaderModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<LoaderModelModel_, LoaderModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public LoaderModel buildView(ViewGroup parent) {
        LoaderModel loaderModel = new LoaderModel(parent.getContext());
        loaderModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        return loaderModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final LoaderModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderModel object) {
        super.bind((LoaderModelModel_) object);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final LoaderModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof LoaderModelModel_)) {
            bind(object);
            return;
        }
        LoaderModelModel_ loaderModelModel_ = (LoaderModelModel_) previousModel;
        super.bind((LoaderModelModel_) object);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final LoaderModel object, int position) {
        OnModelBoundListener<LoaderModelModel_, LoaderModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public LoaderModelModel_ onBind(OnModelBoundListener<LoaderModelModel_, LoaderModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(LoaderModel object) {
        super.unbind((LoaderModelModel_) object);
        OnModelUnboundListener<LoaderModelModel_, LoaderModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public LoaderModelModel_ onUnbind(OnModelUnboundListener<LoaderModelModel_, LoaderModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final LoaderModel object) {
        OnModelVisibilityStateChangedListener<LoaderModelModel_, LoaderModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public LoaderModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<LoaderModelModel_, LoaderModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final LoaderModel object) {
        OnModelVisibilityChangedListener<LoaderModelModel_, LoaderModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    public LoaderModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<LoaderModelModel_, LoaderModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: id */
    public LoaderModelModel_ mo7070id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: id */
    public LoaderModelModel_ mo7075id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: id */
    public LoaderModelModel_ mo7071id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: id */
    public LoaderModelModel_ mo7072id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: id */
    public LoaderModelModel_ mo7074id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: id */
    public LoaderModelModel_ mo7073id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.LoaderModelModelBuilder
    /* renamed from: spanSizeOverride */
    public LoaderModelModel_ mo7076spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<LoaderModel> reset() {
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
        if ((o instanceof LoaderModelModel_) && super.equals(o)) {
            LoaderModelModel_ loaderModelModel_ = (LoaderModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (loaderModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (loaderModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (loaderModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            return (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (loaderModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        return (((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "LoaderModelModel_{}" + super.toString();
    }
}
