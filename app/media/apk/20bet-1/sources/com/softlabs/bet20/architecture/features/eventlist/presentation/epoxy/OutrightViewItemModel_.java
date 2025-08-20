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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
/* loaded from: classes5.dex */
public class OutrightViewItemModel_ extends EpoxyModel<OutrightViewItem> implements GeneratedModel<OutrightViewItem>, OutrightViewItemModelBuilder {
    private Function0<Unit> clickAction_Function0 = null;
    private OnModelBoundListener<OutrightViewItemModel_, OutrightViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<OutrightViewItemModel_, OutrightViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<OutrightViewItemModel_, OutrightViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<OutrightViewItemModel_, OutrightViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public /* bridge */ /* synthetic */ OutrightViewItemModelBuilder clickAction(Function0 clickAction) {
        return clickAction((Function0<Unit>) clickAction);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public /* bridge */ /* synthetic */ OutrightViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<OutrightViewItemModel_, OutrightViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public /* bridge */ /* synthetic */ OutrightViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<OutrightViewItemModel_, OutrightViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public /* bridge */ /* synthetic */ OutrightViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<OutrightViewItemModel_, OutrightViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public /* bridge */ /* synthetic */ OutrightViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<OutrightViewItemModel_, OutrightViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public OutrightViewItem buildView(ViewGroup parent) {
        OutrightViewItem outrightViewItem = new OutrightViewItem(parent.getContext());
        outrightViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return outrightViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final OutrightViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final OutrightViewItem object) {
        super.bind((OutrightViewItemModel_) object);
        object.setClickAction(this.clickAction_Function0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final OutrightViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof OutrightViewItemModel_)) {
            bind(object);
            return;
        }
        super.bind((OutrightViewItemModel_) object);
        Function0<Unit> function0 = this.clickAction_Function0;
        Function0<Unit> function02 = ((OutrightViewItemModel_) previousModel).clickAction_Function0;
        if (function0 != null) {
            if (function0.equals(function02)) {
                return;
            }
        } else if (function02 == null) {
            return;
        }
        object.setClickAction(this.clickAction_Function0);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final OutrightViewItem object, int position) {
        OnModelBoundListener<OutrightViewItemModel_, OutrightViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public OutrightViewItemModel_ onBind(OnModelBoundListener<OutrightViewItemModel_, OutrightViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(OutrightViewItem object) {
        super.unbind((OutrightViewItemModel_) object);
        OnModelUnboundListener<OutrightViewItemModel_, OutrightViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setClickAction(null);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public OutrightViewItemModel_ onUnbind(OnModelUnboundListener<OutrightViewItemModel_, OutrightViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final OutrightViewItem object) {
        OnModelVisibilityStateChangedListener<OutrightViewItemModel_, OutrightViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public OutrightViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<OutrightViewItemModel_, OutrightViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final OutrightViewItem object) {
        OnModelVisibilityChangedListener<OutrightViewItemModel_, OutrightViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public OutrightViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<OutrightViewItemModel_, OutrightViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    public OutrightViewItemModel_ clickAction(Function0<Unit> clickAction) {
        onMutation();
        this.clickAction_Function0 = clickAction;
        return this;
    }

    public Function0<Unit> clickAction() {
        return this.clickAction_Function0;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: id */
    public OutrightViewItemModel_ mo6769id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: id */
    public OutrightViewItemModel_ mo6774id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: id */
    public OutrightViewItemModel_ mo6770id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: id */
    public OutrightViewItemModel_ mo6771id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: id */
    public OutrightViewItemModel_ mo6773id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: id */
    public OutrightViewItemModel_ mo6772id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutrightViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.eventlist.presentation.epoxy.OutrightViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public OutrightViewItemModel_ mo6775spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutrightViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutrightViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutrightViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<OutrightViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.clickAction_Function0 = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof OutrightViewItemModel_) && super.equals(o)) {
            OutrightViewItemModel_ outrightViewItemModel_ = (OutrightViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (outrightViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (outrightViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (outrightViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (outrightViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            Function0<Unit> function0 = this.clickAction_Function0;
            Function0<Unit> function02 = outrightViewItemModel_.clickAction_Function0;
            return function0 == null ? function02 == null : function0.equals(function02);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        Function0<Unit> function0 = this.clickAction_Function0;
        return hashCode + (function0 != null ? function0.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "OutrightViewItemModel_{}" + super.toString();
    }
}
