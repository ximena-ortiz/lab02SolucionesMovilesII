package com.softlabs.bet20.architecture.features.settings.presentation;

import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.secure.domain.usecase.SaveSecretByBiometricUseCase;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel$saveSecretByBiometric$1", f = "SettingsViewModel.kt", i = {}, l = {58, 62}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SettingsViewModel$saveSecretByBiometric$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Cipher $cipher;
    final /* synthetic */ Function0<Unit> $onError;
    Object L$0;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$saveSecretByBiometric$1(SettingsViewModel settingsViewModel, Cipher cipher, Function0<Unit> function0, Continuation<? super SettingsViewModel$saveSecretByBiometric$1> continuation) {
        super(1, continuation);
        this.this$0 = settingsViewModel;
        this.$cipher = cipher;
        this.$onError = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SettingsViewModel$saveSecretByBiometric$1(this.this$0, this.$cipher, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$saveSecretByBiometric$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        AppDispatchers appDispatchers;
        SaveSecretByBiometricUseCase saveSecretByBiometricUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SettingsViewModel settingsViewModel = this.this$0;
            Cipher cipher = this.$cipher;
            Result.Companion companion2 = Result.Companion;
            saveSecretByBiometricUseCase = settingsViewModel.saveSecretByBiometricUseCase;
            this.label = 1;
            if (saveSecretByBiometricUseCase.execute(cipher, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        m7703constructorimpl = Result.m7703constructorimpl(Unit.INSTANCE);
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            Unit unit = (Unit) m7703constructorimpl;
        }
        SettingsViewModel settingsViewModel2 = this.this$0;
        Function0<Unit> function0 = this.$onError;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            Timber.Forest.e(m7706exceptionOrNullimpl);
            appDispatchers = settingsViewModel2.dispatchers;
            this.L$0 = m7703constructorimpl;
            this.label = 2;
            if (BuildersKt.withContext(appDispatchers.getMain(), new SettingsViewModel$saveSecretByBiometric$1$3$1(function0, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
