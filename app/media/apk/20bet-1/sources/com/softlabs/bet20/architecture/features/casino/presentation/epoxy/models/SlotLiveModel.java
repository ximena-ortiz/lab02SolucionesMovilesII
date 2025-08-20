package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models;

import android.view.View;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel;
import com.softlabs.bet20.databinding.ViewCasinoSlotLiveBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SlotLiveModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0007J\f\u0010\b\u001a\u00020\u0005*\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/SlotLiveModel;", "Lcom/softlabs/bet20/architecture/core/view/utils/ViewBindingKotlinModel;", "Lcom/softlabs/bet20/databinding/ViewCasinoSlotLiveBinding;", "onSlotsClicked", "Lkotlin/Function0;", "", "onLiveClicked", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "bind", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SlotLiveModel extends ViewBindingKotlinModel<ViewCasinoSlotLiveBinding> {
    public static final int $stable = 0;
    private final Function0<Unit> onLiveClicked;
    private final Function0<Unit> onSlotsClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlotLiveModel(Function0<Unit> onSlotsClicked, Function0<Unit> onLiveClicked) {
        super(R.layout.view_casino_slot_live);
        Intrinsics.checkNotNullParameter(onSlotsClicked, "onSlotsClicked");
        Intrinsics.checkNotNullParameter(onLiveClicked, "onLiveClicked");
        this.onSlotsClicked = onSlotsClicked;
        this.onLiveClicked = onLiveClicked;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(SlotLiveModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onSlotsClicked.invoke();
    }

    @Override // com.softlabs.bet20.architecture.core.view.utils.ViewBindingKotlinModel
    public void bind(ViewCasinoSlotLiveBinding viewCasinoSlotLiveBinding) {
        Intrinsics.checkNotNullParameter(viewCasinoSlotLiveBinding, "<this>");
        viewCasinoSlotLiveBinding.slots.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SlotLiveModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SlotLiveModel.bind$lambda$0(SlotLiveModel.this, view);
            }
        });
        viewCasinoSlotLiveBinding.live.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SlotLiveModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SlotLiveModel.bind$lambda$1(SlotLiveModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$1(SlotLiveModel this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onLiveClicked.invoke();
    }
}
