package com.softlabs.bet20.architecture.features.language.data;

import com.softlabs.network.api.language.LanguageApi;
import com.softlabs.network.model.response.language.SupportedLanguage;
import java.util.List;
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
import retrofit2.Response;
/* compiled from: LanguageRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/data/AppSupportLanguagesRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/language/data/AppSupportLanguagesRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "languageApi", "Lcom/softlabs/network/api/language/LanguageApi;", "getLanguageApi", "()Lcom/softlabs/network/api/language/LanguageApi;", "languageApi$delegate", "Lkotlin/Lazy;", "loadSupportedLanguages", "Lretrofit2/Response;", "", "Lcom/softlabs/network/model/response/language/SupportedLanguage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppSupportLanguagesRepositoryImpl implements AppSupportLanguagesRepository, KoinComponent {
    public static final int $stable = 8;
    private final Lazy languageApi$delegate;

    public AppSupportLanguagesRepositoryImpl() {
        final AppSupportLanguagesRepositoryImpl appSupportLanguagesRepositoryImpl = this;
        this.languageApi$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<LanguageApi>() { // from class: com.softlabs.bet20.architecture.features.language.data.AppSupportLanguagesRepositoryImpl$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.network.api.language.LanguageApi, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final LanguageApi invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(LanguageApi.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final LanguageApi getLanguageApi() {
        return (LanguageApi) this.languageApi$delegate.getValue();
    }

    @Override // com.softlabs.bet20.architecture.features.language.data.AppSupportLanguagesRepository
    public Object loadSupportedLanguages(Continuation<? super Response<List<SupportedLanguage>>> continuation) {
        return getLanguageApi().loadSupportedLanguages(continuation);
    }
}
