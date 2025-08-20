package com.softlabs.bet20.architecture.features.language.domain;

import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.core.data.models.AppLanguageKt;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.core.data.models.ApplicationLocaleData;
import com.softlabs.network.model.response.language.SupportedLanguage;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: AppLanguageManager.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ#\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\u000bH\u0016J\u001a\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\"H\u0002J\u0011\u0010#\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010$R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManagerImpl;", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "loadLanguageUseCase", "Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppLanguageUseCase;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "(Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppLanguageUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;)V", "_languageFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "currentLocale", "Ljava/util/Locale;", "languageFlow", "Lkotlinx/coroutines/flow/Flow;", "getLanguageFlow", "()Lkotlinx/coroutines/flow/Flow;", "supportedLanguages", "", "Lcom/softlabs/network/model/response/language/SupportedLanguage;", "changeAppLanguage", "", "ignoreSavedLanguage", "", "lang", "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentAppLanguageSynchronously", "getCurrentAppLocaleSynchronously", "getDefaultAppLanguage", "getSavedOrDevicesLanguage", "setLocaleFromLanguage", "localeData", "Lcom/softlabs/core/data/models/ApplicationLocaleData;", "tryToLoadSupportLanguagesAndUpdateLocal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppLanguageManagerImpl implements AppLanguageManager {
    public static final int $stable = 8;
    private final MutableStateFlow<ApplicationLanguageData> _languageFlow;
    private final AppTranslationsManager appTranslationsManager;
    private Locale currentLocale;
    private final LoadAppLanguageUseCase loadLanguageUseCase;
    private final SettingsUseCase settingsUseCase;
    private List<SupportedLanguage> supportedLanguages;

    public AppLanguageManagerImpl(LoadAppLanguageUseCase loadLanguageUseCase, AppTranslationsManager appTranslationsManager, SettingsUseCase settingsUseCase) {
        String str;
        ApplicationLocaleData localeData;
        Intrinsics.checkNotNullParameter(loadLanguageUseCase, "loadLanguageUseCase");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        this.loadLanguageUseCase = loadLanguageUseCase;
        this.appTranslationsManager = appTranslationsManager;
        this.settingsUseCase = settingsUseCase;
        MutableStateFlow<ApplicationLanguageData> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._languageFlow = MutableStateFlow;
        ApplicationLanguageData value = MutableStateFlow.getValue();
        this.currentLocale = new Locale((value == null || (localeData = value.getLocaleData()) == null || (str = localeData.getLocale()) == null) ? AppLanguageManagerKt.DEFAULT_STRING_LOCALE : str);
        this.supportedLanguages = CollectionsKt.emptyList();
        FlowKt.flow(new AnonymousClass1(null));
    }

    @Override // com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager
    public Flow<ApplicationLanguageData> getLanguageFlow() {
        return FlowKt.filterNotNull(this._languageFlow);
    }

    /* compiled from: AppLanguageManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/softlabs/network/model/response/language/SupportedLanguage;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$1", f = "AppLanguageManager.kt", i = {}, l = {62, 63}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends SupportedLanguage>>, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends SupportedLanguage>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<SupportedLanguage>>) flowCollector, continuation);
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<SupportedLanguage>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (AppLanguageManagerImpl.this.tryToLoadSupportLanguagesAndUpdateLocal(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            this.label = 2;
            if (AppLanguageManager.DefaultImpls.changeAppLanguage$default(AppLanguageManagerImpl.this, false, null, this, 3, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager
    public ApplicationLanguageData getCurrentAppLanguageSynchronously() {
        ApplicationLanguageData value = this._languageFlow.getValue();
        return value == null ? AppLanguageKt.getDefaultAppLanguage() : value;
    }

    @Override // com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager
    public ApplicationLanguageData getDefaultAppLanguage() {
        return AppLanguageKt.getDefaultAppLanguage();
    }

    @Override // com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager
    public Locale getCurrentAppLocaleSynchronously() {
        return this.currentLocale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tryToLoadSupportLanguagesAndUpdateLocal(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1 r0 = (com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1 r0 = new com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl$tryToLoadSupportLanguagesAndUpdateLocal$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl r0 = (com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L53
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.List<com.softlabs.network.model.response.language.SupportedLanguage> r5 = r4.supportedLanguages
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L57
            com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCase r5 = r4.loadLanguageUseCase
            com.softlabs.core.domain.UseCase r5 = (com.softlabs.core.domain.UseCase) r5
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.execute(r2, r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            r0 = r4
        L53:
            java.util.List r5 = (java.util.List) r5
            r0.supportedLanguages = r5
        L57:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl.tryToLoadSupportLanguagesAndUpdateLocal(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ed A[RETURN] */
    @Override // com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object changeAppLanguage(boolean r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerImpl.changeAppLanguage(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager
    public String getSavedOrDevicesLanguage(boolean z, String str) {
        String savedLanguage = !z ? this.settingsUseCase.getSavedLanguage() : null;
        String str2 = savedLanguage;
        if (str2 == null || str2.length() == 0) {
            if (str == null) {
                String locale = Locale.getDefault().toString();
                Intrinsics.checkNotNullExpressionValue(locale, "toString(...)");
                return locale;
            }
            return str;
        }
        return savedLanguage;
    }

    private final Locale setLocaleFromLanguage(ApplicationLocaleData applicationLocaleData) {
        if (applicationLocaleData.getAlternativeIso() == null || applicationLocaleData.getCountry() == null) {
            return applicationLocaleData.getAlternativeIso() != null ? new Locale(applicationLocaleData.getAlternativeIso()) : applicationLocaleData.getCountry() != null ? new Locale(applicationLocaleData.getLocale(), applicationLocaleData.getCountry()) : new Locale(applicationLocaleData.getLocale());
        }
        return new Locale(applicationLocaleData.getAlternativeIso(), applicationLocaleData.getCountry());
    }
}
