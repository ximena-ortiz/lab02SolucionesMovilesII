package com.softlabs.bet20.architecture.features.configuration.domain;

import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadLoginConfigurationUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.configuration.domain.LoadLoginConfigurationUseCaseImpl", f = "LoadLoginConfigurationUseCaseImpl.kt", i = {0, 1}, l = {22, 27}, m = "execute", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class LoadLoginConfigurationUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadLoginConfigurationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadLoginConfigurationUseCaseImpl$execute$1(LoadLoginConfigurationUseCaseImpl loadLoginConfigurationUseCaseImpl, Continuation<? super LoadLoginConfigurationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadLoginConfigurationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super OperationStatus<LoginConfigurationModel>>) this);
    }
}
