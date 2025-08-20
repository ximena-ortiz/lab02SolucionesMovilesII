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
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationFieldModel;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
/* loaded from: classes6.dex */
public class IdSwitchModelModel_ extends EpoxyModel<IdSwitchModel> implements GeneratedModel<IdSwitchModel>, IdSwitchModelModelBuilder {
    private RegistrationFieldModel data_RegistrationFieldModel;
    private String error_String;
    private OnModelBoundListener<IdSwitchModelModel_, IdSwitchModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<IdSwitchModelModel_, IdSwitchModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<IdSwitchModelModel_, IdSwitchModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<IdSwitchModelModel_, IdSwitchModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(4);
    private Function1<? super Boolean, Unit> action_Function1 = null;
    private boolean checked_Boolean = false;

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

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public /* bridge */ /* synthetic */ IdSwitchModelModelBuilder action(Function1 action) {
        return action((Function1<? super Boolean, Unit>) action);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public /* bridge */ /* synthetic */ IdSwitchModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<IdSwitchModelModel_, IdSwitchModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public /* bridge */ /* synthetic */ IdSwitchModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<IdSwitchModelModel_, IdSwitchModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public /* bridge */ /* synthetic */ IdSwitchModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<IdSwitchModelModel_, IdSwitchModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public /* bridge */ /* synthetic */ IdSwitchModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<IdSwitchModelModel_, IdSwitchModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setData");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setError");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public IdSwitchModel buildView(ViewGroup parent) {
        IdSwitchModel idSwitchModel = new IdSwitchModel(parent.getContext());
        idSwitchModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return idSwitchModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final IdSwitchModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final IdSwitchModel object) {
        super.bind((IdSwitchModelModel_) object);
        object.setAction(this.action_Function1);
        object.setData(this.data_RegistrationFieldModel);
        object.setError(this.error_String);
        object.setChecked(this.checked_Boolean);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final IdSwitchModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof IdSwitchModelModel_)) {
            bind(object);
            return;
        }
        IdSwitchModelModel_ idSwitchModelModel_ = (IdSwitchModelModel_) previousModel;
        super.bind((IdSwitchModelModel_) object);
        Function1<? super Boolean, Unit> function1 = this.action_Function1;
        if (function1 == null ? idSwitchModelModel_.action_Function1 != null : !function1.equals(idSwitchModelModel_.action_Function1)) {
            object.setAction(this.action_Function1);
        }
        RegistrationFieldModel registrationFieldModel = this.data_RegistrationFieldModel;
        if (registrationFieldModel == null ? idSwitchModelModel_.data_RegistrationFieldModel != null : !registrationFieldModel.equals(idSwitchModelModel_.data_RegistrationFieldModel)) {
            object.setData(this.data_RegistrationFieldModel);
        }
        String str = this.error_String;
        if (str == null ? idSwitchModelModel_.error_String != null : !str.equals(idSwitchModelModel_.error_String)) {
            object.setError(this.error_String);
        }
        boolean z = this.checked_Boolean;
        if (z != idSwitchModelModel_.checked_Boolean) {
            object.setChecked(z);
        }
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final IdSwitchModel object, int position) {
        OnModelBoundListener<IdSwitchModelModel_, IdSwitchModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ onBind(OnModelBoundListener<IdSwitchModelModel_, IdSwitchModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(IdSwitchModel object) {
        super.unbind((IdSwitchModelModel_) object);
        OnModelUnboundListener<IdSwitchModelModel_, IdSwitchModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ onUnbind(OnModelUnboundListener<IdSwitchModelModel_, IdSwitchModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final IdSwitchModel object) {
        OnModelVisibilityStateChangedListener<IdSwitchModelModel_, IdSwitchModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<IdSwitchModelModel_, IdSwitchModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final IdSwitchModel object) {
        OnModelVisibilityChangedListener<IdSwitchModelModel_, IdSwitchModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<IdSwitchModelModel_, IdSwitchModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ action(Function1<? super Boolean, Unit> action) {
        onMutation();
        this.action_Function1 = action;
        return this;
    }

    public Function1<? super Boolean, Unit> action() {
        return this.action_Function1;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ checked(boolean checked) {
        onMutation();
        this.checked_Boolean = checked;
        return this;
    }

    public boolean checked() {
        return this.checked_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ data(RegistrationFieldModel data) {
        if (data == null) {
            throw new IllegalArgumentException("data cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.data_RegistrationFieldModel = data;
        return this;
    }

    public RegistrationFieldModel data() {
        return this.data_RegistrationFieldModel;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    public IdSwitchModelModel_ error(String error) {
        if (error == null) {
            throw new IllegalArgumentException("error cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        onMutation();
        this.error_String = error;
        return this;
    }

    public String error() {
        return this.error_String;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: id */
    public IdSwitchModelModel_ mo7063id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: id */
    public IdSwitchModelModel_ mo7068id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: id */
    public IdSwitchModelModel_ mo7064id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: id */
    public IdSwitchModelModel_ mo7065id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: id */
    public IdSwitchModelModel_ mo7067id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: id */
    public IdSwitchModelModel_ mo7066id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<IdSwitchModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.IdSwitchModelModelBuilder
    /* renamed from: spanSizeOverride */
    public IdSwitchModelModel_ mo7069spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<IdSwitchModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<IdSwitchModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<IdSwitchModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<IdSwitchModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.action_Function1 = null;
        this.checked_Boolean = false;
        this.data_RegistrationFieldModel = null;
        this.error_String = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof IdSwitchModelModel_) && super.equals(o)) {
            IdSwitchModelModel_ idSwitchModelModel_ = (IdSwitchModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (idSwitchModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (idSwitchModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (idSwitchModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (idSwitchModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            Function1<? super Boolean, Unit> function1 = this.action_Function1;
            if (function1 == null ? idSwitchModelModel_.action_Function1 == null : function1.equals(idSwitchModelModel_.action_Function1)) {
                if (this.checked_Boolean != idSwitchModelModel_.checked_Boolean) {
                    return false;
                }
                RegistrationFieldModel registrationFieldModel = this.data_RegistrationFieldModel;
                if (registrationFieldModel == null ? idSwitchModelModel_.data_RegistrationFieldModel == null : registrationFieldModel.equals(idSwitchModelModel_.data_RegistrationFieldModel)) {
                    String str = this.error_String;
                    String str2 = idSwitchModelModel_.error_String;
                    return str == null ? str2 == null : str.equals(str2);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        Function1<? super Boolean, Unit> function1 = this.action_Function1;
        int hashCode2 = (((hashCode + (function1 != null ? function1.hashCode() : 0)) * 31) + (this.checked_Boolean ? 1 : 0)) * 31;
        RegistrationFieldModel registrationFieldModel = this.data_RegistrationFieldModel;
        int hashCode3 = (hashCode2 + (registrationFieldModel != null ? registrationFieldModel.hashCode() : 0)) * 31;
        String str = this.error_String;
        return hashCode3 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "IdSwitchModelModel_{checked_Boolean=" + this.checked_Boolean + ", data_RegistrationFieldModel=" + this.data_RegistrationFieldModel + ", error_String=" + this.error_String + "}" + super.toString();
    }
}
