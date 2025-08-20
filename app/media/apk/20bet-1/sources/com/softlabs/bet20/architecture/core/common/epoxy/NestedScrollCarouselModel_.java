package com.softlabs.bet20.architecture.core.common.epoxy;

import android.view.ViewGroup;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import java.util.BitSet;
import java.util.List;
/* loaded from: classes5.dex */
public class NestedScrollCarouselModel_ extends EpoxyModel<NestedScrollCarousel> implements GeneratedModel<NestedScrollCarousel>, NestedScrollCarouselModelBuilder {
    private List<? extends EpoxyModel<?>> models_List;
    private OnModelBoundListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(7);
    private Carousel.Padding padding_Padding = null;
    private boolean hasFixedSize_Boolean = false;
    private float numViewsToShowOnScreen_Float = 0.0f;
    private int initialPrefetchItemCount_Int = 0;
    private int paddingRes_Int = 0;
    private int paddingDp_Int = -1;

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

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public /* bridge */ /* synthetic */ NestedScrollCarouselModelBuilder models(List models) {
        return models((List<? extends EpoxyModel<?>>) models);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public /* bridge */ /* synthetic */ NestedScrollCarouselModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<NestedScrollCarouselModel_, NestedScrollCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public /* bridge */ /* synthetic */ NestedScrollCarouselModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<NestedScrollCarouselModel_, NestedScrollCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public /* bridge */ /* synthetic */ NestedScrollCarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public /* bridge */ /* synthetic */ NestedScrollCarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(0)) {
            throw new IllegalStateException("A value is required for setModels");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public NestedScrollCarousel buildView(ViewGroup parent) {
        NestedScrollCarousel nestedScrollCarousel = new NestedScrollCarousel(parent.getContext());
        nestedScrollCarousel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return nestedScrollCarousel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final NestedScrollCarousel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final NestedScrollCarousel object) {
        super.bind((NestedScrollCarouselModel_) object);
        if (this.assignedAttributes_epoxyGeneratedModel.get(1)) {
            object.setPadding(this.padding_Padding);
        } else if (this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            object.setPaddingRes(this.paddingRes_Int);
        } else if (this.assignedAttributes_epoxyGeneratedModel.get(6)) {
            object.setPaddingDp(this.paddingDp_Int);
        } else {
            object.setPaddingDp(this.paddingDp_Int);
        }
        object.setHasFixedSize(this.hasFixedSize_Boolean);
        if (this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            object.setNumViewsToShowOnScreen(this.numViewsToShowOnScreen_Float);
        } else if (this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            object.setInitialPrefetchItemCount(this.initialPrefetchItemCount_Int);
        } else {
            object.setNumViewsToShowOnScreen(this.numViewsToShowOnScreen_Float);
        }
        object.setModels(this.models_List);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final NestedScrollCarousel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof NestedScrollCarouselModel_)) {
            bind(object);
            return;
        }
        NestedScrollCarouselModel_ nestedScrollCarouselModel_ = (NestedScrollCarouselModel_) previousModel;
        super.bind((NestedScrollCarouselModel_) object);
        if (this.assignedAttributes_epoxyGeneratedModel.get(1)) {
            if (nestedScrollCarouselModel_.assignedAttributes_epoxyGeneratedModel.get(1)) {
                if ((r0 = this.padding_Padding) != null) {
                }
            }
            object.setPadding(this.padding_Padding);
        } else if (this.assignedAttributes_epoxyGeneratedModel.get(5)) {
            int i = this.paddingRes_Int;
            if (i != nestedScrollCarouselModel_.paddingRes_Int) {
                object.setPaddingRes(i);
            }
        } else if (this.assignedAttributes_epoxyGeneratedModel.get(6)) {
            int i2 = this.paddingDp_Int;
            if (i2 != nestedScrollCarouselModel_.paddingDp_Int) {
                object.setPaddingDp(i2);
            }
        } else if (nestedScrollCarouselModel_.assignedAttributes_epoxyGeneratedModel.get(1) || nestedScrollCarouselModel_.assignedAttributes_epoxyGeneratedModel.get(5) || nestedScrollCarouselModel_.assignedAttributes_epoxyGeneratedModel.get(6)) {
            object.setPaddingDp(this.paddingDp_Int);
        }
        boolean z = this.hasFixedSize_Boolean;
        if (z != nestedScrollCarouselModel_.hasFixedSize_Boolean) {
            object.setHasFixedSize(z);
        }
        if (this.assignedAttributes_epoxyGeneratedModel.get(3)) {
            if (Float.compare(nestedScrollCarouselModel_.numViewsToShowOnScreen_Float, this.numViewsToShowOnScreen_Float) != 0) {
                object.setNumViewsToShowOnScreen(this.numViewsToShowOnScreen_Float);
            }
        } else if (this.assignedAttributes_epoxyGeneratedModel.get(4)) {
            int i3 = this.initialPrefetchItemCount_Int;
            if (i3 != nestedScrollCarouselModel_.initialPrefetchItemCount_Int) {
                object.setInitialPrefetchItemCount(i3);
            }
        } else if (nestedScrollCarouselModel_.assignedAttributes_epoxyGeneratedModel.get(3) || nestedScrollCarouselModel_.assignedAttributes_epoxyGeneratedModel.get(4)) {
            object.setNumViewsToShowOnScreen(this.numViewsToShowOnScreen_Float);
        }
        List<? extends EpoxyModel<?>> list = this.models_List;
        List<? extends EpoxyModel<?>> list2 = nestedScrollCarouselModel_.models_List;
        if (list != null) {
            if (list.equals(list2)) {
                return;
            }
        } else if (list2 == null) {
            return;
        }
        object.setModels(this.models_List);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final NestedScrollCarousel object, int position) {
        OnModelBoundListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ onBind(OnModelBoundListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(NestedScrollCarousel object) {
        super.unbind((NestedScrollCarouselModel_) object);
        OnModelUnboundListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.clear();
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ onUnbind(OnModelUnboundListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final NestedScrollCarousel object) {
        OnModelVisibilityStateChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final NestedScrollCarousel object) {
        OnModelVisibilityChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ onVisibilityChanged(OnModelVisibilityChangedListener<NestedScrollCarouselModel_, NestedScrollCarousel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ models(List<? extends EpoxyModel<?>> models) {
        if (models == null) {
            throw new IllegalArgumentException("models cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(0);
        onMutation();
        this.models_List = models;
        return this;
    }

    public List<? extends EpoxyModel<?>> models() {
        return this.models_List;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ padding(Carousel.Padding padding) {
        this.assignedAttributes_epoxyGeneratedModel.set(1);
        this.assignedAttributes_epoxyGeneratedModel.clear(5);
        this.paddingRes_Int = 0;
        this.assignedAttributes_epoxyGeneratedModel.clear(6);
        this.paddingDp_Int = -1;
        onMutation();
        this.padding_Padding = padding;
        return this;
    }

    public Carousel.Padding paddingPadding() {
        return this.padding_Padding;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ hasFixedSize(boolean hasFixedSize) {
        onMutation();
        this.hasFixedSize_Boolean = hasFixedSize;
        return this;
    }

    public boolean hasFixedSize() {
        return this.hasFixedSize_Boolean;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ numViewsToShowOnScreen(float numViewsToShowOnScreen) {
        this.assignedAttributes_epoxyGeneratedModel.set(3);
        this.assignedAttributes_epoxyGeneratedModel.clear(4);
        this.initialPrefetchItemCount_Int = 0;
        onMutation();
        this.numViewsToShowOnScreen_Float = numViewsToShowOnScreen;
        return this;
    }

    public float numViewsToShowOnScreenFloat() {
        return this.numViewsToShowOnScreen_Float;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ initialPrefetchItemCount(int initialPrefetchItemCount) {
        this.assignedAttributes_epoxyGeneratedModel.set(4);
        this.assignedAttributes_epoxyGeneratedModel.clear(3);
        this.numViewsToShowOnScreen_Float = 0.0f;
        onMutation();
        this.initialPrefetchItemCount_Int = initialPrefetchItemCount;
        return this;
    }

    public int initialPrefetchItemCountInt() {
        return this.initialPrefetchItemCount_Int;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ paddingRes(int paddingRes) {
        this.assignedAttributes_epoxyGeneratedModel.set(5);
        this.assignedAttributes_epoxyGeneratedModel.clear(1);
        this.padding_Padding = null;
        this.assignedAttributes_epoxyGeneratedModel.clear(6);
        this.paddingDp_Int = -1;
        onMutation();
        this.paddingRes_Int = paddingRes;
        return this;
    }

    public int paddingResInt() {
        return this.paddingRes_Int;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    public NestedScrollCarouselModel_ paddingDp(int paddingDp) {
        this.assignedAttributes_epoxyGeneratedModel.set(6);
        this.assignedAttributes_epoxyGeneratedModel.clear(1);
        this.padding_Padding = null;
        this.assignedAttributes_epoxyGeneratedModel.clear(5);
        this.paddingRes_Int = 0;
        onMutation();
        this.paddingDp_Int = paddingDp;
        return this;
    }

    public int paddingDpInt() {
        return this.paddingDp_Int;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: id */
    public NestedScrollCarouselModel_ mo6609id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: id */
    public NestedScrollCarouselModel_ mo6614id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: id */
    public NestedScrollCarouselModel_ mo6610id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: id */
    public NestedScrollCarouselModel_ mo6611id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: id */
    public NestedScrollCarouselModel_ mo6613id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: id */
    public NestedScrollCarouselModel_ mo6612id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<NestedScrollCarousel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.NestedScrollCarouselModelBuilder
    /* renamed from: spanSizeOverride */
    public NestedScrollCarouselModel_ mo6615spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<NestedScrollCarousel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<NestedScrollCarousel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<NestedScrollCarousel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<NestedScrollCarousel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.models_List = null;
        this.padding_Padding = null;
        this.hasFixedSize_Boolean = false;
        this.numViewsToShowOnScreen_Float = 0.0f;
        this.initialPrefetchItemCount_Int = 0;
        this.paddingRes_Int = 0;
        this.paddingDp_Int = -1;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof NestedScrollCarouselModel_) && super.equals(o)) {
            NestedScrollCarouselModel_ nestedScrollCarouselModel_ = (NestedScrollCarouselModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (nestedScrollCarouselModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (nestedScrollCarouselModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (nestedScrollCarouselModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (nestedScrollCarouselModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            List<? extends EpoxyModel<?>> list = this.models_List;
            if (list == null ? nestedScrollCarouselModel_.models_List == null : list.equals(nestedScrollCarouselModel_.models_List)) {
                Carousel.Padding padding = this.padding_Padding;
                if (padding == null ? nestedScrollCarouselModel_.padding_Padding == null : padding.equals(nestedScrollCarouselModel_.padding_Padding)) {
                    return this.hasFixedSize_Boolean == nestedScrollCarouselModel_.hasFixedSize_Boolean && Float.compare(nestedScrollCarouselModel_.numViewsToShowOnScreen_Float, this.numViewsToShowOnScreen_Float) == 0 && this.initialPrefetchItemCount_Int == nestedScrollCarouselModel_.initialPrefetchItemCount_Int && this.paddingRes_Int == nestedScrollCarouselModel_.paddingRes_Int && this.paddingDp_Int == nestedScrollCarouselModel_.paddingDp_Int;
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
        List<? extends EpoxyModel<?>> list = this.models_List;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        Carousel.Padding padding = this.padding_Padding;
        int hashCode3 = (((hashCode2 + (padding != null ? padding.hashCode() : 0)) * 31) + (this.hasFixedSize_Boolean ? 1 : 0)) * 31;
        float f = this.numViewsToShowOnScreen_Float;
        return ((((((hashCode3 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.initialPrefetchItemCount_Int) * 31) + this.paddingRes_Int) * 31) + this.paddingDp_Int;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "NestedScrollCarouselModel_{models_List=" + this.models_List + ", padding_Padding=" + this.padding_Padding + ", hasFixedSize_Boolean=" + this.hasFixedSize_Boolean + ", numViewsToShowOnScreen_Float=" + this.numViewsToShowOnScreen_Float + ", initialPrefetchItemCount_Int=" + this.initialPrefetchItemCount_Int + ", paddingRes_Int=" + this.paddingRes_Int + ", paddingDp_Int=" + this.paddingDp_Int + "}" + super.toString();
    }
}
