package com.softlabs.bet20.architecture.features.migration.domain;

import com.softlabs.network.model.request.migration.MigrationRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CompleteMigrationUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.migration.domain.CompleteMigrationUseCaseImpl", f = "CompleteMigrationUseCase.kt", i = {0}, l = {22}, m = "execute", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CompleteMigrationUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CompleteMigrationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompleteMigrationUseCaseImpl$execute$1(CompleteMigrationUseCaseImpl completeMigrationUseCaseImpl, Continuation<? super CompleteMigrationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = completeMigrationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((MigrationRequest) null, (Continuation<? super MigrationState>) this);
    }
}
