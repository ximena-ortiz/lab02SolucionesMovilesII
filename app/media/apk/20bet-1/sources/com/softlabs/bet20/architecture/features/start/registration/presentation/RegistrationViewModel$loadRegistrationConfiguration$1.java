package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCase;
import com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl;
import com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.objectweb.asm.Opcodes;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$loadRegistrationConfiguration$1", f = "RegistrationViewModel.kt", i = {}, l = {Opcodes.LRETURN}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RegistrationViewModel$loadRegistrationConfiguration$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $fromGooglePlay;
    int label;
    final /* synthetic */ RegistrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationViewModel$loadRegistrationConfiguration$1(RegistrationViewModel registrationViewModel, boolean z, Continuation<? super RegistrationViewModel$loadRegistrationConfiguration$1> continuation) {
        super(1, continuation);
        this.this$0 = registrationViewModel;
        this.$fromGooglePlay = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RegistrationViewModel$loadRegistrationConfiguration$1(this.this$0, this.$fromGooglePlay, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((RegistrationViewModel$loadRegistrationConfiguration$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        GetRegistrationConfigurationUseCase getRegistrationConfigurationUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RegistrationViewModel registrationViewModel = this.this$0;
                boolean z = this.$fromGooglePlay;
                Result.Companion companion = Result.Companion;
                getRegistrationConfigurationUseCase = registrationViewModel.getRegistrationConfigurationUseCase;
                GetRegistrationConfigurationUseCaseImpl.RegConfigParams regConfigParams = new GetRegistrationConfigurationUseCaseImpl.RegConfigParams(registrationViewModel.getAuthRegistrationTypeId(), z);
                this.label = 1;
                obj = getRegistrationConfigurationUseCase.execute(regConfigParams, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            m7703constructorimpl = Result.m7703constructorimpl((InternalRegistrationConfiguration) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            Timber.Forest.e(m7706exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}
