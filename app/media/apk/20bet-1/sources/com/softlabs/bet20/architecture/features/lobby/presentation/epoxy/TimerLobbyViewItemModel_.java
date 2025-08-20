package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.content.Context;
import android.view.ViewGroup;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.airbnb.epoxy.StringAttributeData;
import java.util.BitSet;
/* loaded from: classes6.dex */
public class TimerLobbyViewItemModel_ extends EpoxyModel<TimerLobbyViewItem> implements GeneratedModel<TimerLobbyViewItem>, TimerLobbyViewItemModelBuilder {
    private OnModelBoundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(1);
    private StringAttributeData timerText_StringAttributeData = new StringAttributeData();

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public /* bridge */ /* synthetic */ TimerLobbyViewItemModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public /* bridge */ /* synthetic */ TimerLobbyViewItemModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public /* bridge */ /* synthetic */ TimerLobbyViewItemModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public /* bridge */ /* synthetic */ TimerLobbyViewItemModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setTimerText");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public TimerLobbyViewItem buildView(ViewGroup parent) {
        TimerLobbyViewItem timerLobbyViewItem = new TimerLobbyViewItem(parent.getContext());
        timerLobbyViewItem.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return timerLobbyViewItem;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final TimerLobbyViewItem object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final TimerLobbyViewItem object) {
        super.bind((TimerLobbyViewItemModel_) object);
        object.setTimerText(this.timerText_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final TimerLobbyViewItem object, EpoxyModel previousModel) {
        if (!(previousModel instanceof TimerLobbyViewItemModel_)) {
            bind(object);
            return;
        }
        super.bind((TimerLobbyViewItemModel_) object);
        StringAttributeData stringAttributeData = this.timerText_StringAttributeData;
        StringAttributeData stringAttributeData2 = ((TimerLobbyViewItemModel_) previousModel).timerText_StringAttributeData;
        if (stringAttributeData != null) {
            if (stringAttributeData.equals(stringAttributeData2)) {
                return;
            }
        } else if (stringAttributeData2 == null) {
            return;
        }
        object.setTimerText(this.timerText_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final TimerLobbyViewItem object, int position) {
        OnModelBoundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ onBind(OnModelBoundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(TimerLobbyViewItem object) {
        super.unbind((TimerLobbyViewItemModel_) object);
        OnModelUnboundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ onUnbind(OnModelUnboundListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final TimerLobbyViewItem object) {
        OnModelVisibilityStateChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final TimerLobbyViewItem object) {
        OnModelVisibilityChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ onVisibilityChanged(OnModelVisibilityChangedListener<TimerLobbyViewItemModel_, TimerLobbyViewItem> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    public CharSequence getTimerText(Context context) {
        return this.timerText_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ timerText(CharSequence timerText) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        if (timerText == null) {
            throw new IllegalArgumentException("timerText cannot be null");
        }
        this.timerText_StringAttributeData.setValue(timerText);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ timerText(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        this.timerText_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ timerText(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        this.timerText_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    public TimerLobbyViewItemModel_ timerTextQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        this.timerText_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: id */
    public TimerLobbyViewItemModel_ mo6934id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: id */
    public TimerLobbyViewItemModel_ mo6939id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: id */
    public TimerLobbyViewItemModel_ mo6935id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: id */
    public TimerLobbyViewItemModel_ mo6936id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: id */
    public TimerLobbyViewItemModel_ mo6938id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: id */
    public TimerLobbyViewItemModel_ mo6937id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TimerLobbyViewItem> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TimerLobbyViewItemModelBuilder
    /* renamed from: spanSizeOverride */
    public TimerLobbyViewItemModel_ mo6940spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TimerLobbyViewItem> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TimerLobbyViewItem> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TimerLobbyViewItem> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TimerLobbyViewItem> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.timerText_StringAttributeData = new StringAttributeData();
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof TimerLobbyViewItemModel_) && super.equals(o)) {
            TimerLobbyViewItemModel_ timerLobbyViewItemModel_ = (TimerLobbyViewItemModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (timerLobbyViewItemModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (timerLobbyViewItemModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (timerLobbyViewItemModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (timerLobbyViewItemModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            StringAttributeData stringAttributeData = this.timerText_StringAttributeData;
            StringAttributeData stringAttributeData2 = timerLobbyViewItemModel_.timerText_StringAttributeData;
            return stringAttributeData == null ? stringAttributeData2 == null : stringAttributeData.equals(stringAttributeData2);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        StringAttributeData stringAttributeData = this.timerText_StringAttributeData;
        return hashCode + (stringAttributeData != null ? stringAttributeData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "TimerLobbyViewItemModel_{timerText_StringAttributeData=" + this.timerText_StringAttributeData + "}" + super.toString();
    }
}
