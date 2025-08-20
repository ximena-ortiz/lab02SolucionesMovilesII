package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
/* compiled from: TransactionHistoryFragment.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class TransactionHistoryFragment$initializeActionBar$1 extends AdaptedFunctionReference implements Function0<Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public TransactionHistoryFragment$initializeActionBar$1(Object obj) {
        super(0, obj, TransactionHistoryFragment.class, "openCashOut", "openCashOut()Lkotlin/Unit;", 8);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((TransactionHistoryFragment) this.receiver).openCashOut();
    }
}
