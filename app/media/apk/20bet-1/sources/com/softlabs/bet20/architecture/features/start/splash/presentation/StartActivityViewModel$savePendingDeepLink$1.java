package com.softlabs.bet20.architecture.features.start.splash.presentation;

import android.net.Uri;
import com.softlabs.bet20.architecture.features.deep_links.SavePendingDeepLinkUseCase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StartActivityViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivityViewModel$savePendingDeepLink$1", f = "StartActivityViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class StartActivityViewModel$savePendingDeepLink$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $deepLink;
    int label;
    final /* synthetic */ StartActivityViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartActivityViewModel$savePendingDeepLink$1(StartActivityViewModel startActivityViewModel, Uri uri, Continuation<? super StartActivityViewModel$savePendingDeepLink$1> continuation) {
        super(1, continuation);
        this.this$0 = startActivityViewModel;
        this.$deepLink = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new StartActivityViewModel$savePendingDeepLink$1(this.this$0, this.$deepLink, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((StartActivityViewModel$savePendingDeepLink$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SavePendingDeepLinkUseCase savePendingDeepLinkUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StartActivityViewModel startActivityViewModel = this.this$0;
                Uri uri = this.$deepLink;
                Result.Companion companion = Result.Companion;
                savePendingDeepLinkUseCase = startActivityViewModel.savePendingDeepLinkUseCase;
                this.label = 1;
                if (savePendingDeepLinkUseCase.execute(uri, (Continuation<? super Unit>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            Result.m7703constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
