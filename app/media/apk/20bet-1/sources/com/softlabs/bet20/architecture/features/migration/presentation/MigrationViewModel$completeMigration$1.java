package com.softlabs.bet20.architecture.features.migration.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.features.migration.domain.CompleteMigrationUseCase;
import com.softlabs.bet20.architecture.features.migration.domain.MigrationState;
import com.softlabs.network.model.request.migration.MigrationRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MigrationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.migration.presentation.MigrationViewModel$completeMigration$1", f = "MigrationViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MigrationViewModel$completeMigration$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MigrationRequest $migrationRequest;
    Object L$0;
    int label;
    final /* synthetic */ MigrationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MigrationViewModel$completeMigration$1(MigrationViewModel migrationViewModel, MigrationRequest migrationRequest, Continuation<? super MigrationViewModel$completeMigration$1> continuation) {
        super(2, continuation);
        this.this$0 = migrationViewModel;
        this.$migrationRequest = migrationRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MigrationViewModel$completeMigration$1(this.this$0, this.$migrationRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MigrationViewModel$completeMigration$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.MutableLiveData] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompleteMigrationUseCase completeMigrationUseCase;
        MutableLiveData<MigrationState> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<MigrationState> migrationState = this.this$0.getMigrationState();
            completeMigrationUseCase = this.this$0.completeMigrationUseCase;
            this.L$0 = migrationState;
            this.label = 1;
            Object execute = completeMigrationUseCase.execute(this.$migrationRequest, this);
            if (execute == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData = migrationState;
            obj = execute;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData.postValue(obj);
        return Unit.INSTANCE;
    }
}
