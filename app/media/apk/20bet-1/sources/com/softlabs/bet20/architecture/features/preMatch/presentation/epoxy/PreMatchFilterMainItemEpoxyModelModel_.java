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
public class PreMatchFilterMainItemEpoxyModelModel_ extends EpoxyModel<PreMatchFilterMainItemEpoxyModel> implements GeneratedModel<PreMatchFilterMainItemEpoxyModel>, PreMatchFilterMainItemEpoxyModelModelBuilder {
    private OnModelBoundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private PreMatchFilterNameData text_PreMatchFilterNameData;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(3);
    private boolean isSelected_Boolean = false;
    private Function0<Unit> clickListener_Function0 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterMainItemEpoxyModelModelBuilder clickListener(Function0 clickListener) {
        return clickListener((Function0<Unit>) clickListener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterMainItemEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterMainItemEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterMainItemEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PreMatchFilterMainItemEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel>) listener);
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
    public PreMatchFilterMainItemEpoxyModel buildView(ViewGroup parent) {
        PreMatchFilterMainItemEpoxyModel preMatchFilterMainItemEpoxyModel = new PreMatchFilterMainItemEpoxyModel(parent.getContext());
        preMatchFilterMainItemEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        return preMatchFilterMainItemEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PreMatchFilterMainItemEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchFilterMainItemEpoxyModel object) {
        super.bind((PreMatchFilterMainItemEpoxyModelModel_) object);
        object.setClickListener(this.clickListener_Function0);
        object.setIsSelected(this.isSelected_Boolean);
        object.setText(this.text_PreMatchFilterNameData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PreMatchFilterMainItemEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PreMatchFilterMainItemEpoxyModelModel_)) {
            bind(object);
            return;
        }
        PreMatchFilterMainItemEpoxyModelModel_ preMatchFilterMainItemEpoxyModelModel_ = (PreMatchFilterMainItemEpoxyModelModel_) previousModel;
        super.bind((PreMatchFilterMainItemEpoxyModelModel_) object);
        Function0<Unit> function0 = this.clickListener_Function0;
        if (function0 == null ? preMatchFilterMainItemEpoxyModelModel_.clickListener_Function0 != null : !function0.equals(preMatchFilterMainItemEpoxyModelModel_.clickListener_Function0)) {
            object.setClickListener(this.clickListener_Function0);
        }
        boolean z = this.isSelected_Boolean;
        if (z != preMatchFilterMainItemEpoxyModelModel_.isSelected_Boolean) {
            object.setIsSelected(z);
        }
        PreMatchFilterNameData preMatchFilterNameData = this.text_PreMatchFilterNameData;
        PreMatchFilterNameData preMatchFilterNameData2 = preMatchFilterMainItemEpoxyModelModel_.text_PreMatchFilterNameData;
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
    public void handlePostBind(final PreMatchFilterMainItemEpoxyModel object, int position) {
        OnModelBoundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ onBind(OnModelBoundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PreMatchFilterMainItemEpoxyModel object) {
        super.unbind((PreMatchFilterMainItemEpoxyModelModel_) object);
        OnModelUnboundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickListener(null);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ onUnbind(OnModelUnboundListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PreMatchFilterMainItemEpoxyModel object) {
        OnModelVisibilityStateChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PreMatchFilterMainItemEpoxyModel object) {
        OnModelVisibilityChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PreMatchFilterMainItemEpoxyModelModel_, PreMatchFilterMainItemEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ text(PreMatchFilterNameData text) {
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

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ isSelected(boolean isSelected) {
        onMutation();
        this.isSelected_Boolean = isSelected;
        return this;
    }

    public boolean isSelected() {
        return this.isSelected_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    public PreMatchFilterMainItemEpoxyModelModel_ clickListener(Function0<Unit> clickListener) {
        onMutation();
        this.clickListener_Function0 = clickListener;
        return this;
    }

    public Function0<Unit> clickListener() {
        return this.clickListener_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6979id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6984id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6980id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6981id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6983id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: id */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6982id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterMainItemEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFilterMainItemEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PreMatchFilterMainItemEpoxyModelModel_ mo6985spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterMainItemEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterMainItemEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterMainItemEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PreMatchFilterMainItemEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.text_PreMatchFilterNameData = null;
        this.isSelected_Boolean = false;
        this.clickListener_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof PreMatchFilterMainItemEpoxyModelModel_) && super.equals(o)) {
            PreMatchFilterMainItemEpoxyModelModel_ preMatchFilterMainItemEpoxyModelModel_ = (PreMatchFilterMainItemEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (preMatchFilterMainItemEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (preMatchFilterMainItemEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (preMatchFilterMainItemEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (preMatchFilterMainItemEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            PreMatchFilterNameData preMatchFilterNameData = this.text_PreMatchFilterNameData;
            if (preMatchFilterNameData == null ? preMatchFilterMainItemEpoxyModelModel_.text_PreMatchFilterNameData == null : preMatchFilterNameData.equals(preMatchFilterMainItemEpoxyModelModel_.text_PreMatchFilterNameData)) {
                if (this.isSelected_Boolean != preMatchFilterMainItemEpoxyModelModel_.isSelected_Boolean) {
                    return false;
                }
                Function0<Unit> function0 = this.clickListener_Function0;
                Function0<Unit> function02 = preMatchFilterMainItemEpoxyModelModel_.clickListener_Function0;
                return function0 == null ? function02 == null : function0.equals(function02);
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
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PreMatchFilterMainItemEpoxyModelModel_{text_PreMatchFilterNameData=" + this.text_PreMatchFilterNameData + ", isSelected_Boolean=" + this.isSelected_Boolean + "}" + super.toString();
    }
}
