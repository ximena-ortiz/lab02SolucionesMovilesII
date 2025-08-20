package com.softlabs.bet20.architecture.features.start.splash.presentation;

import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.google.gson.Gson;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.network.NetworkManager;
import com.softlabs.bet20.architecture.features.configuration.domain.LoadConfigurationUseCase;
import com.softlabs.bet20.architecture.features.home.domain.BackgroundTimeManager;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.start.splash.data.UpdateAppPackage;
import com.softlabs.bet20.architecture.features.start.splash.domain.SplashUseCase;
import com.softlabs.bet20.architecture.features.token.domain.FirebaseTokenUseCase;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.network.domain.provider.AppsFlyerGaidManager;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCase;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: SplashViewModel.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018J\u000e\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u001dJ\u0011\u0010D\u001a\u00020BH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010EJ\b\u0010F\u001a\u00020BH\u0002J\b\u0010G\u001a\u00020BH\u0002J\b\u0010H\u001a\u00020BH\u0002J\u0006\u0010I\u001a\u00020BJ\u0006\u0010J\u001a\u00020.J\b\u0010K\u001a\u00020BH\u0002J\b\u0010L\u001a\u00020BH\u0002J\u0011\u0010M\u001a\u00020BH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010ER\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001b0)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b/\u00100R!\u00102\u001a\b\u0012\u0004\u0012\u0002030-8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b4\u00100R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006N"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/splash/presentation/SplashViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "splashUseCase", "Lcom/softlabs/bet20/architecture/features/start/splash/domain/SplashUseCase;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "firebaseTokenUseCase", "Lcom/softlabs/bet20/architecture/features/token/domain/FirebaseTokenUseCase;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "appsFlyerGaidManager", "Lcom/softlabs/network/domain/provider/AppsFlyerGaidManager;", "networkManager", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager;", "appsPrefs", "Lcom/softlabs/preferences/AppPrefs;", "gson", "Lcom/google/gson/Gson;", "loadConfigurationsUseCase", "Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadConfigurationUseCase;", "backgroundTimeManager", "Lcom/softlabs/bet20/architecture/features/home/domain/BackgroundTimeManager;", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/bet20/architecture/features/start/splash/domain/SplashUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/bet20/architecture/features/token/domain/FirebaseTokenUseCase;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/network/domain/provider/AppsFlyerGaidManager;Lcom/softlabs/bet20/architecture/core/network/NetworkManager;Lcom/softlabs/preferences/AppPrefs;Lcom/google/gson/Gson;Lcom/softlabs/bet20/architecture/features/configuration/domain/LoadConfigurationUseCase;Lcom/softlabs/bet20/architecture/features/home/domain/BackgroundTimeManager;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "_networkStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/core/network/NetworkManager$NetworkState;", "downloadAppUrl", "", "getDownloadAppUrl", "()Ljava/lang/String;", "setDownloadAppUrl", "(Ljava/lang/String;)V", "loadIpDataUseCase", "Lcom/softlabs/userinfo/domain/ipData/domain/LoadIpDataUseCase;", "getLoadIpDataUseCase", "()Lcom/softlabs/userinfo/domain/ipData/domain/LoadIpDataUseCase;", "loadIpDataUseCase$delegate", "Lkotlin/Lazy;", "networkStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getNetworkStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "successfulLoad", "Landroidx/lifecycle/MutableLiveData;", "", "getSuccessfulLoad", "()Landroidx/lifecycle/MutableLiveData;", "successfulLoad$delegate", "tokenResponse", "", "getTokenResponse", "tokenResponse$delegate", "updatePackageRequired", "Lcom/softlabs/bet20/architecture/features/start/splash/data/UpdateAppPackage;", "getUpdatePackageRequired", "()Lcom/softlabs/bet20/architecture/features/start/splash/data/UpdateAppPackage;", "setUpdatePackageRequired", "(Lcom/softlabs/bet20/architecture/features/start/splash/data/UpdateAppPackage;)V", "updateRequired", "getUpdateRequired", "()Z", "setUpdateRequired", "(Z)V", "confirmToken", "", "token", "getDataFromRemoteConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGaid", "getIpData", "getStories", "initialize", "isCanInputPin", "launchInitialLoad", "loadConfigurations", "updateApp", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SplashViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<NetworkManager.NetworkState> _networkStateFlow;
    private final AppLanguageManager appLanguageManager;
    private final AppsFlyerGaidManager appsFlyerGaidManager;
    private final AppPrefs appsPrefs;
    private final BackgroundTimeManager backgroundTimeManager;
    private final AppDispatchers dispatchers;
    public String downloadAppUrl;
    private final FirebaseTokenUseCase firebaseTokenUseCase;
    private final Gson gson;
    private final LoadConfigurationUseCase loadConfigurationsUseCase;
    private final Lazy loadIpDataUseCase$delegate;
    private final NetworkManager networkManager;
    private final StateFlow<NetworkManager.NetworkState> networkStateFlow;
    private final ResourceProvider resourceProvider;
    private SplashUseCase splashUseCase;
    private final Lazy successfulLoad$delegate;
    private final Lazy tokenResponse$delegate;
    private UpdateAppPackage updatePackageRequired;
    private boolean updateRequired;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashViewModel(SplashUseCase splashUseCase, AppLanguageManager appLanguageManager, FirebaseTokenUseCase firebaseTokenUseCase, ResourceProvider resourceProvider, AppsFlyerGaidManager appsFlyerGaidManager, NetworkManager networkManager, AppPrefs appsPrefs, Gson gson, LoadConfigurationUseCase loadConfigurationsUseCase, BackgroundTimeManager backgroundTimeManager, AppDispatchers dispatchers) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(splashUseCase, "splashUseCase");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(firebaseTokenUseCase, "firebaseTokenUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(appsFlyerGaidManager, "appsFlyerGaidManager");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(appsPrefs, "appsPrefs");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(loadConfigurationsUseCase, "loadConfigurationsUseCase");
        Intrinsics.checkNotNullParameter(backgroundTimeManager, "backgroundTimeManager");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.splashUseCase = splashUseCase;
        this.appLanguageManager = appLanguageManager;
        this.firebaseTokenUseCase = firebaseTokenUseCase;
        this.resourceProvider = resourceProvider;
        this.appsFlyerGaidManager = appsFlyerGaidManager;
        this.networkManager = networkManager;
        this.appsPrefs = appsPrefs;
        this.gson = gson;
        this.loadConfigurationsUseCase = loadConfigurationsUseCase;
        this.backgroundTimeManager = backgroundTimeManager;
        this.dispatchers = dispatchers;
        final SplashViewModel splashViewModel = this;
        this.loadIpDataUseCase$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<LoadIpDataUseCase>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.userinfo.domain.ipData.domain.LoadIpDataUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final LoadIpDataUseCase invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(LoadIpDataUseCase.class), qualifier, function0);
            }
        });
        this.tokenResponse$delegate = LazyKt.lazy(new Function0<MutableLiveData<Integer>>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Integer> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.successfulLoad$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        MutableStateFlow<NetworkManager.NetworkState> MutableStateFlow = StateFlowKt.MutableStateFlow(NetworkManager.NetworkState.DEFAULT);
        this._networkStateFlow = MutableStateFlow;
        this.networkStateFlow = MutableStateFlow;
        initialize();
        FlowKt.launchIn(FlowKt.onEach(this.splashUseCase.getErrorFlow(), new AnonymousClass1(null)), getCoroutineScope());
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass2(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), dispatchers.getIo(), null, new AnonymousClass3(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadIpDataUseCase getLoadIpDataUseCase() {
        return (LoadIpDataUseCase) this.loadIpDataUseCase$delegate.getValue();
    }

    public final MutableLiveData<Integer> getTokenResponse() {
        return (MutableLiveData) this.tokenResponse$delegate.getValue();
    }

    public final MutableLiveData<Boolean> getSuccessfulLoad() {
        return (MutableLiveData) this.successfulLoad$delegate.getValue();
    }

    public final StateFlow<NetworkManager.NetworkState> getNetworkStateFlow() {
        return this.networkStateFlow;
    }

    public final String getDownloadAppUrl() {
        String str = this.downloadAppUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("downloadAppUrl");
        return null;
    }

    public final void setDownloadAppUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.downloadAppUrl = str;
    }

    public final boolean getUpdateRequired() {
        return this.updateRequired;
    }

    public final void setUpdateRequired(boolean z) {
        this.updateRequired = z;
    }

    public final UpdateAppPackage getUpdatePackageRequired() {
        return this.updatePackageRequired;
    }

    public final void setUpdatePackageRequired(UpdateAppPackage updateAppPackage) {
        this.updatePackageRequired = updateAppPackage;
    }

    public final boolean isCanInputPin() {
        String str = this.appsPrefs.getPrivateKey().get();
        if (str == null || str.length() == 0) {
            return false;
        }
        String str2 = this.appsPrefs.getPublicKey().get();
        return !(str2 == null || str2.length() == 0);
    }

    /* compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@"}, d2 = {"", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$1", f = "SplashViewModel.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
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
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = (String) this.L$0;
                if (str != null) {
                    this.label = 1;
                    if (SplashViewModel.this.getErrorMessageFlow().emit(new ErrorMessageResourceType.Message(str), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$2", f = "SplashViewModel.kt", i = {}, l = {79, 79}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.stateIn(SplashViewModel.this.networkManager.getNetworkStateFlow(), SplashViewModel.this.getCoroutineScope(), this);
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
            final SplashViewModel splashViewModel = SplashViewModel.this;
            this.label = 2;
            if (((StateFlow) obj).collect(new FlowCollector<NetworkManager.NetworkState>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(NetworkManager.NetworkState networkState, Continuation continuation) {
                    return emit2(networkState, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(NetworkManager.NetworkState networkState, Continuation<? super Unit> continuation) {
                    Object emit = SplashViewModel.this._networkStateFlow.emit(networkState, continuation);
                    return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    /* compiled from: SplashViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$3", f = "SplashViewModel.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SplashViewModel.this.backgroundTimeManager.clearBackgroundStopTime(this) == coroutine_suspended) {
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

    public final void initialize() {
        getGaid();
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SplashViewModel$initialize$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadConfigurations() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new SplashViewModel$loadConfigurations$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getIpData() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new SplashViewModel$getIpData$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getStories() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new SplashViewModel$getStories$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchInitialLoad() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SplashViewModel$launchInitialLoad$1(this, null), 3, null);
    }

    public final void confirmToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new SplashViewModel$confirmToken$1(this, token, null), 3, null);
    }

    private final void getGaid() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new SplashViewModel$getGaid$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getDataFromRemoteConfig(Continuation<? super Unit> continuation) {
        Flow retry$default;
        retry$default = FlowKt__ErrorsKt.retry$default(FlowKt.flow(new SplashViewModel$getDataFromRemoteConfig$2(this, null)), 0L, new SplashViewModel$getDataFromRemoteConfig$3(null), 1, null);
        Object collect = FlowKt.collect(retry$default, continuation);
        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056 A[Catch: Exception -> 0x002f, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x002b, B:24:0x0052, B:26:0x0056, B:30:0x006b), top: B:38:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateApp(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$updateApp$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$updateApp$1 r0 = (com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$updateApp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$updateApp$1 r0 = new com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel$updateApp$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel r0 = (com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2f
            goto L52
        L2f:
            r6 = move-exception
            goto L70
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl$Companion r6 = com.softlabs.bet20.architecture.features.environmentControl.EnvironmentControl.Companion
            boolean r6 = r6.allowVersionUpdate()
            if (r6 == 0) goto L76
            com.softlabs.bet20.architecture.features.start.splash.domain.SplashUseCase r6 = r5.splashUseCase     // Catch: java.lang.Exception -> L6e
            r0.L$0 = r5     // Catch: java.lang.Exception -> L6e
            r0.label = r4     // Catch: java.lang.Exception -> L6e
            java.lang.Object r6 = r6.getVersionUpdate(r0)     // Catch: java.lang.Exception -> L6e
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r5
        L52:
            com.softlabs.bet20.architecture.features.start.splash.domain.SplashUseCase$UpdateAppDomainModel r6 = (com.softlabs.bet20.architecture.features.start.splash.domain.SplashUseCase.UpdateAppDomainModel) r6     // Catch: java.lang.Exception -> L2f
            if (r6 == 0) goto L78
            java.lang.String r1 = r6.getDownloadAppUrl()     // Catch: java.lang.Exception -> L2f
            r0.setDownloadAppUrl(r1)     // Catch: java.lang.Exception -> L2f
            java.lang.String r6 = r6.getAppVersion()     // Catch: java.lang.Exception -> L2f
            java.lang.String r1 = "1.19.1.223524"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)     // Catch: java.lang.Exception -> L2f
            if (r6 != 0) goto L6a
            goto L6b
        L6a:
            r4 = r3
        L6b:
            r0.updateRequired = r4     // Catch: java.lang.Exception -> L2f
            goto L78
        L6e:
            r6 = move-exception
            r0 = r5
        L70:
            r6.printStackTrace()
            r0.updateRequired = r3
            goto L78
        L76:
            r5.updateRequired = r3
        L78:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.splash.presentation.SplashViewModel.updateApp(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
