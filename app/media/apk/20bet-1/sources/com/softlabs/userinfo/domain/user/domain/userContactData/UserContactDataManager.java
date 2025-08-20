package com.softlabs.userinfo.domain.user.domain.userContactData;

import com.softlabs.userinfo.domain.user.domain.UserContactData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: UserContactDataManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0007\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;", "", "userContactDataFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "getUserContactDataFlow", "()Lkotlinx/coroutines/flow/Flow;", "clear", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "userContactData", "(Lcom/softlabs/userinfo/domain/user/domain/UserContactData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UserContactDataManager {
    Object clear(Continuation<? super Unit> continuation);

    Flow<UserContactData> getUserContactDataFlow();

    Object save(UserContactData userContactData, Continuation<? super Unit> continuation);
}
