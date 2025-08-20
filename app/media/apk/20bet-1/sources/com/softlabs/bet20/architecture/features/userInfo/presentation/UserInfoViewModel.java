package com.softlabs.bet20.architecture.features.userInfo.presentation;

import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.view.utils.DateUtil;
import com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.architecture.features.currencies.domain.LoadCurrenciesUseCase;
import com.softlabs.bet20.architecture.features.userInfo.data.model.UserInfoFieldModel;
import com.softlabs.bet20.architecture.features.userInfo.domain.SaveUserInfoState;
import com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase;
import com.softlabs.bet20.architecture.features.userInfo.domain.WithdrawalFieldsState;
import com.softlabs.bet20.architecture.features.userInfo.utils.UserInfoPreferences;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.request.user.SaveRequestBody;
import com.softlabs.network.model.response.common.Currency;
import com.softlabs.network.model.response.userSettings.UserInfoModel;
import com.softlabs.preferences.data.DateData;
import com.softlabs.preferences.data.UserInfoConstantsKt;
import com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCase;
import com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager;
import com.softlabs.userinfo.domain.user.domain.userCountryData.UserCountryDataManager;
import com.softlabs.userinfo.domain.user.domain.userCurrencyCode.UserCurrencyCodeManager;
import com.softlabs.userinfo.domain.user.domain.userId.UserIdManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: UserInfoViewModel.kt */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020>J\u0006\u0010@\u001a\u00020>J\"\u0010A\u001a\u00020>2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020)J\u0006\u0010F\u001a\u00020>J\u0006\u0010G\u001a\u00020HJ\b\u0010I\u001a\u00020>H\u0002J\u001e\u0010J\u001a\u00020D2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020LJ\u0006\u0010O\u001a\u00020>J\u0006\u0010P\u001a\u00020>J\u001c\u0010Q\u001a\u00020>2\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020D\u0012\u0006\u0012\u0004\u0018\u00010S0CJ\u0010\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020VH\u0002J\u000e\u0010W\u001a\u00020>2\u0006\u0010R\u001a\u00020XJ\u001c\u0010Y\u001a\u00020>2\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020D\u0012\u0006\u0012\u0004\u0018\u00010S0CR!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR'\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b!\u0010\u001bR!\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b%\u0010\u001bR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b*\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b.\u0010\u001bR\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R)\u00108\u001a\u0010\u0012\f\u0012\n :*\u0004\u0018\u000109090\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u001d\u001a\u0004\b;\u0010\u001b¨\u0006Z"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/UserInfoViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "userInfoUseCase", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/UserInfoUseCase;", "loginConfigurationManager", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "userInfoPreferences", "Lcom/softlabs/bet20/architecture/features/userInfo/utils/UserInfoPreferences;", "loadUserInfoUseCase", "Lcom/softlabs/userinfo/domain/user/domain/getInfo/domain/LoadUserInfoUseCase;", "userCountryDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userCountryData/UserCountryDataManager;", "userContactDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;", "userCurrencyCodeManager", "Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;", "userIdManager", "Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;", "loadCurrenciesUseCase", "Lcom/softlabs/bet20/architecture/features/currencies/domain/LoadCurrenciesUseCase;", "(Lcom/softlabs/bet20/architecture/features/userInfo/domain/UserInfoUseCase;Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/bet20/architecture/features/userInfo/utils/UserInfoPreferences;Lcom/softlabs/userinfo/domain/user/domain/getInfo/domain/LoadUserInfoUseCase;Lcom/softlabs/userinfo/domain/user/domain/userCountryData/UserCountryDataManager;Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;Lcom/softlabs/userinfo/domain/user/domain/userCurrencyCode/UserCurrencyCodeManager;Lcom/softlabs/userinfo/domain/user/domain/userId/UserIdManager;Lcom/softlabs/bet20/architecture/features/currencies/domain/LoadCurrenciesUseCase;)V", "birthdayLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/model/UserInfoFieldModel$UsualField;", "getBirthdayLiveData", "()Landroidx/lifecycle/MutableLiveData;", "birthdayLiveData$delegate", "Lkotlin/Lazy;", "currenciesLiveData", "", "Lcom/softlabs/network/model/response/common/Currency;", "getCurrenciesLiveData", "currenciesLiveData$delegate", "fieldsLiveData", "Lcom/softlabs/bet20/architecture/features/userInfo/presentation/FieldsPresentationModel;", "getFieldsLiveData", "fieldsLiveData$delegate", "loginConfigurationLiveData", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "getLoginConfigurationLiveData", "loginConfigurationLiveData$delegate", "saveUserInfoStateLiveData", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "getSaveUserInfoStateLiveData", "saveUserInfoStateLiveData$delegate", "sendUserInfoExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "wasSuccessfulSend", "", "getWasSuccessfulSend", "()Z", "setWasSuccessfulSend", "(Z)V", "withdrawalFieldsLiveData", "Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "kotlin.jvm.PlatformType", "getWithdrawalFieldsLiveData", "withdrawalFieldsLiveData$delegate", "clearSavedData", "", "clearUserInfoFlow", "disableAllFields", "generateSaveRequestBody", "fieldsData", "", "", "loginConfigurationModel", "getCurrency", "getMaxDate", "", "getOrLoadLoginConfig", "getStringDateFromDataPicker", "year", "", "month", "day", "refreshUserFields", "restartLoading", "save", "data", "", "sendUserInfo", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/user/SaveRequestBody;", "updateDate", "Lcom/softlabs/preferences/data/DateData;", "updateFieldsLiveData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy birthdayLiveData$delegate;
    private final Lazy currenciesLiveData$delegate;
    private final Lazy fieldsLiveData$delegate;
    private final LoadCurrenciesUseCase loadCurrenciesUseCase;
    private final LoadUserInfoUseCase loadUserInfoUseCase;
    private final Lazy loginConfigurationLiveData$delegate;
    private final LoginConfigurationManager loginConfigurationManager;
    private final ResourceProvider resourceProvider;
    private final Lazy saveUserInfoStateLiveData$delegate;
    private final CoroutineExceptionHandler sendUserInfoExceptionHandler;
    private final UserContactDataManager userContactDataManager;
    private final UserCountryDataManager userCountryDataManager;
    private final UserCurrencyCodeManager userCurrencyCodeManager;
    private final UserIdManager userIdManager;
    private final UserInfoPreferences userInfoPreferences;
    private final UserInfoUseCase userInfoUseCase;
    private boolean wasSuccessfulSend;
    private final Lazy withdrawalFieldsLiveData$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoViewModel(UserInfoUseCase userInfoUseCase, LoginConfigurationManager loginConfigurationManager, ResourceProvider resourceProvider, UserInfoPreferences userInfoPreferences, LoadUserInfoUseCase loadUserInfoUseCase, UserCountryDataManager userCountryDataManager, UserContactDataManager userContactDataManager, UserCurrencyCodeManager userCurrencyCodeManager, UserIdManager userIdManager, LoadCurrenciesUseCase loadCurrenciesUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(userInfoUseCase, "userInfoUseCase");
        Intrinsics.checkNotNullParameter(loginConfigurationManager, "loginConfigurationManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(userInfoPreferences, "userInfoPreferences");
        Intrinsics.checkNotNullParameter(loadUserInfoUseCase, "loadUserInfoUseCase");
        Intrinsics.checkNotNullParameter(userCountryDataManager, "userCountryDataManager");
        Intrinsics.checkNotNullParameter(userContactDataManager, "userContactDataManager");
        Intrinsics.checkNotNullParameter(userCurrencyCodeManager, "userCurrencyCodeManager");
        Intrinsics.checkNotNullParameter(userIdManager, "userIdManager");
        Intrinsics.checkNotNullParameter(loadCurrenciesUseCase, "loadCurrenciesUseCase");
        this.userInfoUseCase = userInfoUseCase;
        this.loginConfigurationManager = loginConfigurationManager;
        this.resourceProvider = resourceProvider;
        this.userInfoPreferences = userInfoPreferences;
        this.loadUserInfoUseCase = loadUserInfoUseCase;
        this.userCountryDataManager = userCountryDataManager;
        this.userContactDataManager = userContactDataManager;
        this.userCurrencyCodeManager = userCurrencyCodeManager;
        this.userIdManager = userIdManager;
        this.loadCurrenciesUseCase = loadCurrenciesUseCase;
        final WithdrawalFieldsState.Loading loading = WithdrawalFieldsState.Loading.INSTANCE;
        this.withdrawalFieldsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<WithdrawalFieldsState>>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<WithdrawalFieldsState> invoke() {
                return new MutableLiveData<>(loading);
            }
        });
        this.birthdayLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<UserInfoFieldModel.UsualField>>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<UserInfoFieldModel.UsualField> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.currenciesLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<List<? extends Currency>>>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$special$$inlined$lazyLiveData$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends Currency>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.fieldsLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<FieldsPresentationModel>>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$special$$inlined$lazyLiveData$4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<FieldsPresentationModel> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.loginConfigurationLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<OperationStatus<? extends LoginConfigurationModel>>>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$special$$inlined$lazyLiveData$5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<OperationStatus<? extends LoginConfigurationModel>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.saveUserInfoStateLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<SaveUserInfoState>>() { // from class: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$special$$inlined$lazyLiveData$6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<SaveUserInfoState> invoke() {
                return new MutableLiveData<>();
            }
        });
        FlowKt.launchIn(FlowKt.onEach(userInfoUseCase.getWithdrawalFieldsFlow(), new AnonymousClass1(null)), getCoroutineScope());
        getOrLoadLoginConfig();
        FlowKt.launchIn(FlowKt.onEach(userInfoUseCase.getUserInfoFields(), new AnonymousClass2(null)), getCoroutineScope());
        FlowKt.launchIn(FlowKt.onEach(userInfoUseCase.getSaveUserInfoFlow(), new AnonymousClass3(null)), getCoroutineScope());
        this.sendUserInfoExceptionHandler = new UserInfoViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    public final MutableLiveData<WithdrawalFieldsState> getWithdrawalFieldsLiveData() {
        return (MutableLiveData) this.withdrawalFieldsLiveData$delegate.getValue();
    }

    public final MutableLiveData<UserInfoFieldModel.UsualField> getBirthdayLiveData() {
        return (MutableLiveData) this.birthdayLiveData$delegate.getValue();
    }

    public final MutableLiveData<List<Currency>> getCurrenciesLiveData() {
        return (MutableLiveData) this.currenciesLiveData$delegate.getValue();
    }

    public final MutableLiveData<FieldsPresentationModel> getFieldsLiveData() {
        return (MutableLiveData) this.fieldsLiveData$delegate.getValue();
    }

    public final MutableLiveData<OperationStatus<LoginConfigurationModel>> getLoginConfigurationLiveData() {
        return (MutableLiveData) this.loginConfigurationLiveData$delegate.getValue();
    }

    public final MutableLiveData<SaveUserInfoState> getSaveUserInfoStateLiveData() {
        return (MutableLiveData) this.saveUserInfoStateLiveData$delegate.getValue();
    }

    public final boolean getWasSuccessfulSend() {
        return this.wasSuccessfulSend;
    }

    public final void setWasSuccessfulSend(boolean z) {
        this.wasSuccessfulSend = z;
    }

    /* compiled from: UserInfoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/WithdrawalFieldsState;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$1", f = "UserInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WithdrawalFieldsState, Continuation<? super Unit>, Object> {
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
        public final Object invoke(WithdrawalFieldsState withdrawalFieldsState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(withdrawalFieldsState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserInfoViewModel.this.getWithdrawalFieldsLiveData().postValue((WithdrawalFieldsState) this.L$0);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: UserInfoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$2", f = "UserInfoViewModel.kt", i = {}, l = {70, 71, 72}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<UserInfoModel, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(UserInfoModel userInfoModel, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(userInfoModel, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00d2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instructions count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: UserInfoViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/domain/SaveUserInfoState;", "state", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$3", f = "UserInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<SaveUserInfoState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SaveUserInfoState saveUserInfoState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(saveUserInfoState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserInfoViewModel.this.getSaveUserInfoStateLiveData().postValue((SaveUserInfoState) this.L$0);
            return Unit.INSTANCE;
        }
    }

    private final void getOrLoadLoginConfig() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new UserInfoViewModel$getOrLoadLoginConfig$1(this, null), 3, null);
    }

    public final void refreshUserFields() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new UserInfoViewModel$refreshUserFields$1(this, null), 3, null);
    }

    public final void clearUserInfoFlow() {
        this.userInfoUseCase.getSaveUserInfoFlow().setValue(null);
    }

    public final void updateFieldsLiveData(Map<String, ? extends Object> data) {
        Map<String, UserInfoFieldModel> fields;
        UserInfoFieldModel.UsualField usualField;
        Intrinsics.checkNotNullParameter(data, "data");
        FieldsPresentationModel value = getFieldsLiveData().getValue();
        if (value == null || (fields = value.getFields()) == null) {
            return;
        }
        for (Map.Entry<String, UserInfoFieldModel> entry : fields.entrySet()) {
            String key = entry.getKey();
            UserInfoFieldModel value2 = entry.getValue();
            Object obj = data.get(key);
            if (obj != null) {
                if (obj instanceof DateData) {
                    if (Intrinsics.areEqual(key, UserInfoConstantsKt.ID_USER_BIRTHDAY_FIELD)) {
                        boolean z = value2 instanceof UserInfoFieldModel.UsualField;
                        UserInfoFieldModel.UsualField usualField2 = z ? (UserInfoFieldModel.UsualField) value2 : null;
                        if (usualField2 != null) {
                            usualField2.setDateData((DateData) obj);
                        }
                        usualField = z ? (UserInfoFieldModel.UsualField) value2 : null;
                        if (usualField != null) {
                            usualField.setText(((DateData) obj).getStringDate());
                        }
                    }
                } else if (obj instanceof String) {
                    usualField = value2 instanceof UserInfoFieldModel.UsualField ? (UserInfoFieldModel.UsualField) value2 : null;
                    if (usualField != null) {
                        usualField.setText((String) obj);
                    }
                }
            }
        }
    }

    public final void disableAllFields() {
        Map map;
        Map<String, UserInfoFieldModel> fields;
        FieldsPresentationModel value = getFieldsLiveData().getValue();
        if (value == null || (fields = value.getFields()) == null) {
            map = null;
        } else {
            ArrayList arrayList = new ArrayList(fields.size());
            for (Map.Entry<String, UserInfoFieldModel> entry : fields.entrySet()) {
                UserInfoFieldModel value2 = entry.getValue();
                value2.setEnabled(false);
                arrayList.add(TuplesKt.to(entry.getKey(), value2));
            }
            map = MapsKt.toMap(arrayList);
        }
        MutableLiveData<FieldsPresentationModel> fieldsLiveData = getFieldsLiveData();
        if (map == null) {
            map = MapsKt.emptyMap();
        }
        FieldsPresentationModel value3 = getFieldsLiveData().getValue();
        fieldsLiveData.postValue(new FieldsPresentationModel(map, value3 != null ? value3.isAllSet() : false));
    }

    public final void getCurrency() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new UserInfoViewModel$getCurrency$1(this, null), 3, null);
    }

    public final void save(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        clearSavedData();
        this.userInfoPreferences.save(data);
    }

    public final void generateSaveRequestBody(Map<String, String> fieldsData, LoginConfigurationModel loginConfigurationModel) {
        Intrinsics.checkNotNullParameter(fieldsData, "fieldsData");
        Intrinsics.checkNotNullParameter(loginConfigurationModel, "loginConfigurationModel");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new UserInfoViewModel$generateSaveRequestBody$1(loginConfigurationModel, fieldsData, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendUserInfo(SaveRequestBody saveRequestBody) {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(this.sendUserInfoExceptionHandler), null, new UserInfoViewModel$sendUserInfo$1(this, saveRequestBody, null), 2, null);
    }

    public final long getMaxDate() {
        return this.userInfoPreferences.getMaxDate();
    }

    public final void updateDate(DateData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FieldsPresentationModel value = getFieldsLiveData().getValue();
        Map<String, UserInfoFieldModel> fields = value != null ? value.getFields() : null;
        if (fields != null) {
            UserInfoFieldModel userInfoFieldModel = fields.get(UserInfoConstantsKt.ID_USER_BIRTHDAY_FIELD);
            UserInfoFieldModel.UsualField usualField = userInfoFieldModel instanceof UserInfoFieldModel.UsualField ? (UserInfoFieldModel.UsualField) userInfoFieldModel : null;
            if (usualField != null) {
                usualField.setText(data.getStringDate());
                usualField.setDateData(data);
                getBirthdayLiveData().postValue(usualField);
            }
        }
    }

    public final void restartLoading() {
        this.userInfoUseCase.getWithdrawalRequireFields();
    }

    public final String getStringDateFromDataPicker(int i, int i2, int i3) {
        return DateUtil.Companion.getStringDateFromDataPicker(i, i2, i3, getApplicationLanguageData());
    }

    public final void clearSavedData() {
        this.userInfoPreferences.clearCache();
    }
}
