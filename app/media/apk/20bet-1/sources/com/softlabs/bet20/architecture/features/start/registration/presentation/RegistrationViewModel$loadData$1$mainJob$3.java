package com.softlabs.bet20.architecture.features.start.registration.presentation;

import com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.RegistrationUseCase;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* compiled from: RegistrationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel$loadData$1$mainJob$3", f = "RegistrationViewModel.kt", i = {}, l = {Opcodes.IINC}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class RegistrationViewModel$loadData$1$mainJob$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RegistrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationViewModel$loadData$1$mainJob$3(RegistrationViewModel registrationViewModel, Continuation<? super RegistrationViewModel$loadData$1$mainJob$3> continuation) {
        super(2, continuation);
        this.this$0 = registrationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationViewModel$loadData$1$mainJob$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RegistrationViewModel$loadData$1$mainJob$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RegistrationUseCase registrationUseCase;
        RegistrationViewModel registrationViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RegistrationViewModel registrationViewModel2 = this.this$0;
            registrationUseCase = registrationViewModel2.registrationUseCase;
            this.L$0 = registrationViewModel2;
            this.label = 1;
            Object provinces = registrationUseCase.getProvinces(this);
            if (provinces == coroutine_suspended) {
                return coroutine_suspended;
            }
            registrationViewModel = registrationViewModel2;
            obj = provinces;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            registrationViewModel = (RegistrationViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        registrationViewModel.setAllProvinces((List) obj);
        return Unit.INSTANCE;
    }
}
