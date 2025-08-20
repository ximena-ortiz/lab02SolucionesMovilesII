package com.softlabs.bet20.architecture.features.language.domain;

import com.softlabs.bet20.GlobalKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: AppTranslationsManager.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016JF\u0010\u0012\u001a\u00020\b*\u00020\b2.\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\b\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00070\u0007j\u0002`\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R<\u0010\u0005\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020\b\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00070\u00070\u0007j\u0002`\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManagerImpl;", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "loadAppTranslationsUseCase", "Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppTranslationsUseCase;", "(Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppTranslationsUseCase;)V", "translations", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/language/AppTranslations;", "loadAppTranslations", "", "lang", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translate", "key", "useTranslationKeyOnNotFound", "", "getTranslationString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppTranslationsManagerImpl implements AppTranslationsManager {
    public static final int $stable = 8;
    private final LoadAppTranslationsUseCase loadAppTranslationsUseCase;
    private final MutableStateFlow<HashMap<String, HashMap<String, HashMap<String, String>>>> translations;

    public AppTranslationsManagerImpl(LoadAppTranslationsUseCase loadAppTranslationsUseCase) {
        Intrinsics.checkNotNullParameter(loadAppTranslationsUseCase, "loadAppTranslationsUseCase");
        this.loadAppTranslationsUseCase = loadAppTranslationsUseCase;
        this.translations = StateFlowKt.MutableStateFlow(new HashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[RETURN] */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlinx.coroutines.flow.MutableStateFlow] */
    @Override // com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadAppTranslations(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl$loadAppTranslations$1
            if (r0 == 0) goto L14
            r0 = r8
            com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl$loadAppTranslations$1 r0 = (com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl$loadAppTranslations$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl$loadAppTranslations$1 r0 = new com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl$loadAppTranslations$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5e
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.flow.MutableStateFlow r7 = (kotlinx.coroutines.flow.MutableStateFlow) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.MutableStateFlow<java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>>>> r8 = r6.translations
            com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCase r2 = r6.loadAppTranslationsUseCase
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r7 = r2.execute(r7, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            r5 = r8
            r8 = r7
            r7 = r5
        L52:
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r7 = r7.emit(r8, r0)
            if (r7 != r1) goto L5e
            return r1
        L5e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManagerImpl.loadAppTranslations(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager
    public String translate(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getTranslationString(key, this.translations.getValue(), z);
    }

    static /* synthetic */ String getTranslationString$default(AppTranslationsManagerImpl appTranslationsManagerImpl, String str, HashMap hashMap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return appTranslationsManagerImpl.getTranslationString(str, hashMap, z);
    }

    private final String getTranslationString(String str, HashMap<String, HashMap<String, HashMap<String, String>>> hashMap, boolean z) {
        HashMap<String, String> hashMap2;
        List split$default = StringsKt.split$default((CharSequence) str, new String[]{"_._"}, false, 0, 6, (Object) null);
        if (split$default.size() == 3) {
            HashMap<String, HashMap<String, String>> hashMap3 = hashMap.get(split$default.get(0));
            if (hashMap3 == null || (hashMap2 = hashMap3.get(split$default.get(1))) == null || (str = hashMap2.get(split$default.get(2))) == null) {
                str = z ? (String) split$default.get(2) : GlobalKt.TRANSLATION_NOT_FOUND;
            }
            Intrinsics.checkNotNull(str);
        }
        return str;
    }
}
