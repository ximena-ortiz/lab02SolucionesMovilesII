package com.airbnb.epoxy.paging3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PagedDataModelCache.kt */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.airbnb.epoxy.paging3.PagedDataModelCache", f = "PagedDataModelCache.kt", i = {0}, l = {130}, m = "submitData", n = {"this"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class PagedDataModelCache$submitData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PagedDataModelCache<T> this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagedDataModelCache$submitData$1(PagedDataModelCache<T> pagedDataModelCache, Continuation<? super PagedDataModelCache$submitData$1> continuation) {
        super(continuation);
        this.this$0 = pagedDataModelCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.submitData(null, this);
    }
}
