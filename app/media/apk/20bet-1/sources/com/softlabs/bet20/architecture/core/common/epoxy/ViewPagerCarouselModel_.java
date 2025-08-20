package com.softlabs.bet20.architecture.core.common.epoxy;

import android.view.ViewGroup;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
/* loaded from: classes5.dex */
public class ViewPagerCarouselModel_ extends EpoxyModel<ViewPagerCarousel> implements GeneratedModel<ViewPagerCarousel>, ViewPagerCarouselModelBuilder {
    private List<? extends EpoxyModel<?>> models_List;
    private OnModelBoundListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelVisibilityStateChangedListener_epoxyGeneratedModel;
    private final BitSet assignedAttributes_epoxyGeneratedModel = new BitSet(3);
    private int positionCarousel_Int = 0;
    private Function1<? super Integer, Unit> onClick_Function1 = null;

    @Override // com.airbnb.epoxy.EpoxyModel
    public int getSpanSize(int totalSpanCount, int position, int itemCount) {
        return totalSpanCount;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyModel
    public int getViewType() {
        return 0;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public /* bridge */ /* synthetic */ ViewPagerCarouselModelBuilder models(List models) {
        return models((List<? extends EpoxyModel<?>>) models);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public /* bridge */ /* synthetic */ ViewPagerCarouselModelBuilder onBind(OnModelBoundListener listener) {
        return onBind((OnModelBoundListener<ViewPagerCarouselModel_, ViewPagerCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public /* bridge */ /* synthetic */ ViewPagerCarouselModelBuilder onClick(Function1 onClick) {
        return onClick((Function1<? super Integer, Unit>) onClick);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public /* bridge */ /* synthetic */ ViewPagerCarouselModelBuilder onUnbind(OnModelUnboundListener listener) {
        return onUnbind((OnModelUnboundListener<ViewPagerCarouselModel_, ViewPagerCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public /* bridge */ /* synthetic */ ViewPagerCarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener listener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel>) listener);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public /* bridge */ /* synthetic */ ViewPagerCarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener listener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel>) listener);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void addTo(EpoxyController controller) {
        super.addTo(controller);
        addWithDebugValidation(controller);
        if (!this.assignedAttributes_epoxyGeneratedModel.get(2)) {
            throw new IllegalStateException("A value is required for setModels");
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public ViewPagerCarousel buildView(ViewGroup parent) {
        ViewPagerCarousel viewPagerCarousel = new ViewPagerCarousel(parent.getContext());
        viewPagerCarousel.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        return viewPagerCarousel;
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(final EpoxyViewHolder holder, final ViewPagerCarousel object, final int position) {
        validateStateHasNotChangedSinceAdded("The model was changed between being added to the controller and being bound.", position);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ViewPagerCarousel object) {
        super.bind((ViewPagerCarouselModel_) object);
        object.setPositionCarousel(this.positionCarousel_Int);
        object.setModels(this.models_List);
        object.setOnClick(this.onClick_Function1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void bind(final ViewPagerCarousel object, EpoxyModel previousModel) {
        if (!(previousModel instanceof ViewPagerCarouselModel_)) {
            bind(object);
            return;
        }
        ViewPagerCarouselModel_ viewPagerCarouselModel_ = (ViewPagerCarouselModel_) previousModel;
        super.bind((ViewPagerCarouselModel_) object);
        int i = this.positionCarousel_Int;
        if (i != viewPagerCarouselModel_.positionCarousel_Int) {
            object.setPositionCarousel(i);
        }
        List<? extends EpoxyModel<?>> list = this.models_List;
        if (list == null ? viewPagerCarouselModel_.models_List != null : !list.equals(viewPagerCarouselModel_.models_List)) {
            object.setModels(this.models_List);
        }
        Function1<? super Integer, Unit> function1 = this.onClick_Function1;
        Function1<? super Integer, Unit> function12 = viewPagerCarouselModel_.onClick_Function1;
        if (function1 != null) {
            if (function1.equals(function12)) {
                return;
            }
        } else if (function12 == null) {
            return;
        }
        object.setOnClick(this.onClick_Function1);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(final ViewPagerCarousel object, int position) {
        OnModelBoundListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, object, position);
        }
        validateStateHasNotChangedSinceAdded("The model was changed during the bind call.", position);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ onBind(OnModelBoundListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void unbind(ViewPagerCarousel object) {
        super.unbind((ViewPagerCarouselModel_) object);
        OnModelUnboundListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, object);
        }
        object.setOnClick(null);
        object.clear();
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ onUnbind(OnModelUnboundListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int visibilityState, final ViewPagerCarousel object) {
        OnModelVisibilityStateChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, object, visibilityState);
        }
        super.onVisibilityStateChanged(visibilityState, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float percentVisibleHeight, float percentVisibleWidth, int visibleHeight, int visibleWidth, final ViewPagerCarousel object) {
        OnModelVisibilityChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, object, percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth);
        }
        super.onVisibilityChanged(percentVisibleHeight, percentVisibleWidth, visibleHeight, visibleWidth, (int) object);
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ onVisibilityChanged(OnModelVisibilityChangedListener<ViewPagerCarouselModel_, ViewPagerCarousel> listener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = listener;
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ positionCarousel(int positionCarousel) {
        onMutation();
        this.positionCarousel_Int = positionCarousel;
        return this;
    }

    public int positionCarousel() {
        return this.positionCarousel_Int;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ onClick(Function1<? super Integer, Unit> onClick) {
        onMutation();
        this.onClick_Function1 = onClick;
        return this;
    }

    public Function1<? super Integer, Unit> onClick() {
        return this.onClick_Function1;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    public ViewPagerCarouselModel_ models(List<? extends EpoxyModel<?>> models) {
        if (models == null) {
            throw new IllegalArgumentException("models cannot be null");
        }
        this.assignedAttributes_epoxyGeneratedModel.set(2);
        onMutation();
        this.models_List = models;
        return this;
    }

    public List<? extends EpoxyModel<?>> models() {
        return this.models_List;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: id */
    public ViewPagerCarouselModel_ mo6616id(long p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: id */
    public ViewPagerCarouselModel_ mo6621id(Number... p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: id */
    public ViewPagerCarouselModel_ mo6617id(long p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: id */
    public ViewPagerCarouselModel_ mo6618id(CharSequence p0) {
        super.id(p0);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: id */
    public ViewPagerCarouselModel_ mo6620id(CharSequence p0, CharSequence... p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: id */
    public ViewPagerCarouselModel_ mo6619id(CharSequence p0, long p1) {
        super.id(p0, p1);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ViewPagerCarousel> layout(int p0) {
        throw new UnsupportedOperationException("Layout resources are unsupported with programmatic views.");
    }

    @Override // com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarouselModelBuilder
    /* renamed from: spanSizeOverride */
    public ViewPagerCarouselModel_ mo6622spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback p0) {
        super.spanSizeOverride(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ViewPagerCarousel> show() {
        super.show();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ViewPagerCarousel> show(boolean p0) {
        super.show(p0);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ViewPagerCarousel> hide() {
        super.hide();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        throw new UnsupportedOperationException("Layout resources are unsupported for views created programmatically.");
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public EpoxyModel<ViewPagerCarousel> reset() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.assignedAttributes_epoxyGeneratedModel.clear();
        this.positionCarousel_Int = 0;
        this.onClick_Function1 = null;
        this.models_List = null;
        super.reset();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if ((o instanceof ViewPagerCarouselModel_) && super.equals(o)) {
            ViewPagerCarouselModel_ viewPagerCarouselModel_ = (ViewPagerCarouselModel_) o;
            if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (viewPagerCarouselModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (viewPagerCarouselModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (viewPagerCarouselModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (viewPagerCarouselModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
                return false;
            }
            Function1<? super Integer, Unit> function1 = this.onClick_Function1;
            if (function1 == null ? viewPagerCarouselModel_.onClick_Function1 == null : function1.equals(viewPagerCarouselModel_.onClick_Function1)) {
                List<? extends EpoxyModel<?>> list = this.models_List;
                List<? extends EpoxyModel<?>> list2 = viewPagerCarouselModel_.models_List;
                return list == null ? list2 == null : list.equals(list2);
            }
            return false;
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int hashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel == null ? 0 : 1)) * 31;
        Function1<? super Integer, Unit> function1 = this.onClick_Function1;
        int hashCode2 = (hashCode + (function1 != null ? function1.hashCode() : 0)) * 31;
        List<? extends EpoxyModel<?>> list = this.models_List;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "ViewPagerCarouselModel_{positionCarousel_Int=" + this.positionCarousel_Int + ", models_List=" + this.models_List + "}" + super.toString();
    }
}
