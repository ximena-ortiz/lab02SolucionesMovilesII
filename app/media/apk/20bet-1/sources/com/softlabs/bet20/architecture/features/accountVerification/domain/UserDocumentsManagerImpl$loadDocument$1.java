package com.softlabs.bet20.architecture.features.accountVerification.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDocumentsManager.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentsManagerImpl", f = "UserDocumentsManager.kt", i = {}, l = {Opcodes.MONITOREXIT, 39}, m = "loadDocument", n = {}, s = {})
/* loaded from: classes5.dex */
public final class UserDocumentsManagerImpl$loadDocument$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDocumentsManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDocumentsManagerImpl$loadDocument$1(UserDocumentsManagerImpl userDocumentsManagerImpl, Continuation<? super UserDocumentsManagerImpl$loadDocument$1> continuation) {
        super(continuation);
        this.this$0 = userDocumentsManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.loadDocument(this);
    }
}
