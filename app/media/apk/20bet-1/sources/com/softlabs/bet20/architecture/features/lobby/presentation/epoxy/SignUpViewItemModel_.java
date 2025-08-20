package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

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
/* loaded from: classes6.dex */
public class SignUpViewItemModel_ extends EpoxyModel<SignUpViewItem> implements GeneratedModel<SignUpViewItem>, SignUpViewItemModelBuilder {
    private OnModelBoundListener<SignUpViewItemModel_, SignUpViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<SignUpViewItemModel_, SignUpViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<SignUpViewItemModel_, SignUpViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<SignUpViewItemModel_, SignUpViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private boolean description_Boolean = false;
    private Function0<Unit> clickAction_Function0 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public /* bridge */ /* synthetic */ SignUpViewItemModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public /* bridge */ /* synthetic */ SignUpViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<SignUpViewItemModel_, SignUpViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public /* bridge */ /* synthetic */ SignUpViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<SignUpViewItemModel_, SignUpViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public /* bridge */ /* synthetic */ SignUpViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<SignUpViewItemModel_, SignUpViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public /* bridge */ /* synthetic */ SignUpViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<SignUpViewItemModel_, SignUpViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public SignUpViewItem buildView(ViewGroup parent) {
        SignUpViewItem signUpViewItem = new SignUpViewItem(parent.getContext());
        signUpViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return signUpViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final SignUpViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SignUpViewItem object) {
        super.bind((SignUpViewItemModel_) object);
        object.setClickAction(this.clickAction_Function0);
        object.setDescription(this.description_Boolean);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final SignUpViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof SignUpViewItemModel_)) {
            bind(object);
            return;
        }
        SignUpViewItemModel_ signUpViewItemModel_ = (SignUpViewItemModel_) previousModel;
        super.bind((SignUpViewItemModel_) object);
        Function0<Unit> function0 = this.clickAction_Function0;
        if (function0 == null ? signUpViewItemModel_.clickAction_Function0 != null : !function0.equals(signUpViewItemModel_.clickAction_Function0)) {
            object.setClickAction(this.clickAction_Function0);
        }
        boolean z = this.description_Boolean;
        if (z != signUpViewItemModel_.description_Boolean) {
            object.setDescription(z);
        }
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final SignUpViewItem object, int position) {
        OnModelBoundListener<SignUpViewItemModel_, SignUpViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public SignUpViewItemModel_ onBind(OnModelBoundListener<SignUpViewItemModel_, SignUpViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(SignUpViewItem object) {
        super.unbind((SignUpViewItemModel_) object);
        OnModelUnboundListener<SignUpViewItemModel_, SignUpViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public SignUpViewItemModel_ onUnbind(OnModelUnboundListener<SignUpViewItemModel_, SignUpViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final SignUpViewItem object) {
        OnModelVisibilityStateChangedListener<SignUpViewItemModel_, SignUpViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public SignUpViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SignUpViewItemModel_, SignUpViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final SignUpViewItem object) {
        OnModelVisibilityChangedListener<SignUpViewItemModel_, SignUpViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public SignUpViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<SignUpViewItemModel_, SignUpViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public SignUpViewItemModel_ description(boolean description) {
        onMutation();
        this.description_Boolean = description;
        return this;
    }

    public boolean description() {
        return this.description_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    public SignUpViewItemModel_ clickAction(Function0<Unit> clickAction) {
        onMutation();
        this.clickAction_Function0 = clickAction;
        return this;
    }

    public Function0<Unit> clickAction() {
        return this.clickAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: id */
    public SignUpViewItemModel_ mo6906id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: id */
    public SignUpViewItemModel_ mo6911id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: id */
    public SignUpViewItemModel_ mo6907id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: id */
    public SignUpViewItemModel_ mo6908id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: id */
    public SignUpViewItemModel_ mo6910id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: id */
    public SignUpViewItemModel_ mo6909id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SignUpViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SignUpViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public SignUpViewItemModel_ mo6912spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SignUpViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SignUpViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SignUpViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<SignUpViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.description_Boolean = false;
        this.clickAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof SignUpViewItemModel_) && super.equals(o)) {
            SignUpViewItemModel_ signUpViewItemModel_ = (SignUpViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (signUpViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (signUpViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (signUpViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) == (signUpViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null) && this.description_Boolean == signUpViewItemModel_.description_Boolean) {
                Function0<Unit> function0 = this.clickAction_Function0;
                Function0<Unit> function02 = signUpViewItemModel_.clickAction_Function0;
                return function0 == null ? function02 == null : function0.equals(function02);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31) + (this.description_Boolean ? 1 : 0)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        return hashCode + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "SignUpViewItemModel_{description_Boolean=" + this.description_Boolean + "}" + super.toString();
    }
}
