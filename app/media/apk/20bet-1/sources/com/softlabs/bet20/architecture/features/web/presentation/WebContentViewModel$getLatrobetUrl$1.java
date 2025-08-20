package com.softlabs.bet20.architecture.features.web.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebContentViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$getLatrobetUrl$1", f = "WebContentViewModel.kt", i = {}, l = {119, 121, 125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WebContentViewModel$getLatrobetUrl$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $latrobetUrlCallback;
    Object L$0;
    int label;
    final /* synthetic */ WebContentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebContentViewModel$getLatrobetUrl$1(WebContentViewModel webContentViewModel, Function1<? super String, Unit> function1, Continuation<? super WebContentViewModel$getLatrobetUrl$1> continuation) {
        super(1, continuation);
        this.this$0 = webContentViewModel;
        this.$latrobetUrlCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebContentViewModel$getLatrobetUrl$1(this.this$0, this.$latrobetUrlCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((WebContentViewModel$getLatrobetUrl$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9f
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r1 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L79
        L25:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L44
            goto L3d
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel r9 = r8.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L44
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManager r9 = com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel.access$getLatrobetManager$p(r9)     // Catch: java.lang.Throwable -> L44
            r8.label = r5     // Catch: java.lang.Throwable -> L44
            java.lang.Object r9 = r9.createLatrobetUrl(r8)     // Catch: java.lang.Throwable -> L44
            if (r9 != r0) goto L3d
            return r0
        L3d:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L44
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)     // Catch: java.lang.Throwable -> L44
            goto L4f
        L44:
            r9 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)
        L4f:
            r1 = r9
            com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel r9 = r8.this$0
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r8.$latrobetUrlCallback
            boolean r6 = kotlin.Result.m7710isSuccessimpl(r1)
            if (r6 == 0) goto L79
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            com.softlabs.core.dispatchers.AppDispatchers r9 = com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel.access$getDispatchers$p(r9)
            kotlinx.coroutines.CoroutineDispatcher r9 = r9.getMain()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$getLatrobetUrl$1$2$1 r7 = new com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$getLatrobetUrl$1$2$1
            r7.<init>(r5, r6, r2)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r7, r8)
            if (r9 != r0) goto L79
            return r0
        L79:
            com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel r9 = r8.this$0
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r4 = r8.$latrobetUrlCallback
            java.lang.Throwable r5 = kotlin.Result.m7706exceptionOrNullimpl(r1)
            if (r5 == 0) goto L9f
            com.softlabs.core.dispatchers.AppDispatchers r9 = com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel.access$getDispatchers$p(r9)
            kotlinx.coroutines.CoroutineDispatcher r9 = r9.getMain()
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
            com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$getLatrobetUrl$1$3$1 r5 = new com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$getLatrobetUrl$1$3$1
            r5.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r5, r8)
            if (r9 != r0) goto L9f
            return r0
        L9f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.web.presentation.WebContentViewModel$getLatrobetUrl$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
