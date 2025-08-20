package com.softlabs.bet20.architecture.features.personalDetails;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.userinfo.domain.user.domain.UserContactData;
import com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager;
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
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: PersonalDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/personalDetails/PersonalDetailsViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "userContactDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;", "(Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;)V", "userContactDataLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "getUserContactDataLiveData", "()Landroidx/lifecycle/MutableLiveData;", "userContactDataLiveData$delegate", "Lkotlin/Lazy;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PersonalDetailsViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy userContactDataLiveData$delegate;
    private final UserContactDataManager userContactDataManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalDetailsViewModel(UserContactDataManager userContactDataManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(userContactDataManager, "userContactDataManager");
        this.userContactDataManager = userContactDataManager;
        this.userContactDataLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<UserContactData>>() { // from class: com.softlabs.bet20.architecture.features.personalDetails.PersonalDetailsViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<UserContactData> invoke() {
                return new MutableLiveData<>();
            }
        });
        FlowKt.launchIn(FlowKt.onEach(userContactDataManager.getUserContactDataFlow(), new AnonymousClass1(null)), getCoroutineScope());
    }

    public final MutableLiveData<UserContactData> getUserContactDataLiveData() {
        return (MutableLiveData) this.userContactDataLiveData$delegate.getValue();
    }

    /* compiled from: PersonalDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/UserContactData;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.personalDetails.PersonalDetailsViewModel$1", f = "PersonalDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.personalDetails.PersonalDetailsViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<UserContactData, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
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
        public final Object invoke(UserContactData userContactData, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(userContactData, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PersonalDetailsViewModel.this.getUserContactDataLiveData().postValue((UserContactData) this.L$0);
            return Unit.INSTANCE;
        }
    }
}
