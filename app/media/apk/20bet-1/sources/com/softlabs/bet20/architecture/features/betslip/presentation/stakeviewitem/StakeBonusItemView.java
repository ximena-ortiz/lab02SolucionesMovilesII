package com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.databinding.ItemStakeBonusBinding;
import com.softlabs.core.domain.enums.BonusType;
import com.softlabs.preferences.data.RegistrationConstantsKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StakeBonusItemView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/stakeviewitem/StakeBonusItemView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemStakeBonusBinding;", "setClickAction", "", "action", "Lkotlin/Function0;", "setDisabled", "value", "", "setStake", "stake", "", "setType", RegistrationConstantsKt.ID_BONUSES_FIELD, "Lcom/softlabs/core/domain/enums/BonusType;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StakeBonusItemView extends LinearLayout {
    public static final int $stable = 8;
    private final ItemStakeBonusBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StakeBonusItemView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_stake_bonus);
        ItemStakeBonusBinding bind = ItemStakeBonusBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StakeBonusItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_stake_bonus);
        ItemStakeBonusBinding bind = ItemStakeBonusBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    public final void setStake(CharSequence stake) {
        Intrinsics.checkNotNullParameter(stake, "stake");
        this.binding.stakeTextView.setText(stake);
    }

    public final void setType(BonusType bonusType) {
        Intrinsics.checkNotNullParameter(bonusType, "bonusType");
        this.binding.bonusTypeImageView.setImageResource(bonusType == BonusType.RISK_FREE_BET ? R.drawable.ic_protected_risk : R.drawable.ic_bonus);
    }

    public final void setDisabled(boolean z) {
        this.binding.stakeHolder.setBackgroundResource(z ? R.drawable.bg_keyboard_input_disabled : R.drawable.bg_grad_bonus);
        this.binding.getRoot().setEnabled(!z);
    }

    public final void setClickAction(final Function0<Unit> function0) {
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.stakeviewitem.StakeBonusItemView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StakeBonusItemView.setClickAction$lambda$0(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickAction$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }
}
