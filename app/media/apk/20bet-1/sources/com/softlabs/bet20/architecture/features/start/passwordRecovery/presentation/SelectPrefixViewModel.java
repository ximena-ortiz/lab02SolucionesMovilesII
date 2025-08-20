package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.core.domain.OperationStatus;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
/* compiled from: SelectPrefixViewModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010R#\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/SelectPrefixViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "loginConfigurationManager", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;", "(Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;)V", "loginConfigLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "getLoginConfigLiveData", "()Landroidx/lifecycle/MutableLiveData;", "loginConfigLiveData$delegate", "Lkotlin/Lazy;", "selectCountryId", "", "loginConfigurationModel", "countryId", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SelectPrefixViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy loginConfigLiveData$delegate;
    private final LoginConfigurationManager loginConfigurationManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPrefixViewModel(LoginConfigurationManager loginConfigurationManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(loginConfigurationManager, "loginConfigurationManager");
        this.loginConfigurationManager = loginConfigurationManager;
        this.loginConfigLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<LoginConfigurationModel>>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.SelectPrefixViewModel$loginConfigLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<LoginConfigurationModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    public final MutableLiveData<LoginConfigurationModel> getLoginConfigLiveData() {
        return (MutableLiveData) this.loginConfigLiveData$delegate.getValue();
    }

    /* compiled from: SelectPrefixViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.SelectPrefixViewModel$1", f = "SelectPrefixViewModel.kt", i = {}, l = {19, 21}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.SelectPrefixViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<OperationStatus<LoginConfigurationModel>> loginConfigurationFlow = SelectPrefixViewModel.this.loginConfigurationManager.getLoginConfigurationFlow();
                this.label = 1;
                obj = FlowKt.stateIn(loginConfigurationFlow, (CoroutineScope) this.L$0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            } else {
                ResultKt.throwOnFailure(obj);
            }
            final SelectPrefixViewModel selectPrefixViewModel = SelectPrefixViewModel.this;
            this.label = 2;
            if (((StateFlow) obj).collect(new FlowCollector<OperationStatus<? extends LoginConfigurationModel>>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.SelectPrefixViewModel.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(OperationStatus<? extends LoginConfigurationModel> operationStatus, Continuation continuation) {
                    return emit2((OperationStatus<LoginConfigurationModel>) operationStatus, (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(OperationStatus<LoginConfigurationModel> operationStatus, Continuation<? super Unit> continuation) {
                    if (operationStatus instanceof OperationStatus.Success) {
                        OperationStatus.Success success = (OperationStatus.Success) operationStatus;
                        if (((LoginConfigurationModel) success.getData()).getPhoneData() != null && (!((LoginConfigurationModel) success.getData()).getCountries().isEmpty())) {
                            SelectPrefixViewModel.this.getLoginConfigLiveData().postValue(success.getData());
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void selectCountryId(LoginConfigurationModel loginConfigurationModel, int i) {
        Intrinsics.checkNotNullParameter(loginConfigurationModel, "loginConfigurationModel");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SelectPrefixViewModel$selectCountryId$1(this, loginConfigurationModel, i, null), 3, null);
    }
}
