package com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal;

import com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl;
import com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetRegistrationConfigurationUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.domain.domainLocal.GetRegistrationConfigurationUseCaseImpl", f = "GetRegistrationConfigurationUseCaseImpl.kt", i = {0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {27, 33, 32, 40, 39, 44}, m = "execute", n = {"this", "input", "provider", "this", "provider", "this", "provider", "this", "provider", "this", "provider"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class GetRegistrationConfigurationUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetRegistrationConfigurationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRegistrationConfigurationUseCaseImpl$execute$1(GetRegistrationConfigurationUseCaseImpl getRegistrationConfigurationUseCaseImpl, Continuation<? super GetRegistrationConfigurationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getRegistrationConfigurationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((GetRegistrationConfigurationUseCaseImpl.RegConfigParams) null, (Continuation<? super InternalRegistrationConfiguration>) this);
    }
}
