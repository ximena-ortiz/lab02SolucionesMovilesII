package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragmentKt;
import com.softlabs.bet20.databinding.ViewCasinoHeaderBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: HeaderModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\f\u0010\r\u001a\u00020\t*\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/HeaderModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ViewCasinoHeaderBinding;", "hasTopMargin", "", "textResource", "", "onClicked", "Lkotlin/Function0;", "", "(ZLjava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "getOnClicked", "()Lkotlin/jvm/functions/Function0;", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HeaderModel extends ViewBindingKotlinModel<ViewCasinoHeaderBinding> {
    public static final int $stable = 8;
    private final boolean hasTopMargin;
    private final Function0<Unit> onClicked;
    private final Object textResource;

    public /* synthetic */ HeaderModel(boolean z, Object obj, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, obj, (i & 4) != 0 ? null : function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderModel(boolean z, Object textResource, Function0<Unit> function0) {
        super(R.layout.view_casino_header);
        Intrinsics.checkNotNullParameter(textResource, "textResource");
        this.hasTopMargin = z;
        this.textResource = textResource;
        this.onClicked = function0;
    }

    public final Function0<Unit> getOnClicked() {
        return this.onClicked;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ViewCasinoHeaderBinding viewCasinoHeaderBinding) {
        Intrinsics.checkNotNullParameter(viewCasinoHeaderBinding, "<this>");
        Object obj = this.textResource;
        if (obj instanceof Integer) {
            viewCasinoHeaderBinding.headerText.setText(((Number) this.textResource).intValue());
        } else if (obj instanceof String) {
            viewCasinoHeaderBinding.headerText.setText((CharSequence) this.textResource);
        }
        ViewGroup.LayoutParams layoutParams = viewCasinoHeaderBinding.holder.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ((RecyclerView.LayoutParams) layoutParams).topMargin = this.hasTopMargin ? AccountVerificationFragmentKt.getPx(16) : AccountVerificationFragmentKt.getPx(0);
        if (this.onClicked == null) {
            TextView viewAllText = viewCasinoHeaderBinding.viewAllText;
            Intrinsics.checkNotNullExpressionValue(viewAllText, "viewAllText");
            viewAllText.setVisibility(8);
            return;
        }
        TextView viewAllText2 = viewCasinoHeaderBinding.viewAllText;
        Intrinsics.checkNotNullExpressionValue(viewAllText2, "viewAllText");
        viewAllText2.setVisibility(0);
        viewCasinoHeaderBinding.viewAllText.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        viewCasinoHeaderBinding.viewAllText.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.HeaderModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HeaderModel.bind$lambda$1(HeaderModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(HeaderModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClicked.invoke();
    }
}
