package com.softlabs.bet20.architecture.features.start.registration.data;

import com.softlabs.network.api.registration.RegistrationApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.configurations.ConfigRegistrationChild;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegistrationRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.data.RegistrationRepository$loadRegistrationConfigurations$2", f = "RegistrationRepository.kt", i = {}, l = {19}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RegistrationRepository$loadRegistrationConfigurations$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<ConfigRegistrationChild>>, Object> {
    final /* synthetic */ boolean $fromGooglePlay;
    final /* synthetic */ Integer $provider;
    int label;
    final /* synthetic */ RegistrationRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationRepository$loadRegistrationConfigurations$2(RegistrationRepository registrationRepository, Integer num, boolean z, Continuation<? super RegistrationRepository$loadRegistrationConfigurations$2> continuation) {
        super(1, continuation);
        this.this$0 = registrationRepository;
        this.$provider = num;
        this.$fromGooglePlay = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RegistrationRepository$loadRegistrationConfigurations$2(this.this$0, this.$provider, this.$fromGooglePlay, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<ConfigRegistrationChild>> continuation) {
        return ((RegistrationRepository$loadRegistrationConfigurations$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RegistrationApi service;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            service = this.this$0.getService();
            this.label = 1;
            obj = service.getConfigurations(this.$provider, this.$fromGooglePlay, this);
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
