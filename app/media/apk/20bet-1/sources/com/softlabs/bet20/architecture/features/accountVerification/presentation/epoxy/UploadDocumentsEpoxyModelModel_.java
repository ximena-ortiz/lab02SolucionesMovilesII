package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class UploadDocumentsEpoxyModelModel_ extends EpoxyModel<UploadDocumentsEpoxyModel> implements GeneratedModel<UploadDocumentsEpoxyModel>, UploadDocumentsEpoxyModelModelBuilder {
    private Function0<Unit> clickUploadAction_Function0 = null;
    private OnModelBoundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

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

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ UploadDocumentsEpoxyModelModelBuilder clickUploadAction(Function0 clickUploadAction) {
        return clickUploadAction((Function0<Unit>) clickUploadAction);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ UploadDocumentsEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ UploadDocumentsEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ UploadDocumentsEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ UploadDocumentsEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public UploadDocumentsEpoxyModel buildView(ViewGroup parent) {
        UploadDocumentsEpoxyModel uploadDocumentsEpoxyModel = new UploadDocumentsEpoxyModel(parent.getContext());
        uploadDocumentsEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return uploadDocumentsEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final UploadDocumentsEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final UploadDocumentsEpoxyModel object) {
        super.bind((UploadDocumentsEpoxyModelModel_) object);
        object.setClickUploadAction(this.clickUploadAction_Function0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final UploadDocumentsEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof UploadDocumentsEpoxyModelModel_)) {
            bind(object);
            return;
        }
        super.bind((UploadDocumentsEpoxyModelModel_) object);
        Function0<Unit> function0 = this.clickUploadAction_Function0;
        Function0<Unit> function02 = ((UploadDocumentsEpoxyModelModel_) previousModel).clickUploadAction_Function0;
        if (function0 != null) {
            if (function0.equals(function02)) {
                return;
            }
        } else if (function02 == null) {
            return;
        }
        object.setClickUploadAction(this.clickUploadAction_Function0);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final UploadDocumentsEpoxyModel object, int position) {
        OnModelBoundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public UploadDocumentsEpoxyModelModel_ onBind(OnModelBoundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(UploadDocumentsEpoxyModel object) {
        super.unbind((UploadDocumentsEpoxyModelModel_) object);
        OnModelUnboundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickUploadAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public UploadDocumentsEpoxyModelModel_ onUnbind(OnModelUnboundListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final UploadDocumentsEpoxyModel object) {
        OnModelVisibilityStateChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public UploadDocumentsEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final UploadDocumentsEpoxyModel object) {
        OnModelVisibilityChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public UploadDocumentsEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<UploadDocumentsEpoxyModelModel_, UploadDocumentsEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    public UploadDocumentsEpoxyModelModel_ clickUploadAction(Function0<Unit> clickUploadAction) {
        onMutation();
        this.clickUploadAction_Function0 = clickUploadAction;
        return this;
    }

    public Function0<Unit> clickUploadAction() {
        return this.clickUploadAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: id */
    public UploadDocumentsEpoxyModelModel_ mo6664id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: id */
    public UploadDocumentsEpoxyModelModel_ mo6669id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: id */
    public UploadDocumentsEpoxyModelModel_ mo6665id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: id */
    public UploadDocumentsEpoxyModelModel_ mo6666id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: id */
    public UploadDocumentsEpoxyModelModel_ mo6668id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: id */
    public UploadDocumentsEpoxyModelModel_ mo6667id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UploadDocumentsEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.UploadDocumentsEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public UploadDocumentsEpoxyModelModel_ mo6670spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UploadDocumentsEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UploadDocumentsEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UploadDocumentsEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<UploadDocumentsEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.clickUploadAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof UploadDocumentsEpoxyModelModel_) && super.equals(o)) {
            UploadDocumentsEpoxyModelModel_ uploadDocumentsEpoxyModelModel_ = (UploadDocumentsEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (uploadDocumentsEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (uploadDocumentsEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (uploadDocumentsEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (uploadDocumentsEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            Function0<Unit> function0 = this.clickUploadAction_Function0;
            Function0<Unit> function02 = uploadDocumentsEpoxyModelModel_.clickUploadAction_Function0;
            return function0 == null ? function02 == null : function0.equals(function02);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        Function0<Unit> function0 = this.clickUploadAction_Function0;
        return hashCode + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "UploadDocumentsEpoxyModelModel_{}" + super.toString();
    }
}
