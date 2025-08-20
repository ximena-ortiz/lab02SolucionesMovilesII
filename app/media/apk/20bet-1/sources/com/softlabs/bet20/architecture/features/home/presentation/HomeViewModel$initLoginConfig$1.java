package com.softlabs.bet20.architecture.features.home.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.view.utils.CollectionUtilsKt;
import com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.preferences.data.LoginType;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$initLoginConfig$1", f = "HomeViewModel.kt", i = {}, l = {281, 283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HomeViewModel$initLoginConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$initLoginConfig$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$initLoginConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$initLoginConfig$1 homeViewModel$initLoginConfig$1 = new HomeViewModel$initLoginConfig$1(this.this$0, continuation);
        homeViewModel$initLoginConfig$1.L$0 = obj;
        return homeViewModel$initLoginConfig$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$initLoginConfig$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoginConfigurationManager loginConfigurationManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            loginConfigurationManager = this.this$0.loginConfigurationManager;
            Flow<OperationStatus<LoginConfigurationModel>> loginConfigurationFlow = loginConfigurationManager.getLoginConfigurationFlow();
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
        final HomeViewModel homeViewModel = this.this$0;
        this.label = 2;
        if (((StateFlow) obj).collect(new FlowCollector<OperationStatus<? extends LoginConfigurationModel>>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$initLoginConfig$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(OperationStatus<? extends LoginConfigurationModel> operationStatus, Continuation continuation) {
                return emit2((OperationStatus<LoginConfigurationModel>) operationStatus, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: emit  reason: avoid collision after fix types in other method */
            public final Object emit2(OperationStatus<LoginConfigurationModel> operationStatus, Continuation<? super Unit> continuation) {
                boolean z;
                if (operationStatus instanceof OperationStatus.Success) {
                    MutableLiveData<Boolean> isLoginType = HomeViewModel.this.isLoginType();
                    OperationStatus.Success success = (OperationStatus.Success) operationStatus;
                    List<Integer> loginTypes = ((LoginConfigurationModel) success.getData()).getLoginTypes();
                    Integer num = null;
                    isLoginType.postValue(loginTypes != null ? Boxing.boxBoolean(CollectionUtilsKt.isNotSingle(loginTypes)) : null);
                    MutableLiveData<Integer> authType = HomeViewModel.this.getAuthType();
                    List<Integer> loginTypes2 = ((LoginConfigurationModel) success.getData()).getLoginTypes();
                    if (loginTypes2 != null) {
                        Iterator<T> it = loginTypes2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((Number) next).intValue() == LoginType.TYPE_EMAIL.getLoginTypeId()) {
                                z = true;
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                            if (z) {
                                num = next;
                                break;
                            }
                        }
                        num = num;
                    }
                    authType.postValue(num);
                }
                return Unit.INSTANCE;
            }
        }, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }
}
