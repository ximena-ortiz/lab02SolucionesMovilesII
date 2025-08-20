package com.softlabs.bet20.architecture.features.start.eparaksts.domain;

import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.response.eparaksts.EparakstsIdentityResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadEparakstsIdentityUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.eparaksts.domain.LoadEparakstsIdentityUseCaseImpl", f = "LoadEparakstsIdentityUseCaseImpl.kt", i = {}, l = {16}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LoadEparakstsIdentityUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadEparakstsIdentityUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadEparakstsIdentityUseCaseImpl$execute$1(LoadEparakstsIdentityUseCaseImpl loadEparakstsIdentityUseCaseImpl, Continuation<? super LoadEparakstsIdentityUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadEparakstsIdentityUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super OperationStatus<EparakstsIdentityResponse>>) this);
    }
}
