package com.softlabs.domain.registrationIpData;

import com.softlabs.database.entities.RegistrationIpData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SaveRegistrationIpDataUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.domain.registrationIpData.SaveRegistrationIpDataUseCaseImpl", f = "SaveRegistrationIpDataUseCase.kt", i = {}, l = {10}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SaveRegistrationIpDataUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveRegistrationIpDataUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveRegistrationIpDataUseCaseImpl$execute$1(SaveRegistrationIpDataUseCaseImpl saveRegistrationIpDataUseCaseImpl, Continuation<? super SaveRegistrationIpDataUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = saveRegistrationIpDataUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((RegistrationIpData) null, (Continuation<? super Unit>) this);
    }
}
