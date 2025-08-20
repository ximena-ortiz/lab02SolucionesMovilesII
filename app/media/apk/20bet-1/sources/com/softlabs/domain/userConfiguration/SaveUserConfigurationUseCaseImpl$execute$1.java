package com.softlabs.domain.userConfiguration;

import com.softlabs.database.entities.userConfiguration.UserConfigurationEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SaveUserConfigurationUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.domain.userConfiguration.SaveUserConfigurationUseCaseImpl", f = "SaveUserConfigurationUseCase.kt", i = {}, l = {13}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SaveUserConfigurationUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveUserConfigurationUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveUserConfigurationUseCaseImpl$execute$1(SaveUserConfigurationUseCaseImpl saveUserConfigurationUseCaseImpl, Continuation<? super SaveUserConfigurationUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = saveUserConfigurationUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((UserConfigurationEntity) null, (Continuation<? super Unit>) this);
    }
}
