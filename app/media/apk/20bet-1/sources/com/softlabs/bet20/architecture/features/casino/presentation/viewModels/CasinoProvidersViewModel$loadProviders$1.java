package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
/* compiled from: CasinoProvidersViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoProvidersViewModel$loadProviders$1", f = "CasinoProvidersViewModel.kt", i = {0, 0}, l = {36}, m = "invokeSuspend", n = {"innerSlotsProviders", "innerLiveProviders"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
final class CasinoProvidersViewModel$loadProviders$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $providedType;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CasinoProvidersViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoProvidersViewModel$loadProviders$1(CasinoProvidersViewModel casinoProvidersViewModel, String str, Continuation<? super CasinoProvidersViewModel$loadProviders$1> continuation) {
        super(2, continuation);
        this.this$0 = casinoProvidersViewModel;
        this.$providedType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CasinoProvidersViewModel$loadProviders$1 casinoProvidersViewModel$loadProviders$1 = new CasinoProvidersViewModel$loadProviders$1(this.this$0, this.$providedType, continuation);
        casinoProvidersViewModel$loadProviders$1.L$0 = obj;
        return casinoProvidersViewModel$loadProviders$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CasinoProvidersViewModel$loadProviders$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, T] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, T] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Deferred async$default;
        Deferred async$default2;
        Ref.ObjectRef objectRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            objectRef = new Ref.ObjectRef();
            objectRef.element = CollectionsKt.emptyList();
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = CollectionsKt.emptyList();
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CasinoProvidersViewModel$loadProviders$1$providersJob$1(this.$providedType, objectRef, this.this$0, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CasinoProvidersViewModel$loadProviders$1$providersJob$2(this.$providedType, objectRef3, this.this$0, null), 3, null);
            Deferred[] deferredArr = {async$default, async$default2};
            this.L$0 = objectRef;
            this.L$1 = objectRef3;
            this.label = 1;
            if (AwaitKt.awaitAll(CollectionsKt.listOf((Object[]) deferredArr), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef3;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            objectRef2 = (Ref.ObjectRef) this.L$1;
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.getLiveProviders().postValue(objectRef2.element);
        this.this$0.getSlotsProviders().postValue(objectRef.element);
        return Unit.INSTANCE;
    }
}
