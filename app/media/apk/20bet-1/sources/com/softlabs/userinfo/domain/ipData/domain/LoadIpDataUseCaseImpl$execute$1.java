package com.softlabs.userinfo.domain.ipData.domain;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadIpDataUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCaseImpl", f = "LoadIpDataUseCase.kt", i = {0, 1, 1}, l = {19, 27, 28}, m = "execute", n = {"this", "this", "result"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class LoadIpDataUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadIpDataUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadIpDataUseCaseImpl$execute$1(LoadIpDataUseCaseImpl loadIpDataUseCaseImpl, Continuation<? super LoadIpDataUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadIpDataUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((Unit) null, (Continuation<? super Unit>) this);
    }
}
