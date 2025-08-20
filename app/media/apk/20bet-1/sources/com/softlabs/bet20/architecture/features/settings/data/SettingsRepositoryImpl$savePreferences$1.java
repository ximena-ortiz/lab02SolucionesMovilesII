package com.softlabs.bet20.architecture.features.settings.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsRepositoryImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl", f = "SettingsRepositoryImpl.kt", i = {}, l = {30}, m = "savePreferences", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SettingsRepositoryImpl$savePreferences$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SettingsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsRepositoryImpl$savePreferences$1(SettingsRepositoryImpl settingsRepositoryImpl, Continuation<? super SettingsRepositoryImpl$savePreferences$1> continuation) {
        super(continuation);
        this.this$0 = settingsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.savePreferences(null, this);
    }
}
