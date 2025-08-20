package com.softlabs.bet20.architecture.features.settings.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel$toggleFastBetEnabled$1", f = "SettingsViewModel.kt", i = {0, 1}, l = {45, 47, 49}, m = "invokeSuspend", n = {"enabledFastBet", "enabledFastBet"}, s = {"I$0", "I$0"})
/* loaded from: classes6.dex */
public final class SettingsViewModel$toggleFastBetEnabled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$toggleFastBetEnabled$1(SettingsViewModel settingsViewModel, Continuation<? super SettingsViewModel$toggleFastBetEnabled$1> continuation) {
        super(2, continuation);
        this.this$0 = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SettingsViewModel$toggleFastBetEnabled$1 settingsViewModel$toggleFastBetEnabled$1 = new SettingsViewModel$toggleFastBetEnabled$1(this.this$0, continuation);
        settingsViewModel$toggleFastBetEnabled$1.L$0 = obj;
        return settingsViewModel$toggleFastBetEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$toggleFastBetEnabled$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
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
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L30
            if (r1 == r5) goto L28
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lb2
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            int r1 = r8.I$0
            java.lang.Object r3 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9b
        L28:
            int r1 = r8.I$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2e
            goto L61
        L2e:
            r9 = move-exception
            goto L70
        L30:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel r9 = r8.this$0
            androidx.lifecycle.MutableLiveData r9 = r9.isFastBetEnabled()
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = com.softlabs.core.extensions.CommonKt.orFalse(r9)
            r1 = r9 ^ 1
            com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel r9 = r8.this$0
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L2e
            com.softlabs.bet20.architecture.features.settings.presentation.SetFastBetEnabledUseCase r9 = com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel.access$getSetFastBetEnabledUseCase$p(r9)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L55
            r6 = r5
            goto L56
        L55:
            r6 = r4
        L56:
            r8.I$0 = r1     // Catch: java.lang.Throwable -> L2e
            r8.label = r5     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r9.execute(r6, r8)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r0) goto L61
            return r0
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)     // Catch: java.lang.Throwable -> L2e
            goto L7a
        L70:
            kotlin.Result$Companion r6 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m7703constructorimpl(r9)
        L7a:
            com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel r6 = r8.this$0
            boolean r7 = kotlin.Result.m7710isSuccessimpl(r9)
            if (r7 == 0) goto L9c
            r7 = r9
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            if (r1 == 0) goto L8c
            r7 = r5
            goto L8d
        L8c:
            r7 = r4
        L8d:
            r8.L$0 = r9
            r8.I$0 = r1
            r8.label = r3
            java.lang.Object r3 = com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel.access$updateIsFastBetEnabled(r6, r7, r8)
            if (r3 != r0) goto L9a
            return r0
        L9a:
            r3 = r9
        L9b:
            r9 = r3
        L9c:
            com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel r3 = r8.this$0
            java.lang.Throwable r6 = kotlin.Result.m7706exceptionOrNullimpl(r9)
            if (r6 == 0) goto Lb2
            if (r1 != 0) goto La7
            r4 = r5
        La7:
            r8.L$0 = r9
            r8.label = r2
            java.lang.Object r9 = com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel.access$updateIsFastBetEnabled(r3, r4, r8)
            if (r9 != r0) goto Lb2
            return r0
        Lb2:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel$toggleFastBetEnabled$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
