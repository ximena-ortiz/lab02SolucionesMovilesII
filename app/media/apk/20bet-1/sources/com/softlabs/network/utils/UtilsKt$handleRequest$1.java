package com.softlabs.network.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.network.utils.UtilsKt", f = "Utils.kt", i = {0, 0}, l = {26}, m = "handleRequest", n = {"expectedErrorClass", "emptyListIsNotError"}, s = {"L$0", "Z$0"})
/* loaded from: classes6.dex */
public final class UtilsKt$handleRequest$1<T> extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public UtilsKt$handleRequest$1(Continuation<? super UtilsKt$handleRequest$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilsKt.handleRequest(false, null, null, this);
    }
}
