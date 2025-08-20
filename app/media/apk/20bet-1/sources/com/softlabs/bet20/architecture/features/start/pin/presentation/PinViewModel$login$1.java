package com.softlabs.bet20.architecture.features.start.pin.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PinViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$login$1", f = "PinViewModel.kt", i = {}, l = {295, 297}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class PinViewModel$login$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onLogout;
    final /* synthetic */ Function1<String, Unit> $onSuccess;
    final /* synthetic */ String $secretPassword;
    Object L$0;
    int label;
    final /* synthetic */ PinViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PinViewModel$login$1(PinViewModel pinViewModel, String str, Function1<? super String, Unit> function1, Function0<Unit> function0, Continuation<? super PinViewModel$login$1> continuation) {
        super(1, continuation);
        this.this$0 = pinViewModel;
        this.$secretPassword = str;
        this.$onSuccess = function1;
        this.$onLogout = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PinViewModel$login$1(this.this$0, this.$secretPassword, this.$onSuccess, this.$onLogout, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PinViewModel$login$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L21
            if (r1 == r2) goto L1d
            if (r1 != r4) goto L15
            java.lang.Object r0 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L78
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L43
            goto L3c
        L21:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r9 = r8.this$0
            java.lang.String r1 = r8.$secretPassword
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L43
            com.softlabs.secure.domain.usecase.AuthBySignUseCase r9 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getAuthBySignUseCase$p(r9)     // Catch: java.lang.Throwable -> L43
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData r5 = new com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData     // Catch: java.lang.Throwable -> L43
            r5.<init>(r1, r3, r4, r3)     // Catch: java.lang.Throwable -> L43
            r8.label = r2     // Catch: java.lang.Throwable -> L43
            java.lang.Object r9 = r9.execute2(r5, r8)     // Catch: java.lang.Throwable -> L43
            if (r9 != r0) goto L3c
            return r0
        L3c:
            com.softlabs.network.retrofit.ApiResult r9 = (com.softlabs.network.retrofit.ApiResult) r9     // Catch: java.lang.Throwable -> L43
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)     // Catch: java.lang.Throwable -> L43
            goto L4e
        L43:
            r9 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)
        L4e:
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r1 = r8.this$0
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r2 = r8.$onSuccess
            boolean r5 = kotlin.Result.m7710isSuccessimpl(r9)
            if (r5 == 0) goto L79
            r5 = r9
            com.softlabs.network.retrofit.ApiResult r5 = (com.softlabs.network.retrofit.ApiResult) r5
            com.softlabs.core.dispatchers.AppDispatchers r6 = com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel.access$getDispatchers$p(r1)
            kotlinx.coroutines.CoroutineDispatcher r6 = r6.getMain()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$login$1$2$1 r7 = new com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$login$1$2$1
            r7.<init>(r1, r5, r2, r3)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8.L$0 = r9
            r8.label = r4
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r8)
            if (r1 != r0) goto L77
            return r0
        L77:
            r0 = r9
        L78:
            r9 = r0
        L79:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r8.$onLogout
            com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel r1 = r8.this$0
            java.lang.Throwable r9 = kotlin.Result.m7706exceptionOrNullimpl(r9)
            if (r9 == 0) goto La0
            timber.log.Timber$Forest r2 = timber.log.Timber.Forest
            r2.e(r9)
            boolean r9 = r9 instanceof javax.crypto.BadPaddingException
            if (r9 == 0) goto L90
            r0.invoke()
            goto La0
        L90:
            kotlinx.coroutines.flow.MutableSharedFlow r9 = r1.getErrorMessageFlow()
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r0 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message
            java.lang.String r1 = r1.getConnectionError()
            r0.<init>(r1)
            r9.tryEmit(r0)
        La0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.pin.presentation.PinViewModel$login$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
