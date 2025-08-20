package com.softlabs.bet20.architecture.core.common.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.common.base.BaseActivity$openSupportWindow$1", f = "BaseActivity.kt", i = {1}, l = {643, 645}, m = "invokeSuspend", n = {"firstName"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class BaseActivity$openSupportWindow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ BaseActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseActivity$openSupportWindow$1(BaseActivity baseActivity, Continuation<? super BaseActivity$openSupportWindow$1> continuation) {
        super(2, continuation);
        this.this$0 = baseActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseActivity$openSupportWindow$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseActivity$openSupportWindow$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            java.lang.String r2 = ""
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r0 = r6.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.core.common.base.BaseActivity r7 = r6.this$0
            com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager r7 = com.softlabs.bet20.architecture.core.common.base.BaseActivity.access$getUserContactDataManager(r7)
            kotlinx.coroutines.flow.Flow r7 = r7.getUserContactDataFlow()
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r5
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r7, r1)
            if (r7 != r0) goto L3e
            return r0
        L3e:
            com.softlabs.userinfo.domain.user.domain.UserContactData r7 = (com.softlabs.userinfo.domain.user.domain.UserContactData) r7
            if (r7 == 0) goto L47
            java.lang.String r7 = r7.getFirstName()
            goto L48
        L47:
            r7 = r3
        L48:
            if (r7 != 0) goto L4b
            r7 = r2
        L4b:
            com.softlabs.bet20.architecture.core.common.base.BaseActivity r1 = r6.this$0
            com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager r1 = com.softlabs.bet20.architecture.core.common.base.BaseActivity.access$getUserContactDataManager(r1)
            kotlinx.coroutines.flow.Flow r1 = r1.getUserContactDataFlow()
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.L$0 = r7
            r6.label = r4
            java.lang.Object r1 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r1, r5)
            if (r1 != r0) goto L63
            return r0
        L63:
            r0 = r7
            r7 = r1
        L65:
            com.softlabs.userinfo.domain.user.domain.UserContactData r7 = (com.softlabs.userinfo.domain.user.domain.UserContactData) r7
            if (r7 == 0) goto L6d
            java.lang.String r3 = r7.getEmail()
        L6d:
            if (r3 != 0) goto L70
            goto L71
        L70:
            r2 = r3
        L71:
            com.softlabs.bet20.architecture.core.common.base.BaseActivity r7 = r6.this$0
            com.softlabs.bet20.architecture.core.common.base.BaseActivity.access$createSupportWindow(r7, r0, r2)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.common.base.BaseActivity$openSupportWindow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
