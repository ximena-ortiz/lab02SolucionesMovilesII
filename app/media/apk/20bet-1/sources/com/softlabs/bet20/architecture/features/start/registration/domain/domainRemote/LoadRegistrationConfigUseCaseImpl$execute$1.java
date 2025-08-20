package com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote;

import com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl;
import com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadRegistrationConfigUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.registration.domain.domainRemote.LoadRegistrationConfigUseCaseImpl", f = "LoadRegistrationConfigUseCaseImpl.kt", i = {0}, l = {24}, m = "execute", n = {"input"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class LoadRegistrationConfigUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadRegistrationConfigUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadRegistrationConfigUseCaseImpl$execute$1(LoadRegistrationConfigUseCaseImpl loadRegistrationConfigUseCaseImpl, Continuation<? super LoadRegistrationConfigUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadRegistrationConfigUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((LoadRegistrationConfigUseCaseImpl.ConfigParams) null, (Continuation<? super InternalRegistrationConfiguration>) this);
    }
}
