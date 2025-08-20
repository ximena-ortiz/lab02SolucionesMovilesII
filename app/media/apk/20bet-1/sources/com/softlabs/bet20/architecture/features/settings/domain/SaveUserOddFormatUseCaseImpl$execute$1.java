package com.softlabs.bet20.architecture.features.settings.domain;

import com.softlabs.core.domain.enums.OddsFormatType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SaveUserOddFormatUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl", f = "SaveUserOddFormatUseCase.kt", i = {0, 0}, l = {17}, m = "execute", n = {"this", "input"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class SaveUserOddFormatUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SaveUserOddFormatUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveUserOddFormatUseCaseImpl$execute$1(SaveUserOddFormatUseCaseImpl saveUserOddFormatUseCaseImpl, Continuation<? super SaveUserOddFormatUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = saveUserOddFormatUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((OddsFormatType) null, (Continuation<? super OddsFormatType>) this);
    }
}
