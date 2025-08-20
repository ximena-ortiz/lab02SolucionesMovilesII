package com.softlabs.userinfo.domain.user.domain.userBonusAmounts;

import com.softlabs.userinfo.domain.user.domain.UserBonusAmounts;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: UserBonusAmountsManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userBonusAmounts/UserBonusAmountsManager;", "", "userBonusAmountsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/userinfo/domain/user/domain/UserBonusAmounts;", "getUserBonusAmountsFlow", "()Lkotlinx/coroutines/flow/Flow;", "save", "", "userBonusAmounts", "(Lcom/softlabs/userinfo/domain/user/domain/UserBonusAmounts;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UserBonusAmountsManager {
    Flow<UserBonusAmounts> getUserBonusAmountsFlow();

    Object save(UserBonusAmounts userBonusAmounts, Continuation<? super Unit> continuation);
}
