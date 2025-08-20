package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.core.domain.enums.OddsFormatType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$saveUserOddFormat$3", f = "HomeViewModel.kt", i = {}, l = {349, 351}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$saveUserOddFormat$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OddsFormatType $oddsFormatType;
    final /* synthetic */ Function1<Throwable, Unit> $onError;
    final /* synthetic */ Function0<Unit> $onSuccess;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HomeViewModel$saveUserOddFormat$3(HomeViewModel homeViewModel, OddsFormatType oddsFormatType, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super HomeViewModel$saveUserOddFormat$3> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
        this.$oddsFormatType = oddsFormatType;
        this.$onSuccess = function0;
        this.$onError = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$saveUserOddFormat$3 homeViewModel$saveUserOddFormat$3 = new HomeViewModel$saveUserOddFormat$3(this.this$0, this.$oddsFormatType, this.$onSuccess, this.$onError, continuation);
        homeViewModel$saveUserOddFormat$3.L$0 = obj;
        return homeViewModel$saveUserOddFormat$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$saveUserOddFormat$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r8.L$1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r1 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L45
            goto L3e
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel r9 = r8.this$0
            com.softlabs.core.domain.enums.OddsFormatType r1 = r8.$oddsFormatType
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L45
            com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCase r9 = com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel.access$getSaveUserOddFormatUseCase$p(r9)     // Catch: java.lang.Throwable -> L45
            r8.label = r3     // Catch: java.lang.Throwable -> L45
            java.lang.Object r9 = r9.execute(r1, r8)     // Catch: java.lang.Throwable -> L45
            if (r9 != r0) goto L3e
            return r0
        L3e:
            com.softlabs.core.domain.enums.OddsFormatType r9 = (com.softlabs.core.domain.enums.OddsFormatType) r9     // Catch: java.lang.Throwable -> L45
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)     // Catch: java.lang.Throwable -> L45
            goto L50
        L45:
            r9 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)
        L50:
            r1 = r9
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r8.$onSuccess
            com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel r3 = r8.this$0
            boolean r4 = kotlin.Result.m7710isSuccessimpl(r1)
            if (r4 == 0) goto L7d
            r4 = r1
            com.softlabs.core.domain.enums.OddsFormatType r4 = (com.softlabs.core.domain.enums.OddsFormatType) r4
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$saveUserOddFormat$3$2$1 r6 = new com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$saveUserOddFormat$3$2$1
            r7 = 0
            r6.<init>(r3, r4, r7)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8.L$0 = r1
            r8.L$1 = r9
            r8.label = r2
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r8)
            if (r2 != r0) goto L79
            return r0
        L79:
            r0 = r9
        L7a:
            r0.invoke()
        L7d:
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r9 = r8.$onError
            java.lang.Throwable r0 = kotlin.Result.m7706exceptionOrNullimpl(r1)
            if (r0 == 0) goto L8d
            timber.log.Timber$Forest r1 = timber.log.Timber.Forest
            r1.d(r0)
            r9.invoke(r0)
        L8d:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$saveUserOddFormat$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
