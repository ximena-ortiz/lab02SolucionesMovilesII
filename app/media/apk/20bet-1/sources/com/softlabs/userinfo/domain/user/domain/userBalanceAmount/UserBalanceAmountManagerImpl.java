package com.softlabs.userinfo.domain.user.domain.userBalanceAmount;

import com.softlabs.userinfo.domain.user.domain.UserBalanceAmount;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: UserBalanceAmountManager.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userBalanceAmount/UserBalanceAmountManager;", "()V", "_balanceFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/userinfo/domain/user/domain/UserBalanceAmount;", "balanceFlow", "Lkotlinx/coroutines/flow/Flow;", "getBalanceFlow", "()Lkotlinx/coroutines/flow/Flow;", "save", "", "balance", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserBalanceAmountManagerImpl implements UserBalanceAmountManager {
    private final MutableStateFlow<UserBalanceAmount> _balanceFlow = StateFlowKt.MutableStateFlow(null);

    @Override // com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager
    public Flow<UserBalanceAmount> getBalanceFlow() {
        return FlowKt.filterNotNull(this._balanceFlow);
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userBalanceAmount.UserBalanceAmountManager
    public Object save(String str, Continuation<? super Unit> continuation) {
        MutableStateFlow<UserBalanceAmount> mutableStateFlow = this._balanceFlow;
        if (str == null) {
            str = "";
        }
        Object emit = mutableStateFlow.emit(new UserBalanceAmount(str), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }
}
