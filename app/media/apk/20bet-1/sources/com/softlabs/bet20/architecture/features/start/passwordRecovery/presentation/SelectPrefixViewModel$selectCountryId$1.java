package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.architecture.features.configuration.map.MapLoginConfigurationKt;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SelectPrefixViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.SelectPrefixViewModel$selectCountryId$1", f = "SelectPrefixViewModel.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SelectPrefixViewModel$selectCountryId$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $countryId;
    final /* synthetic */ LoginConfigurationModel $loginConfigurationModel;
    int label;
    final /* synthetic */ SelectPrefixViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPrefixViewModel$selectCountryId$1(SelectPrefixViewModel selectPrefixViewModel, LoginConfigurationModel loginConfigurationModel, int i, Continuation<? super SelectPrefixViewModel$selectCountryId$1> continuation) {
        super(2, continuation);
        this.this$0 = selectPrefixViewModel;
        this.$loginConfigurationModel = loginConfigurationModel;
        this.$countryId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectPrefixViewModel$selectCountryId$1(this.this$0, this.$loginConfigurationModel, this.$countryId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SelectPrefixViewModel$selectCountryId$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.loginConfigurationManager.transformLoginConfiguration(new OperationStatus.Success(MapLoginConfigurationKt.mapSelectedCountryConfiguration(this.$loginConfigurationModel, Boxing.boxInt(this.$countryId))), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
