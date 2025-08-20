package com.softlabs.bet20.architecture.features.casino.presentation.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ViewCasinoActionBarBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoActionBar.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ@\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\tJ\u0010\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/views/CasinoActionBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewCasinoActionBarBinding;", Session.JsonKeys.INIT, "", "iconAsCross", "", GlobalKt.ARG_TITLE, "", "onBackClicked", "Lkotlin/Function0;", "onBalanceClicked", "statusBarHeight", "updateBalance", "balance", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoActionBar extends LinearLayout {
    public static final int $stable = 8;
    private final ViewCasinoActionBarBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CasinoActionBar(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CasinoActionBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoActionBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewCasinoActionBarBinding inflate = ViewCasinoActionBarBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void init$default(CasinoActionBar casinoActionBar, boolean z, Object obj, Function0 function0, Function0 function02, int i, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        boolean z2 = z;
        Function0<Unit> function03 = function02;
        if ((i2 & 8) != 0) {
            function03 = null;
        }
        casinoActionBar.init(z2, obj, function0, function03, i);
    }

    public final void init(boolean z, Object title, final Function0<Unit> onBackClicked, final Function0<Unit> function0, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onBackClicked, "onBackClicked");
        if (title instanceof Integer) {
            this.binding.actionBarTitle.setText(((Number) title).intValue());
        } else if (title instanceof String) {
            this.binding.actionBarTitle.setText((CharSequence) title);
        }
        if (z) {
            this.binding.actionBarIconBack.setImageDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_close));
        }
        if (function0 != null) {
            this.binding.balanceLabelHolder.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
            this.binding.balanceLabelHolder.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
        }
        this.binding.actionBarIconBack.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        this.binding.actionBarIconBack.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CasinoActionBar.init$lambda$1(Function0.this, view);
            }
        });
        this.binding.statusBarLine.setGuidelineBegin(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(Function0 onBackClicked, View view) {
        Intrinsics.checkNotNullParameter(onBackClicked, "$onBackClicked");
        onBackClicked.invoke();
    }

    public final void updateBalance(String str) {
        if (str != null) {
            this.binding.balanceLabelHolder.setVisibility(0);
            this.binding.balanceLabel.setText(str);
            return;
        }
        this.binding.balanceLabelHolder.setVisibility(8);
    }
}
