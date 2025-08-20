package com.softlabs.bet20.architecture.core.network;

import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NetworkUtils.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = Opcodes.ARETURN)
@DebugMetadata(c = "com.softlabs.bet20.architecture.core.network.NetworkUtilsKt", f = "NetworkUtils.kt", i = {0, 0}, l = {36}, m = SentryBaseEvent.JsonKeys.REQUEST, n = {"expectedErrorClass", "emptyListIsNotError"}, s = {"L$0", "Z$0"})
/* loaded from: classes5.dex */
public final class NetworkUtilsKt$request$1<T> extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkUtilsKt$request$1(Continuation<? super NetworkUtilsKt$request$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NetworkUtilsKt.request(false, null, null, this);
    }
}
