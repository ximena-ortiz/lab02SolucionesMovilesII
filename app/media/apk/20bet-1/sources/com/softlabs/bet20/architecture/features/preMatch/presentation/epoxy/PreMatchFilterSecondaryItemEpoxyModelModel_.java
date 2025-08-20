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
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterNameData;
import java.util.BitSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes6.dex */
public class PreMatchFilterSecondaryItemEpoxyModelModel_ extends EpoxyModel<PreMatchFilterSecondaryItemEpoxyModel> implements GeneratedModel<PreMatchFilterSecondaryItemEpoxyModel>, PreMatchFilterSecondaryItemEpoxyModelModelBuilder {
    private OnModelBoundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private PreMatchFilterNameData text_PreMatchFilterNameData;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(4);
    private boolean isSelected_Boolean = false;
    private Function0<Unit> clickListener_Function0 = null;
    private boolean isEnable_Boolean = false;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterSecondaryItemEpoxyModelModelBuilder clickListener(Function0 clickListener) {
        return clickListener((Function0<Unit>) clickListener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterSecondaryItemEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterSecondaryItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterSecondaryItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterSecondaryItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setText");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PreMatchFilterSecondaryItemEpoxyModel buildView(ViewGroup parent) {
        PreMatchFilterSecondaryItemEpoxyModel preMatchFilterSecondaryItemEpoxyModel = new PreMatchFilterSecondaryItemEpoxyModel(parent.getContext());
        preMatchFilterSecondaryItemEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return preMatchFilterSecondaryItemEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PreMatchFilterSecondaryItemEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchFilterSecondaryItemEpoxyModel object) {
        super.bind((PreMatchFilterSecondaryItemEpoxyModelModel_) object);
        object.setClickListener(this.clickListener_Function0);
        object.setIsSelected(this.isSelected_Boolean);
        object.setIsEnable(this.isEnable_Boolean);
        object.setText(this.text_PreMatchFilterNameData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchFilterSecondaryItemEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PreMatchFilterSecondaryItemEpoxyModelModel_)) {
            bind(object);
            return;
        }
        PreMatchFilterSecondaryItemEpoxyModelModel_ preMatchFilterSecondaryItemEpoxyModelModel_ = (PreMatchFilterSecondaryItemEpoxyModelModel_) previousModel;
        super.bind((PreMatchFilterSecondaryItemEpoxyModelModel_) object);
        Function0<Unit> function0 = this.clickListener_Function0;
        if (function0 == null ? preMatchFilterSecondaryItemEpoxyModelModel_.clickListener_Function0 != null : !function0.equals(preMatchFilterSecondaryItemEpoxyModelModel_.clickListener_Function0)) {
            object.setClickListener(this.clickListener_Function0);
        }
        boolean z = this.isSelected_Boolean;
        if (z != preMatchFilterSecondaryItemEpoxyModelModel_.isSelected_Boolean) {
            object.setIsSelected(z);
        }
        boolean z2 = this.isEnable_Boolean;
        if (z2 != preMatchFilterSecondaryItemEpoxyModelModel_.isEnable_Boolean) {
            object.setIsEnable(z2);
        }
        PreMatchFilterNameData preMatchFilterNameData = this.text_PreMatchFilterNameData;
        PreMatchFilterNameData preMatchFilterNameData2 = preMatchFilterSecondaryItemEpoxyModelModel_.text_PreMatchFilterNameData;
        if (preMatchFilterNameData != null) {
            if (preMatchFilterNameData.equals(preMatchFilterNameData2)) {
                return;
            }
        } else if (preMatchFilterNameData2 == null) {
            return;
        }
        object.setText(this.text_PreMatchFilterNameData);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PreMatchFilterSecondaryItemEpoxyModel object, int position) {
        OnModelBoundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ onBind(OnModelBoundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PreMatchFilterSecondaryItemEpoxyModel object) {
        super.unbind((PreMatchFilterSecondaryItemEpoxyModelModel_) object);
        OnModelUnboundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickListener(null);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ onUnbind(OnModelUnboundListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PreMatchFilterSecondaryItemEpoxyModel object) {
        OnModelVisibilityStateChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PreMatchFilterSecondaryItemEpoxyModel object) {
        OnModelVisibilityChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchFilterSecondaryItemEpoxyModelModel_, PreMatchFilterSecondaryItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ text(PreMatchFilterNameData text) {
        if (text == null) {
            throw new IllegalArgumentException("text cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.text_PreMatchFilterNameData = text;
        return this;
    }

    public PreMatchFilterNameData text() {
        return this.text_PreMatchFilterNameData;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ isSelected(boolean isSelected) {
        onMutation();
        this.isSelected_Boolean = isSelected;
        return this;
    }

    public boolean isSelected() {
        return this.isSelected_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ clickListener(Function0<Unit> clickListener) {
        onMutation();
        this.clickListener_Function0 = clickListener;
        return this;
    }

    public Function0<Unit> clickListener() {
        return this.clickListener_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    public PreMatchFilterSecondaryItemEpoxyModelModel_ isEnable(boolean isEnable) {
        onMutation();
        this.isEnable_Boolean = isEnable;
        return this;
    }

    public boolean isEnable() {
        return this.isEnable_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6987id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6992id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6988id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6989id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6991id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6990id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterSecondaryItemEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterSecondaryItemEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PreMatchFilterSecondaryItemEpoxyModelModel_ mo6993spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterSecondaryItemEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterSecondaryItemEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterSecondaryItemEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterSecondaryItemEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.text_PreMatchFilterNameData = null;
        this.isSelected_Boolean = false;
        this.clickListener_Function0 = null;
        this.isEnable_Boolean = false;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof PreMatchFilterSecondaryItemEpoxyModelModel_) && super.equals(o)) {
            PreMatchFilterSecondaryItemEpoxyModelModel_ preMatchFilterSecondaryItemEpoxyModelModel_ = (PreMatchFilterSecondaryItemEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (preMatchFilterSecondaryItemEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (preMatchFilterSecondaryItemEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (preMatchFilterSecondaryItemEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (preMatchFilterSecondaryItemEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            PreMatchFilterNameData preMatchFilterNameData = this.text_PreMatchFilterNameData;
            if (preMatchFilterNameData == null ? preMatchFilterSecondaryItemEpoxyModelModel_.text_PreMatchFilterNameData == null : preMatchFilterNameData.equals(preMatchFilterSecondaryItemEpoxyModelModel_.text_PreMatchFilterNameData)) {
                if (this.isSelected_Boolean != preMatchFilterSecondaryItemEpoxyModelModel_.isSelected_Boolean) {
                    return false;
                }
                Function0<Unit> function0 = this.clickListener_Function0;
                if (function0 == null ? preMatchFilterSecondaryItemEpoxyModelModel_.clickListener_Function0 == null : function0.equals(preMatchFilterSecondaryItemEpoxyModelModel_.clickListener_Function0)) {
                    return this.isEnable_Boolean == preMatchFilterSecondaryItemEpoxyModelModel_.isEnable_Boolean;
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
        PreMatchFilterNameData preMatchFilterNameData = this.text_PreMatchFilterNameData;
        int hashCode2 = (((hashCode + (preMatchFilterNameData != null ? preMatchFilterNameData.hashCode() : 0)) * 31) + (this.isSelected_Boolean ? 1 : 0)) * 31;
        Function0<Unit> function0 = this.clickListener_Function0;
        return ((hashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31) + (this.isEnable_Boolean ? 1 : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PreMatchFilterSecondaryItemEpoxyModelModel_{text_PreMatchFilterNameData=" + this.text_PreMatchFilterNameData + ", isSelected_Boolean=" + this.isSelected_Boolean + ", isEnable_Boolean=" + this.isEnable_Boolean + "}" + super.toString();
    }
}
