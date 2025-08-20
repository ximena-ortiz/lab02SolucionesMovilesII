package com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels;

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
import com.softlabs.bet20.architecture.features.fullEvent.presentation.ShownMarkets;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.Tip;
import java.util.BitSet;
/* loaded from: classes5.dex */
public class TitleEpoxyModelModel_ extends EpoxyModel<TitleEpoxyModel> implements GeneratedModel<TitleEpoxyModel>, TitleEpoxyModelModelBuilder {
    private ShownMarkets animateShownMarketButton_ShownMarkets;
    private ShownMarkets marketShownClick_ShownMarkets;
    private OnModelBoundListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private Tip tipText_Tip;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(4);
    private StringAttributeData title_StringAttributeData = new StringAttributeData();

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

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ TitleEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<TitleEpoxyModelModel_, TitleEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ TitleEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<TitleEpoxyModelModel_, TitleEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ TitleEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ TitleEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setAnimateShownMarketButton");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setTipText");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(1)) {
            throw new IllegalStateException("A value is required for marketShownClick");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setTitle");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public TitleEpoxyModel buildView(ViewGroup parent) {
        TitleEpoxyModel titleEpoxyModel = new TitleEpoxyModel(parent.getContext());
        titleEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return titleEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final TitleEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final TitleEpoxyModel object) {
        super.bind((TitleEpoxyModelModel_) object);
        object.setAnimateShownMarketButton(this.animateShownMarketButton_ShownMarkets);
        object.setTipText(this.tipText_Tip);
        object.marketShownClick(this.marketShownClick_ShownMarkets);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final TitleEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof TitleEpoxyModelModel_)) {
            bind(object);
            return;
        }
        TitleEpoxyModelModel_ titleEpoxyModelModel_ = (TitleEpoxyModelModel_) previousModel;
        super.bind((TitleEpoxyModelModel_) object);
        ShownMarkets shownMarkets = this.animateShownMarketButton_ShownMarkets;
        if (shownMarkets == null ? titleEpoxyModelModel_.animateShownMarketButton_ShownMarkets != null : !shownMarkets.equals(titleEpoxyModelModel_.animateShownMarketButton_ShownMarkets)) {
            object.setAnimateShownMarketButton(this.animateShownMarketButton_ShownMarkets);
        }
        Tip tip = this.tipText_Tip;
        if (tip == null ? titleEpoxyModelModel_.tipText_Tip != null : !tip.equals(titleEpoxyModelModel_.tipText_Tip)) {
            object.setTipText(this.tipText_Tip);
        }
        ShownMarkets shownMarkets2 = this.marketShownClick_ShownMarkets;
        if (shownMarkets2 == null ? titleEpoxyModelModel_.marketShownClick_ShownMarkets != null : !shownMarkets2.equals(titleEpoxyModelModel_.marketShownClick_ShownMarkets)) {
            object.marketShownClick(this.marketShownClick_ShownMarkets);
        }
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        StringAttributeData stringAttributeData2 = titleEpoxyModelModel_.title_StringAttributeData;
        if (stringAttributeData != null) {
            if (stringAttributeData.equals(stringAttributeData2)) {
                return;
            }
        } else if (stringAttributeData2 == null) {
            return;
        }
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final TitleEpoxyModel object, int position) {
        OnModelBoundListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ onBind(OnModelBoundListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(TitleEpoxyModel object) {
        super.unbind((TitleEpoxyModelModel_) object);
        OnModelUnboundListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ onUnbind(OnModelUnboundListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final TitleEpoxyModel object) {
        OnModelVisibilityStateChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final TitleEpoxyModel object) {
        OnModelVisibilityChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<TitleEpoxyModelModel_, TitleEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ tipText(Tip tipText) {
        if (tipText == null) {
            throw new IllegalArgumentException("tipText cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.tipText_Tip = tipText;
        return this;
    }

    public Tip tipText() {
        return this.tipText_Tip;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ marketShownClick(ShownMarkets marketShownClick) {
        if (marketShownClick == null) {
            throw new IllegalArgumentException("marketShownClick cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(1);
        onMutation();
        this.marketShownClick_ShownMarkets = marketShownClick;
        return this;
    }

    public ShownMarkets marketShownClick() {
        return this.marketShownClick_ShownMarkets;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ animateShownMarketButton(ShownMarkets animateShownMarketButton) {
        if (animateShownMarketButton == null) {
            throw new IllegalArgumentException("animateShownMarketButton cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.animateShownMarketButton_ShownMarkets = animateShownMarketButton;
        return this;
    }

    public ShownMarkets animateShownMarketButton() {
        return this.animateShownMarketButton_ShownMarkets;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ title(CharSequence title) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        if (title == null) {
            throw new IllegalArgumentException("title cannot be null");
        }
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ title(int stringRes) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    public TitleEpoxyModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: id */
    public TitleEpoxyModelModel_ mo6824id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: id */
    public TitleEpoxyModelModel_ mo6829id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: id */
    public TitleEpoxyModelModel_ mo6825id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: id */
    public TitleEpoxyModelModel_ mo6826id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: id */
    public TitleEpoxyModelModel_ mo6828id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: id */
    public TitleEpoxyModelModel_ mo6827id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TitleEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.epoxyModels.TitleEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public TitleEpoxyModelModel_ mo6830spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TitleEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TitleEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TitleEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<TitleEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.tipText_Tip = null;
        this.marketShownClick_ShownMarkets = null;
        this.animateShownMarketButton_ShownMarkets = null;
        this.title_StringAttributeData = new StringAttributeData();
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof TitleEpoxyModelModel_) && super.equals(o)) {
            TitleEpoxyModelModel_ titleEpoxyModelModel_ = (TitleEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (titleEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (titleEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (titleEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (titleEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            Tip tip = this.tipText_Tip;
            if (tip == null ? titleEpoxyModelModel_.tipText_Tip == null : tip.equals(titleEpoxyModelModel_.tipText_Tip)) {
                ShownMarkets shownMarkets = this.marketShownClick_ShownMarkets;
                if (shownMarkets == null ? titleEpoxyModelModel_.marketShownClick_ShownMarkets == null : shownMarkets.equals(titleEpoxyModelModel_.marketShownClick_ShownMarkets)) {
                    ShownMarkets shownMarkets2 = this.animateShownMarketButton_ShownMarkets;
                    if (shownMarkets2 == null ? titleEpoxyModelModel_.animateShownMarketButton_ShownMarkets == null : shownMarkets2.equals(titleEpoxyModelModel_.animateShownMarketButton_ShownMarkets)) {
                        StringAttributeData stringAttributeData = this.title_StringAttributeData;
                        StringAttributeData stringAttributeData2 = titleEpoxyModelModel_.title_StringAttributeData;
                        return stringAttributeData == null ? stringAttributeData2 == null : stringAttributeData.equals(stringAttributeData2);
                    }
                    return false;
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
        Tip tip = this.tipText_Tip;
        int hashCode2 = (hashCode + (tip != null ? tip.hashCode() : 0)) * 31;
        ShownMarkets shownMarkets = this.marketShownClick_ShownMarkets;
        int hashCode3 = (hashCode2 + (shownMarkets != null ? shownMarkets.hashCode() : 0)) * 31;
        ShownMarkets shownMarkets2 = this.animateShownMarketButton_ShownMarkets;
        int hashCode4 = (hashCode3 + (shownMarkets2 != null ? shownMarkets2.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        return hashCode4 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "TitleEpoxyModelModel_{tipText_Tip=" + this.tipText_Tip + ", marketShownClick_ShownMarkets=" + this.marketShownClick_ShownMarkets + ", animateShownMarketButton_ShownMarkets=" + this.animateShownMarketButton_ShownMarkets + ", title_StringAttributeData=" + this.title_StringAttributeData + "}" + super.toString();
    }
}
