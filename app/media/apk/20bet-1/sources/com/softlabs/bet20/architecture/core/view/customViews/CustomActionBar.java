package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragmentKt;
import com.softlabs.bet20.databinding.ActionbarCustomBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CustomActionBar.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJb\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00162\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\tJ\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006#"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/CustomActionBar;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ActionbarCustomBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/ActionbarCustomBinding;", Session.JsonKeys.INIT, "", "iconAsCross", "", GlobalKt.ARG_TITLE, "", "onBackClicked", "Lkotlin/Function0;", "onBalanceClicked", "onInfoClicked", "subTitle", "statusBarHeight", "setMenuIcon", "iconId", "setMenuItemClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/core/view/customViews/CustomActionBar$OnMenuItemClickListener;", "updateBalance", "balance", "OnMenuItemClickListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomActionBar extends RelativeLayout {
    public static final int $stable = 8;
    private final ActionbarCustomBinding binding;

    /* compiled from: CustomActionBar.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/CustomActionBar$OnMenuItemClickListener;", "", "onMenuItemCLick", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnMenuItemClickListener {
        void onMenuItemCLick();
    }

    public final ActionbarCustomBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomActionBar(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomActionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomActionBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ActionbarCustomBinding inflate = ActionbarCustomBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final void init(boolean z, String title, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, String str, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.binding.titleTextView.setText(title);
        if (str != null) {
            this.binding.subtitleTextView.setVisibility(0);
            this.binding.subtitleTextView.setText(str);
        }
        if (z) {
            this.binding.backImageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_close));
        }
        if (function02 != null) {
            this.binding.balanceLabelHolder.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            this.binding.balanceLabelHolder.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
        }
        if (function0 != null) {
            this.binding.backImageView.setVisibility(0);
            this.binding.backImageView.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            this.binding.backImageView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
        } else {
            this.binding.backImageView.setVisibility(8);
            this.binding.titleTextView.setPadding((int) getResources().getDimension(R.dimen.padding2x), 0, 0, 0);
        }
        if (function03 != null) {
            this.binding.icInfo.setVisibility(0);
            this.binding.icInfo.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
        }
        this.binding.statusBarLine.setGuidelineBegin(i);
        this.binding.getRoot().getLayoutParams().height = i + AccountVerificationFragmentKt.getPx(56);
    }

    public final void setMenuItemClickListener(final OnMenuItemClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.binding.menuItem.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomActionBar.setMenuItemClickListener$lambda$3(CustomActionBar.OnMenuItemClickListener.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMenuItemClickListener$lambda$3(OnMenuItemClickListener listener, View view) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.onMenuItemCLick();
    }

    public final void setMenuIcon(int i) {
        this.binding.menuItem.setImageResource(i);
        this.binding.menuItem.setVisibility(0);
    }

    public final void updateBalance(String str) {
        LinearLayout balanceLabelHolder = this.binding.balanceLabelHolder;
        Intrinsics.checkNotNullExpressionValue(balanceLabelHolder, "balanceLabelHolder");
        balanceLabelHolder.setVisibility(str != null ? 0 : 8);
        this.binding.balanceLabel.setText(str);
    }
}
