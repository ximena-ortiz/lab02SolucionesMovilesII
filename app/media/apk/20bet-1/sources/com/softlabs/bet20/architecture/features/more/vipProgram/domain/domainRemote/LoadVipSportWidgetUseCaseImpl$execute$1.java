package com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadVipSportWidgetUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainRemote.LoadVipSportWidgetUseCaseImpl", f = "LoadVipSportWidgetUseCaseImpl.kt", i = {0}, l = {19, 21}, m = "execute", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class LoadVipSportWidgetUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadVipSportWidgetUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadVipSportWidgetUseCaseImpl$execute$1(LoadVipSportWidgetUseCaseImpl loadVipSportWidgetUseCaseImpl, Continuation<? super LoadVipSportWidgetUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadVipSportWidgetUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
