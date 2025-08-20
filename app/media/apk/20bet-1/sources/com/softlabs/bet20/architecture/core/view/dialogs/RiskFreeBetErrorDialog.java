package com.softlabs.bet20.architecture.core.view.dialogs;

import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.ButtonParameters;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DefaultDialogModel;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DescriptionText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetErrorDialog.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/dialogs/RiskFreeBetErrorDialog;", "Lcom/softlabs/bet20/architecture/core/view/dialogs/DefaultDialog;", "onCheckRulesClick", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getOnCheckRulesClick", "()Lkotlin/jvm/functions/Function0;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RiskFreeBetErrorDialog extends DefaultDialog {
    public static final int $stable = 0;
    private final Function0<Unit> onCheckRulesClick;

    public final Function0<Unit> getOnCheckRulesClick() {
        return this.onCheckRulesClick;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiskFreeBetErrorDialog(final Function0<Unit> onCheckRulesClick) {
        super(new DefaultDialogModel(R.string.cannot_be_placed, new DescriptionText.DescriptionTextResource(R.string.risk_free_bet_cannot_be_placed), Integer.valueOf((int) R.raw.no_permissions_anim), new ButtonParameters(R.string.ok, null, false, 6, null), new ButtonParameters(R.string.check_rules, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.RiskFreeBetErrorDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                onCheckRulesClick.invoke();
            }
        }, true)));
        Intrinsics.checkNotNullParameter(onCheckRulesClick, "onCheckRulesClick");
        this.onCheckRulesClick = onCheckRulesClick;
    }
}
