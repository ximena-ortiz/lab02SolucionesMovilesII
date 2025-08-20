package com.softlabs.bet20.architecture.features.forecast.presentation.fragments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
/* compiled from: ForecastFragment.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
/* synthetic */ class ForecastFragment$initializeActionBar$2 extends AdaptedFunctionReference implements Function0<Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ForecastFragment$initializeActionBar$2(Object obj) {
        super(0, obj, ForecastFragment.class, "openCashOut", "openCashOut()Lkotlin/Unit;", 8);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((ForecastFragment) this.receiver).openCashOut();
    }
}
