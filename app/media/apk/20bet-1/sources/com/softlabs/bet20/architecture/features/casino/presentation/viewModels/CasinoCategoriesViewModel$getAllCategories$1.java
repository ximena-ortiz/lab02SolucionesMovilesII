package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CasinoCategoriesViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoriesViewModel", f = "CasinoCategoriesViewModel.kt", i = {0}, l = {63}, m = "getAllCategories", n = {"$this$getAllCategories_u24lambda_u242"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class CasinoCategoriesViewModel$getAllCategories$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CasinoCategoriesViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoCategoriesViewModel$getAllCategories$1(CasinoCategoriesViewModel casinoCategoriesViewModel, Continuation<? super CasinoCategoriesViewModel$getAllCategories$1> continuation) {
        super(continuation);
        this.this$0 = casinoCategoriesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object allCategories;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        allCategories = this.this$0.getAllCategories(this);
        return allCategories;
    }
}
