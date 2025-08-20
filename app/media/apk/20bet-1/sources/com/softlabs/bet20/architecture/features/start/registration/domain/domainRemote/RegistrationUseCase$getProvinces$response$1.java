package com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote;

import com.softlabs.bet20.architecture.features.start.registration.data.RegistrationRepository;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.registration.ProvinceResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/registration/ProvinceResponse;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.RegistrationUseCase$getProvinces$response$1", f = "RegistrationUseCase.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RegistrationUseCase$getProvinces$response$1 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<ProvinceResponse>>, Object> {
    int label;
    final /* synthetic */ RegistrationUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationUseCase$getProvinces$response$1(RegistrationUseCase registrationUseCase, Continuation<? super RegistrationUseCase$getProvinces$response$1> continuation) {
        super(1, continuation);
        this.this$0 = registrationUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RegistrationUseCase$getProvinces$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<ProvinceResponse>> continuation) {
        return ((RegistrationUseCase$getProvinces$response$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RegistrationRepository registrationRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            registrationRepository = this.this$0.repository;
            this.label = 1;
            obj = registrationRepository.getProvinces(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
