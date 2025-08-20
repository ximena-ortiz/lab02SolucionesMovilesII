package com.softlabs.core_ui.presentation.components.text;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FlyingText.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.core_ui.presentation.components.text.FlyingTextKt", f = "FlyingText.kt", i = {0, 0, 1, 1, 2, 2, 3}, l = {73, 75, 77, 79}, m = "FlyingText_6a0pyJM$scaleStates", n = {"stateScale", "scaleTime", "stateScale", "scaleTime", "stateScale", "scaleTime", "stateScale"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0"})
/* loaded from: classes6.dex */
public final class FlyingTextKt$FlyingText$scaleStates$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FlyingTextKt$FlyingText$scaleStates$1(Continuation<? super FlyingTextKt$FlyingText$scaleStates$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object FlyingText_6a0pyJM$scaleStates;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        FlyingText_6a0pyJM$scaleStates = FlyingTextKt.FlyingText_6a0pyJM$scaleStates(null, 0, this);
        return FlyingText_6a0pyJM$scaleStates;
    }
}
