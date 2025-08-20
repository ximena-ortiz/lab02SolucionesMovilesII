package com.softlabs.bet20.architecture.features.keyboardType.presentation;

import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
/* compiled from: KeyboardTypeFragment.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
/* synthetic */ class KeyboardTypeFragment$initActionBar$1 extends AdaptedFunctionReference implements Function0<Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyboardTypeFragment$initActionBar$1(Object obj) {
        super(0, obj, NavigationUtil.class, "popBackStack", "popBackStack()Z", 8);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((NavigationUtil) this.receiver).popBackStack();
    }
}
