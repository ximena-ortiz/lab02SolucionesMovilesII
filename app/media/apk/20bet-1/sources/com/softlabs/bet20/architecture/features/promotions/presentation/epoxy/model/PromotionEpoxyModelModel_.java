package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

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
public class PromotionEpoxyModelModel_ extends EpoxyModel<PromotionEpoxyModel> implements GeneratedModel<PromotionEpoxyModel>, PromotionEpoxyModelModelBuilder {
    private DepositItem clickCopyBtn_DepositItem;
    private PromotionItem clickPromotion_PromotionItem;
    private PromotionsImageData image_PromotionsImageData;
    private OnModelBoundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private String type_String;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(7);
    private String description_String = null;
    private StringAttributeData title_StringAttributeData = new StringAttributeData((CharSequence) null);
    private StringAttributeData promocode_StringAttributeData = new StringAttributeData((CharSequence) null);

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

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PromotionEpoxyModelModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PromotionEpoxyModelModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PromotionEpoxyModelModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public /* bridge */ /* synthetic */ PromotionEpoxyModelModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            throw new IllegalStateException("A value is required for setClickPromotion");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            throw new IllegalStateException("A value is required for setClickCopyBtn");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setType");
        }
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setImage");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public PromotionEpoxyModel buildView(ViewGroup parent) {
        PromotionEpoxyModel promotionEpoxyModel = new PromotionEpoxyModel(parent.getContext());
        promotionEpoxyModel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return promotionEpoxyModel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final PromotionEpoxyModel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PromotionEpoxyModel object) {
        super.bind((PromotionEpoxyModelModel_) object);
        object.setClickPromotion(this.clickPromotion_PromotionItem);
        object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        object.setClickCopyBtn(this.clickCopyBtn_DepositItem);
        object.setDescription(this.description_String);
        object.setType(this.type_String);
        object.setPromocode(this.promocode_StringAttributeData.toString(object.getContext()));
        object.setImage(this.image_PromotionsImageData);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final PromotionEpoxyModel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof PromotionEpoxyModelModel_)) {
            bind(object);
            return;
        }
        PromotionEpoxyModelModel_ promotionEpoxyModelModel_ = (PromotionEpoxyModelModel_) previousModel;
        super.bind((PromotionEpoxyModelModel_) object);
        PromotionItem promotionItem = this.clickPromotion_PromotionItem;
        if (promotionItem == null ? promotionEpoxyModelModel_.clickPromotion_PromotionItem != null : !promotionItem.equals(promotionEpoxyModelModel_.clickPromotion_PromotionItem)) {
            object.setClickPromotion(this.clickPromotion_PromotionItem);
        }
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        if (stringAttributeData == null ? promotionEpoxyModelModel_.title_StringAttributeData != null : !stringAttributeData.equals(promotionEpoxyModelModel_.title_StringAttributeData)) {
            object.setTitle(this.title_StringAttributeData.toString(object.getContext()));
        }
        DepositItem depositItem = this.clickCopyBtn_DepositItem;
        if (depositItem == null ? promotionEpoxyModelModel_.clickCopyBtn_DepositItem != null : !depositItem.equals(promotionEpoxyModelModel_.clickCopyBtn_DepositItem)) {
            object.setClickCopyBtn(this.clickCopyBtn_DepositItem);
        }
        String str = this.description_String;
        if (str == null ? promotionEpoxyModelModel_.description_String != null : !str.equals(promotionEpoxyModelModel_.description_String)) {
            object.setDescription(this.description_String);
        }
        String str2 = this.type_String;
        if (str2 == null ? promotionEpoxyModelModel_.type_String != null : !str2.equals(promotionEpoxyModelModel_.type_String)) {
            object.setType(this.type_String);
        }
        StringAttributeData stringAttributeData2 = this.promocode_StringAttributeData;
        if (stringAttributeData2 == null ? promotionEpoxyModelModel_.promocode_StringAttributeData != null : !stringAttributeData2.equals(promotionEpoxyModelModel_.promocode_StringAttributeData)) {
            object.setPromocode(this.promocode_StringAttributeData.toString(object.getContext()));
        }
        PromotionsImageData promotionsImageData = this.image_PromotionsImageData;
        PromotionsImageData promotionsImageData2 = promotionEpoxyModelModel_.image_PromotionsImageData;
        if (promotionsImageData != null) {
            if (promotionsImageData.equals(promotionsImageData2)) {
                return;
            }
        } else if (promotionsImageData2 == null) {
            return;
        }
        object.setImage(this.image_PromotionsImageData);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final PromotionEpoxyModel object, int position) {
        OnModelBoundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ onBind(OnModelBoundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(PromotionEpoxyModel object) {
        super.unbind((PromotionEpoxyModelModel_) object);
        OnModelUnboundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ onUnbind(OnModelUnboundListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final PromotionEpoxyModel object) {
        OnModelVisibilityStateChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final PromotionEpoxyModel object) {
        OnModelVisibilityChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ onVisibilityChanged(OnModelVisibilityChangedListener<PromotionEpoxyModelModel_, PromotionEpoxyModel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ image(PromotionsImageData image) {
        if (image == null) {
            throw new IllegalArgumentException("image cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.image_PromotionsImageData = image;
        return this;
    }

    public PromotionsImageData image() {
        return this.image_PromotionsImageData;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ description(String description) {
        onMutation();
        this.description_String = description;
        return this;
    }

    public String description() {
        return this.description_String;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ type(String type) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.type_String = type;
        return this;
    }

    public String type() {
        return this.type_String;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ clickPromotion(PromotionItem clickPromotion) {
        if (clickPromotion == null) {
            throw new IllegalArgumentException("clickPromotion cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        onMutation();
        this.clickPromotion_PromotionItem = clickPromotion;
        return this;
    }

    public PromotionItem clickPromotion() {
        return this.clickPromotion_PromotionItem;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ clickCopyBtn(DepositItem clickCopyBtn) {
        if (clickCopyBtn == null) {
            throw new IllegalArgumentException("clickCopyBtn cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        onMutation();
        this.clickCopyBtn_DepositItem = clickCopyBtn;
        return this;
    }

    public DepositItem clickCopyBtn() {
        return this.clickCopyBtn_DepositItem;
    }

    public CharSequence getTitle(Context context) {
        return this.title_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ title(CharSequence title) {
        onMutation();
        this.title_StringAttributeData.setValue(title);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ title(int stringRes) {
        onMutation();
        this.title_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ title(int stringRes, Object... formatArgs) {
        onMutation();
        this.title_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ titleQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.title_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    public CharSequence getPromocode(Context context) {
        return this.promocode_StringAttributeData.toString(context);
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ promocode(CharSequence promocode) {
        onMutation();
        this.promocode_StringAttributeData.setValue(promocode);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ promocode(int stringRes) {
        onMutation();
        this.promocode_StringAttributeData.setValue(stringRes);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ promocode(int stringRes, Object... formatArgs) {
        onMutation();
        this.promocode_StringAttributeData.setValue(stringRes, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    public PromotionEpoxyModelModel_ promocodeQuantityRes(int pluralRes, int quantity, Object... formatArgs) {
        onMutation();
        this.promocode_StringAttributeData.setValue(pluralRes, quantity, formatArgs);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: id */
    public PromotionEpoxyModelModel_ mo7036id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: id */
    public PromotionEpoxyModelModel_ mo7041id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: id */
    public PromotionEpoxyModelModel_ mo7037id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: id */
    public PromotionEpoxyModelModel_ mo7038id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: id */
    public PromotionEpoxyModelModel_ mo7040id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: id */
    public PromotionEpoxyModelModel_ mo7039id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PromotionEpoxyModel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model.PromotionEpoxyModelModelBuilder
    /* renamed from: spanSizeOverride */
    public PromotionEpoxyModelModel_ mo7042spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PromotionEpoxyModel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PromotionEpoxyModel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PromotionEpoxyModel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<PromotionEpoxyModel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.image_PromotionsImageData = null;
        this.description_String = null;
        this.type_String = null;
        this.clickPromotion_PromotionItem = null;
        this.clickCopyBtn_DepositItem = null;
        this.title_StringAttributeData = new StringAttributeData((CharSequence) null);
        this.promocode_StringAttributeData = new StringAttributeData((CharSequence) null);
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof PromotionEpoxyModelModel_) && super.equals(o)) {
            PromotionEpoxyModelModel_ promotionEpoxyModelModel_ = (PromotionEpoxyModelModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (promotionEpoxyModelModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (promotionEpoxyModelModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (promotionEpoxyModelModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (promotionEpoxyModelModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            PromotionsImageData promotionsImageData = this.image_PromotionsImageData;
            if (promotionsImageData == null ? promotionEpoxyModelModel_.image_PromotionsImageData == null : promotionsImageData.equals(promotionEpoxyModelModel_.image_PromotionsImageData)) {
                String str = this.description_String;
                if (str == null ? promotionEpoxyModelModel_.description_String == null : str.equals(promotionEpoxyModelModel_.description_String)) {
                    String str2 = this.type_String;
                    if (str2 == null ? promotionEpoxyModelModel_.type_String == null : str2.equals(promotionEpoxyModelModel_.type_String)) {
                        PromotionItem promotionItem = this.clickPromotion_PromotionItem;
                        if (promotionItem == null ? promotionEpoxyModelModel_.clickPromotion_PromotionItem == null : promotionItem.equals(promotionEpoxyModelModel_.clickPromotion_PromotionItem)) {
                            DepositItem depositItem = this.clickCopyBtn_DepositItem;
                            if (depositItem == null ? promotionEpoxyModelModel_.clickCopyBtn_DepositItem == null : depositItem.equals(promotionEpoxyModelModel_.clickCopyBtn_DepositItem)) {
                                StringAttributeData stringAttributeData = this.title_StringAttributeData;
                                if (stringAttributeData == null ? promotionEpoxyModelModel_.title_StringAttributeData == null : stringAttributeData.equals(promotionEpoxyModelModel_.title_StringAttributeData)) {
                                    StringAttributeData stringAttributeData2 = this.promocode_StringAttributeData;
                                    StringAttributeData stringAttributeData3 = promotionEpoxyModelModel_.promocode_StringAttributeData;
                                    return stringAttributeData2 == null ? stringAttributeData3 == null : stringAttributeData2.equals(stringAttributeData3);
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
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
        PromotionsImageData promotionsImageData = this.image_PromotionsImageData;
        int hashCode2 = (hashCode + (promotionsImageData != null ? promotionsImageData.hashCode() : 0)) * 31;
        String str = this.description_String;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.type_String;
        int hashCode4 = (hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        PromotionItem promotionItem = this.clickPromotion_PromotionItem;
        int hashCode5 = (hashCode4 + (promotionItem != null ? promotionItem.hashCode() : 0)) * 31;
        DepositItem depositItem = this.clickCopyBtn_DepositItem;
        int hashCode6 = (hashCode5 + (depositItem != null ? depositItem.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData = this.title_StringAttributeData;
        int hashCode7 = (hashCode6 + (stringAttributeData != null ? stringAttributeData.hashCode() : 0)) * 31;
        StringAttributeData stringAttributeData2 = this.promocode_StringAttributeData;
        return hashCode7 + (stringAttributeData2 != null ? stringAttributeData2.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "PromotionEpoxyModelModel_{image_PromotionsImageData=" + this.image_PromotionsImageData + ", description_String=" + this.description_String + ", type_String=" + this.type_String + ", clickPromotion_PromotionItem=" + this.clickPromotion_PromotionItem + ", clickCopyBtn_DepositItem=" + this.clickCopyBtn_DepositItem + ", title_StringAttributeData=" + this.title_StringAttributeData + ", promocode_StringAttributeData=" + this.promocode_StringAttributeData + "}" + super.toString();
    }
}
