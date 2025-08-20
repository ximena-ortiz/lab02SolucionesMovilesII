package com.softlabs.bet20.architecture.core.common.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.GlobalKt;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewPagerCarousel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0011H\u0017J\b\u0010\u0013\u001a\u00020\u0011H\u0014J\u001a\u0010\u0014\u001a\u00020\u00112\u0010\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u0016H\u0017J\u001e\u0010\u0018\u001a\u00020\u00112\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0007J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\tH\u0007R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/epoxy/ViewPagerCarousel;", "Lcom/airbnb/epoxy/EpoxyRecyclerView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentPosition", "Ljava/lang/Integer;", "isAttached", "", "onSnapPositionChangeListener", "Lkotlin/Function1;", "", "clear", Session.JsonKeys.INIT, "setModels", "models", "", "Lcom/airbnb/epoxy/EpoxyModel;", "setOnClick", "action", "setPositionCarousel", GlobalKt.STORY_POSITION, "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ViewPagerCarousel extends EpoxyRecyclerView {
    public static final int $stable = 8;
    private Integer currentPosition;
    private boolean isAttached;
    private Function1<? super Integer, Unit> onSnapPositionChangeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerCarousel(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isAttached = true;
        SnapOnScrollListenerKt.attachSnapHelperWithListener$default(this, new PagerSnapHelper(), null, new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarousel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (ViewPagerCarousel.this.isAttached) {
                    ViewPagerCarousel.this.currentPosition = Integer.valueOf(i);
                    Function1 function1 = ViewPagerCarousel.this.onSnapPositionChangeListener;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                }
            }
        }, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerCarousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isAttached = true;
        SnapOnScrollListenerKt.attachSnapHelperWithListener$default(this, new PagerSnapHelper(), null, new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarousel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                if (ViewPagerCarousel.this.isAttached) {
                    ViewPagerCarousel.this.currentPosition = Integer.valueOf(i);
                    Function1 function1 = ViewPagerCarousel.this.onSnapPositionChangeListener;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i));
                    }
                }
            }
        }, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPagerCarousel(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isAttached = true;
        SnapOnScrollListenerKt.attachSnapHelperWithListener$default(this, new PagerSnapHelper(), null, new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarousel.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2) {
                if (ViewPagerCarousel.this.isAttached) {
                    ViewPagerCarousel.this.currentPosition = Integer.valueOf(i2);
                    Function1 function1 = ViewPagerCarousel.this.onSnapPositionChangeListener;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i2));
                    }
                }
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void init() {
        super.init();
        setItemSpacingDp(0);
    }

    public final void setPositionCarousel(int i) {
        RecyclerView.LayoutManager layoutManager;
        Integer num = this.currentPosition;
        if ((num != null && num.intValue() == i) || (layoutManager = getLayoutManager()) == null) {
            return;
        }
        layoutManager.scrollToPosition(i);
    }

    public final void setOnClick(final Function1<? super Integer, Unit> function1) {
        this.onSnapPositionChangeListener = new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.core.common.epoxy.ViewPagerCarousel$setOnClick$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        };
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void setModels(List<? extends EpoxyModel<?>> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        super.setModels(models);
    }

    @Override // com.airbnb.epoxy.EpoxyRecyclerView
    public void clear() {
        super.clear();
    }
}
