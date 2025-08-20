package com.softlabs.userinfo.domain.user.domain.userContactData;

import com.softlabs.userinfo.domain.user.domain.UserContactData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: UserContactDataManager.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManagerImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;", "()V", "_userContactData", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "userContactDataFlow", "Lkotlinx/coroutines/flow/Flow;", "getUserContactDataFlow", "()Lkotlinx/coroutines/flow/Flow;", "clear", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "userContactData", "(Lcom/softlabs/userinfo/domain/user/domain/UserContactData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserContactDataManagerImpl implements UserContactDataManager {
    private final MutableStateFlow<UserContactData> _userContactData = StateFlowKt.MutableStateFlow(null);

    @Override // com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager
    public Flow<UserContactData> getUserContactDataFlow() {
        return FlowKt.filterNotNull(this._userContactData);
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager
    public Object save(UserContactData userContactData, Continuation<? super Unit> continuation) {
        Object emit = this._userContactData.emit(userContactData, continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    @Override // com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager
    public Object clear(Continuation<? super Unit> continuation) {
        Object emit = this._userContactData.emit(null, continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }
}
