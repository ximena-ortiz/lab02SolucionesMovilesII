package com.softlabs.bet20.architecture.core.common.eventlist.presentation;

import android.content.Context;
import com.airbnb.epoxy.EpoxyController;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListController.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\b\u0010#\u001a\u00020\nH\u0014J\u0016\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListController;", "Lcom/airbnb/epoxy/EpoxyController;", "context", "Landroid/content/Context;", "emptyModel", "Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "leagueSeparatorVisibility", "", "onClickErrorCallback", "Lkotlin/Function0;", "", "isWrapHeightPlaceHolder", "topMargin", "", "defaultBottomPadding", "canHasOutrightView", "onTouchOutcomeCallback", "Lkotlin/Function1;", "(Landroid/content/Context;Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;ZLkotlin/jvm/functions/Function0;ZIIZLkotlin/jvm/functions/Function1;)V", "getContext", "()Landroid/content/Context;", "currentBottomPadding", "displayWidth", "dpToPx", "getEmptyModel", "()Lcom/softlabs/bet20/architecture/core/common/base/PlaceHolderModel;", "getOnClickErrorCallback", "()Lkotlin/jvm/functions/Function0;", "value", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "presentationState", "getPresentationState", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "setPresentationState", "(Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;)V", "buildModels", "onCouponVisibilityChange", "couponVisible", "fastBetEnabled", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventListController extends EpoxyController {
    public static final int $stable = 8;
    private final boolean canHasOutrightView;
    private final Context context;
    private int currentBottomPadding;
    private final int defaultBottomPadding;
    private final int displayWidth;
    private final int dpToPx;
    private final PlaceHolderModel emptyModel;
    private final boolean isWrapHeightPlaceHolder;
    private final boolean leagueSeparatorVisibility;
    private final Function0<Unit> onClickErrorCallback;
    private final Function1<Integer, Unit> onTouchOutcomeCallback;
    private EventPresentationState presentationState;
    private final int topMargin;

    public /* synthetic */ EventListController(Context context, PlaceHolderModel placeHolderModel, boolean z, Function0 function0, boolean z2, int i, int i2, boolean z3, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : placeHolderModel, (i3 & 4) != 0 ? true : z, (i3 & 8) != 0 ? null : function0, (i3 & 16) != 0 ? true : z2, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? 0 : i2, z3, (i3 & 256) != 0 ? null : function1);
    }

    public final Context getContext() {
        return this.context;
    }

    public final PlaceHolderModel getEmptyModel() {
        return this.emptyModel;
    }

    public final Function0<Unit> getOnClickErrorCallback() {
        return this.onClickErrorCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventListController(Context context, PlaceHolderModel placeHolderModel, boolean z, Function0<Unit> function0, boolean z2, int i, int i2, boolean z3, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.emptyModel = placeHolderModel;
        this.leagueSeparatorVisibility = z;
        this.onClickErrorCallback = function0;
        this.isWrapHeightPlaceHolder = z2;
        this.topMargin = i;
        this.defaultBottomPadding = i2;
        this.canHasOutrightView = z3;
        this.onTouchOutcomeCallback = function1;
        this.displayWidth = context.getResources().getDisplayMetrics().widthPixels;
        this.dpToPx = MetricsUtilsKt.dpToPx(1, context);
        this.currentBottomPadding = i2;
    }

    public final EventPresentationState getPresentationState() {
        return this.presentationState;
    }

    public final void setPresentationState(EventPresentationState eventPresentationState) {
        this.presentationState = eventPresentationState;
        requestModelBuild();
    }

    public final void onCouponVisibilityChange(boolean z, boolean z2) {
        int i;
        if (z && z2) {
            i = R.dimen.extraPaddingWithFastBet;
        } else {
            i = z ? R.dimen.extraPaddingWithCoupon : this.defaultBottomPadding;
        }
        this.currentBottomPadding = i;
        requestModelBuild();
    }

    @Override // com.airbnb.epoxy.EpoxyController
    protected void buildModels() {
        EventPresentationState eventPresentationState = this.presentationState;
        if (eventPresentationState != null) {
            EventListViewItemKt.buildEventListModel(this, eventPresentationState, this.displayWidth, this.dpToPx, this.context, this.emptyModel, this.onTouchOutcomeCallback, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListController$buildModels$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0<Unit> onClickErrorCallback = EventListController.this.getOnClickErrorCallback();
                    if (onClickErrorCallback != null) {
                        onClickErrorCallback.invoke();
                    }
                }
            }, this.leagueSeparatorVisibility, this.isWrapHeightPlaceHolder, this.topMargin, this.currentBottomPadding, this.canHasOutrightView);
        }
    }
}
