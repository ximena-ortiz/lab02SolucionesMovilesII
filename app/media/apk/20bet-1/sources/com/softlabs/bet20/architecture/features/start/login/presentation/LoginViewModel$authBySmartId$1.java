package com.softlabs.bet20.architecture.features.start.login.presentation;

import com.softlabs.bet20.architecture.features.smart_id.data.SmartIdData;
import io.sentry.protocol.Response;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoginViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.login.presentation.LoginViewModel$authBySmartId$1", f = "LoginViewModel.kt", i = {1}, l = {Opcodes.INVOKESTATIC, Opcodes.ATHROW, 196}, m = "invokeSuspend", n = {Response.TYPE}, s = {"L$1"})
/* loaded from: classes6.dex */
public final class LoginViewModel$authBySmartId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SmartIdData $smartIdData;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$authBySmartId$1(LoginViewModel loginViewModel, SmartIdData smartIdData, Continuation<? super LoginViewModel$authBySmartId$1> continuation) {
        super(2, continuation);
        this.this$0 = loginViewModel;
        this.$smartIdData = smartIdData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginViewModel$authBySmartId$1 loginViewModel$authBySmartId$1 = new LoginViewModel$authBySmartId$1(this.this$0, this.$smartIdData, continuation);
        loginViewModel$authBySmartId$1.L$0 = obj;
        return loginViewModel$authBySmartId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$authBySmartId$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:7:0x0013, B:36:0x00bb, B:12:0x0028, B:25:0x0080, B:27:0x008b, B:29:0x0093, B:32:0x009b, B:33:0x00aa, B:15:0x0033, B:21:0x0068, B:18:0x0044), top: B:45:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:7:0x0013, B:36:0x00bb, B:12:0x0028, B:25:0x0080, B:27:0x008b, B:29:0x0093, B:32:0x009b, B:33:0x00aa, B:15:0x0033, B:21:0x0068, B:18:0x0044), top: B:45:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.login.presentation.LoginViewModel$authBySmartId$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
