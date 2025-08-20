package com.softlabs.bet20.architecture.features.comboboost;

import com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager;
import com.softlabs.core.extensions.NumberKt;
import io.sentry.protocol.Device;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: ComboBoostOddManager.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManagerImpl;", "Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManager;", "()V", "_oddFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManager$ComboBoostOdd;", "isUserAddNewOutcome", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastShowedOdd", "", "Ljava/lang/Float;", "oddFlow", "Lkotlinx/coroutines/flow/Flow;", "getOddFlow", "()Lkotlinx/coroutines/flow/Flow;", "emitOdd", "", Device.JsonKeys.MODEL, "userAddedNewOutcome", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ComboBoostOddManagerImpl implements ComboBoostOddManager {
    public static final int $stable = 8;
    private final MutableStateFlow<ComboBoostOddManager.ComboBoostOdd> _oddFlow = StateFlowKt.MutableStateFlow(null);
    private AtomicBoolean isUserAddNewOutcome = new AtomicBoolean(false);
    private Float lastShowedOdd;

    @Override // com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager
    public Flow<ComboBoostOddManager.ComboBoostOdd> getOddFlow() {
        return FlowKt.filterNotNull(FlowKt.onEach(this._oddFlow, new ComboBoostOddManagerImpl$oddFlow$1(this, null)));
    }

    @Override // com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager
    public void emitOdd(ComboBoostOddManager.ComboBoostOdd model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.isUserAddNewOutcome.get()) {
            this.isUserAddNewOutcome.set(false);
            if (model.getOdd() > 1.0f && model.getOdd() >= NumberKt.orZero(this.lastShowedOdd)) {
                this._oddFlow.tryEmit(model);
            } else {
                this._oddFlow.tryEmit(null);
            }
        }
    }

    @Override // com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager
    public void userAddedNewOutcome() {
        this.isUserAddNewOutcome.set(true);
    }
}
