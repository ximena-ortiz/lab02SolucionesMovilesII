package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.domain.GetCasinoProducersUseCase;
import com.softlabs.network.model.response.casino.CasinoProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CasinoProvidersViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoProvidersViewModel$loadProviders$1$providersJob$1", f = "CasinoProvidersViewModel.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CasinoProvidersViewModel$loadProviders$1$providersJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<CasinoProvider>> $innerSlotsProviders;
    final /* synthetic */ String $providedType;
    Object L$0;
    int label;
    final /* synthetic */ CasinoProvidersViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoProvidersViewModel$loadProviders$1$providersJob$1(String str, Ref.ObjectRef<List<CasinoProvider>> objectRef, CasinoProvidersViewModel casinoProvidersViewModel, Continuation<? super CasinoProvidersViewModel$loadProviders$1$providersJob$1> continuation) {
        super(2, continuation);
        this.$providedType = str;
        this.$innerSlotsProviders = objectRef;
        this.this$0 = casinoProvidersViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CasinoProvidersViewModel$loadProviders$1$providersJob$1(this.$providedType, this.$innerSlotsProviders, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CasinoProvidersViewModel$loadProviders$1$providersJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GetCasinoProducersUseCase getCasinoProducersUseCase;
        Ref.ObjectRef<List<CasinoProvider>> objectRef;
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(this.$providedType, CasinoConstantsKt.TYPE_LIVE_CASINO)) {
                Ref.ObjectRef<List<CasinoProvider>> objectRef2 = this.$innerSlotsProviders;
                getCasinoProducersUseCase = this.this$0.getProducersUseCase;
                this.L$0 = objectRef2;
                this.label = 1;
                Object execute = getCasinoProducersUseCase.execute(Boxing.boxInt(0), this);
                if (execute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
                t = execute;
            }
            return Unit.INSTANCE;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            objectRef = (Ref.ObjectRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            t = obj;
        }
        objectRef.element = t;
        return Unit.INSTANCE;
    }
}
