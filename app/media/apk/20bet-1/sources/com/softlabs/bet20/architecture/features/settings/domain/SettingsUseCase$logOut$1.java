package com.softlabs.bet20.architecture.features.settings.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase", f = "SettingsUseCase.kt", i = {0, 0, 1, 1}, l = {104, 107}, m = "logOut", n = {"this", "clearCredentials", "this", "clearCredentials"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: classes6.dex */
public final class SettingsUseCase$logOut$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SettingsUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsUseCase$logOut$1(SettingsUseCase settingsUseCase, Continuation<? super SettingsUseCase$logOut$1> continuation) {
        super(continuation);
        this.this$0 = settingsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.logOut(false, this);
    }
}
