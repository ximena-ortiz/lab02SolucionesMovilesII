package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ItemHomelobbyUserBalanceBannerBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BalanceBannerViewItem.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0007J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/BalanceBannerViewItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemHomelobbyUserBalanceBannerBinding;", "setClickDepositAction", "", "action", "Lkotlin/Function0;", "setClickRootAction", "setData", "data", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BalanceBannerViewItem extends FrameLayout {
    public static final int $stable = 8;
    private final ItemHomelobbyUserBalanceBannerBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BalanceBannerViewItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_homelobby_user_balance_banner);
        ItemHomelobbyUserBalanceBannerBinding bind = ItemHomelobbyUserBalanceBannerBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.depositButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        bind.balanceBanner.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BalanceBannerViewItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_homelobby_user_balance_banner);
        ItemHomelobbyUserBalanceBannerBinding bind = ItemHomelobbyUserBalanceBannerBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.depositButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        bind.balanceBanner.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    public final void setData(String str) {
        if (str != null) {
            this.binding.loaderView.cancelAnimation();
            this.binding.loaderView.setVisibility(8);
            this.binding.balanceTextView.setText(str);
            return;
        }
        this.binding.loaderView.playAnimation();
        this.binding.loaderView.setVisibility(0);
    }

    public final void setClickRootAction(final Function0<Unit> function0) {
        this.binding.balanceBanner.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItem$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BalanceBannerViewItem.setClickRootAction$lambda$0(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickRootAction$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setClickDepositAction(final Function0<Unit> function0) {
        this.binding.depositButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.BalanceBannerViewItem$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BalanceBannerViewItem.setClickDepositAction$lambda$1(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickDepositAction$lambda$1(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }
}
