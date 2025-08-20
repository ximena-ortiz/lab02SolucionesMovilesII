package com.softlabs.bet20.architecture.features.personalDetails.epoxy;

import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ButtonTransparentGreenBorderBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RequestToChangeDataButton.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\f\u0010\u0007\u001a\u00020\u0005*\u00020\u0002H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/personalDetails/epoxy/RequestToChangeDataButton;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ButtonTransparentGreenBorderBinding;", "onClick", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RequestToChangeDataButton extends ViewBindingKotlinModel<ButtonTransparentGreenBorderBinding> {
    public static final int $stable = 0;
    private final Function0<Unit> onClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestToChangeDataButton(Function0<Unit> onClick) {
        super(R.layout.button_transparent_green_border);
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ButtonTransparentGreenBorderBinding buttonTransparentGreenBorderBinding) {
        Intrinsics.checkNotNullParameter(buttonTransparentGreenBorderBinding, "<this>");
        buttonTransparentGreenBorderBinding.requestToChangeDataButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.personalDetails.epoxy.RequestToChangeDataButton$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RequestToChangeDataButton.bind$lambda$0(RequestToChangeDataButton.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(RequestToChangeDataButton this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClick.invoke();
    }
}
