package com.softlabs.domain.userConfiguration;

import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetUserConfigurationUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.domain.userConfiguration.GetUserConfigurationUseCaseImpl", f = "GetUserConfigurationUseCase.kt", i = {}, l = {13}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GetUserConfigurationUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetUserConfigurationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserConfigurationUseCaseImpl$execute$1(GetUserConfigurationUseCaseImpl getUserConfigurationUseCaseImpl, Continuation<? super GetUserConfigurationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getUserConfigurationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super UserConfigurationEntity>) this);
    }
}
