package com.softlabs.bet20.architecture.features.home.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handleVerifyCode$1", f = "HomeViewModel.kt", i = {}, l = {Opcodes.IF_ICMPGE, 172}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$handleVerifyCode$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ Function0<Unit> $onComplete;
    Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$handleVerifyCode$1(HomeViewModel homeViewModel, String str, Function0<Unit> function0, Continuation<? super HomeViewModel$handleVerifyCode$1> continuation) {
        super(1, continuation);
        this.this$0 = homeViewModel;
        this.$code = str;
        this.$onComplete = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HomeViewModel$handleVerifyCode$1(this.this$0, this.$code, this.$onComplete, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((HomeViewModel$handleVerifyCode$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r0 = r6.L$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L83
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L39
            goto L32
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel r7 = r6.this$0
            java.lang.String r1 = r6.$code
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L39
            r6.label = r3     // Catch: java.lang.Throwable -> L39
            java.lang.Object r7 = com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel.access$replaceByShared(r7, r1, r6)     // Catch: java.lang.Throwable -> L39
            if (r7 != r0) goto L32
            return r0
        L32:
            com.softlabs.network.retrofit.ApiResult r7 = (com.softlabs.network.retrofit.ApiResult) r7     // Catch: java.lang.Throwable -> L39
            java.lang.Object r7 = kotlin.Result.m7703constructorimpl(r7)     // Catch: java.lang.Throwable -> L39
            goto L44
        L39:
            r7 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m7703constructorimpl(r7)
        L44:
            com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel r1 = r6.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r6.$onComplete
            boolean r4 = kotlin.Result.m7710isSuccessimpl(r7)
            if (r4 == 0) goto L84
            r4 = r7
            com.softlabs.network.retrofit.ApiResult r4 = (com.softlabs.network.retrofit.ApiResult) r4
            boolean r5 = r4 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r5 == 0) goto L64
            com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase r0 = com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel.access$getCouponUseCase$p(r1)
            com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handleVerifyCode$1$2$1 r1 = new com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handleVerifyCode$1$2$1
            r1.<init>()
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.getCoupon(r1)
            goto L84
        L64:
            boolean r3 = r4 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r3 == 0) goto L84
            kotlinx.coroutines.flow.MutableSharedFlow r1 = r1.getErrorMessageFlow()
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r3 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message
            com.softlabs.network.retrofit.ApiResult$Error r4 = (com.softlabs.network.retrofit.ApiResult.Error) r4
            java.lang.String r4 = r4.getMessage()
            r3.<init>(r4)
            r6.L$0 = r7
            r6.label = r2
            java.lang.Object r1 = r1.emit(r3, r6)
            if (r1 != r0) goto L82
            return r0
        L82:
            r0 = r7
        L83:
            r7 = r0
        L84:
            java.lang.Throwable r7 = kotlin.Result.m7706exceptionOrNullimpl(r7)
            if (r7 == 0) goto L8f
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r7)
        L8f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$handleVerifyCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
