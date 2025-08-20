package com.softlabs.bet20.architecture.features.start.registration.data;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.network.api.registration.RegistrationApi;
import com.softlabs.network.model.error.RegistrationError;
import com.softlabs.network.model.request.registration.ConfirmationVerificationData;
import com.softlabs.network.model.request.registration.RegistrationRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.configurations.ConfigRegistrationChild;
import com.softlabs.network.model.response.registration.ProvinceResponse;
import com.softlabs.network.model.response.registration.RegistrationResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: RegistrationRepository.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J;\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ3\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010!\u001a\u00020\"H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", NotificationCompat.CATEGORY_SERVICE, "Lcom/softlabs/network/api/registration/RegistrationApi;", "getService", "()Lcom/softlabs/network/api/registration/RegistrationApi;", "service$delegate", "Lkotlin/Lazy;", "getProvinces", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/registration/ProvinceResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRegistrationConfigurations", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;", "provider", "", "fromGooglePlay", "", "(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/softlabs/network/model/response/registration/RegistrationResponse;", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/registration/RegistrationRequestBody;", "signature", "", "timestamp", "", "referer", "(Lcom/softlabs/network/model/request/registration/RegistrationRequestBody;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVerificationCode", "", "sendVerificationData", "Lcom/softlabs/network/model/request/registration/ConfirmationVerificationData;", "(Ljava/lang/String;Ljava/lang/Long;Lcom/softlabs/network/model/request/registration/ConfirmationVerificationData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy service$delegate;

    public RegistrationRepository() {
        final RegistrationRepository registrationRepository = this;
        this.service$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<RegistrationApi>() { // from class: com.softlabs.bet20.architecture.features.start.registration.data.RegistrationRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.network.api.registration.RegistrationApi, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final RegistrationApi invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(RegistrationApi.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RegistrationApi getService() {
        return (RegistrationApi) this.service$delegate.getValue();
    }

    public final Object loadRegistrationConfigurations(Integer num, boolean z, Continuation<? super ApiResult<ConfigRegistrationChild>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new RegistrationRepository$loadRegistrationConfigurations$2(this, num, z, null), continuation, 3, null);
    }

    public final Object sendVerificationCode(String str, Long l, ConfirmationVerificationData confirmationVerificationData, Continuation<? super BaseApiResponse<Object>> continuation) {
        return getService().sendVerificationCode(confirmationVerificationData, str, l, continuation);
    }

    public final Object register(RegistrationRequestBody registrationRequestBody, String str, Long l, String str2, Continuation<? super ApiResult<RegistrationResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(RegistrationError.class), new RegistrationRepository$register$2(this, registrationRequestBody, str, l, str2, null), continuation, 1, null);
    }

    public final Object getProvinces(Continuation<? super BaseApiResponse<ProvinceResponse>> continuation) {
        return getService().getProvinces(continuation);
    }
}
