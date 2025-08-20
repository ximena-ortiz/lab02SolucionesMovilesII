package com.softlabs.bet20.architecture.features.start.verification.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VerificationViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel$authBySign$1", f = "VerificationViewModel.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VerificationViewModel$authBySign$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $confirmationCode;
    int label;
    final /* synthetic */ VerificationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerificationViewModel$authBySign$1(VerificationViewModel verificationViewModel, String str, Continuation<? super VerificationViewModel$authBySign$1> continuation) {
        super(1, continuation);
        this.this$0 = verificationViewModel;
        this.$confirmationCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new VerificationViewModel$authBySign$1(this.this$0, this.$confirmationCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((VerificationViewModel$authBySign$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:5:0x000b, B:21:0x004b, B:10:0x001e, B:12:0x002d, B:18:0x0039, B:22:0x0052, B:23:0x0059), top: B:34:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:5:0x000b, B:21:0x004b, B:10:0x001e, B:12:0x002d, B:18:0x0039, B:22:0x0052, B:23:0x0059), top: B:34:0x0007 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L5a
            goto L4b
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel r6 = r5.this$0
            java.lang.String r1 = r5.$confirmationCode
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L5a
            com.softlabs.secure.domain.storage.SecureUserDataStorage r3 = com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel.access$getSecureUserDataStorage$p(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = r3.getSecretPassword()     // Catch: java.lang.Throwable -> L5a
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L36
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L34
            goto L36
        L34:
            r4 = 0
            goto L37
        L36:
            r4 = r2
        L37:
            if (r4 != 0) goto L52
            com.softlabs.secure.domain.usecase.AuthBySignUseCase r6 = com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel.access$getAuthBySignUseCase$p(r6)     // Catch: java.lang.Throwable -> L5a
            com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData r4 = new com.softlabs.secure.domain.usecase.AuthBySignUseCase$AuthBySignData     // Catch: java.lang.Throwable -> L5a
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L5a
            r5.label = r2     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r6 = r6.execute2(r4, r5)     // Catch: java.lang.Throwable -> L5a
            if (r6 != r0) goto L4b
            return r0
        L4b:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)     // Catch: java.lang.Throwable -> L5a
            goto L65
        L52:
            java.lang.Exception r6 = new java.lang.Exception     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = "Secret password is empty"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L5a
            throw r6     // Catch: java.lang.Throwable -> L5a
        L5a:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)
        L65:
            com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel r0 = r5.this$0
            boolean r1 = kotlin.Result.m7710isSuccessimpl(r6)
            if (r1 == 0) goto L73
            r1 = r6
            com.softlabs.network.retrofit.ApiResult r1 = (com.softlabs.network.retrofit.ApiResult) r1
            com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel.access$handleResponse(r0, r1)
        L73:
            com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel r0 = r5.this$0
            java.lang.Throwable r6 = kotlin.Result.m7706exceptionOrNullimpl(r6)
            if (r6 == 0) goto L90
            timber.log.Timber$Forest r1 = timber.log.Timber.Forest
            r1.e(r6)
            kotlinx.coroutines.flow.MutableSharedFlow r6 = r0.getErrorMessageFlow()
            com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message r1 = new com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType$Message
            java.lang.String r0 = r0.getConnectionError()
            r1.<init>(r0)
            r6.tryEmit(r1)
        L90:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.verification.presentation.VerificationViewModel$authBySign$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
