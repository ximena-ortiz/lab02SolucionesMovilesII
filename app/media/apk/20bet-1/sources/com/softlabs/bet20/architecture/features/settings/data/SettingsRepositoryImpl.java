package com.softlabs.bet20.architecture.features.settings.data;

import com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SettingsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/data/SettingsRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/settings/data/SettingsRepository;", "repository", "Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;", "(Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;)V", "loadPreferences", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePreferences", "", "preferences", "(Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SettingsRepositoryImpl implements SettingsRepository {
    public static final int $stable = 8;
    private final UserInfoRepository repository;

    public SettingsRepositoryImpl(UserInfoRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    @Override // com.softlabs.bet20.architecture.features.settings.data.SettingsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadPreferences(kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.userSettings.UserRemotePreferences> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$loadPreferences$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$loadPreferences$1 r0 = (com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$loadPreferences$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$loadPreferences$1 r0 = new com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$loadPreferences$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L65
            goto L46
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L65
            r6 = r5
            com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl r6 = (com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl) r6     // Catch: java.lang.Throwable -> L65
            com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository r6 = r5.repository     // Catch: java.lang.Throwable -> L65
            r0.label = r4     // Catch: java.lang.Throwable -> L65
            java.lang.Object r6 = r6.fetchUserRemotePreferences(r0)     // Catch: java.lang.Throwable -> L65
            if (r6 != r1) goto L46
            return r1
        L46:
            com.softlabs.network.model.response.BaseApiResponse r6 = (com.softlabs.network.model.response.BaseApiResponse) r6     // Catch: java.lang.Throwable -> L65
            java.lang.Integer r0 = r6.getCode()     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L4f
            goto L64
        L4f:
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L65
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L64
            java.lang.Object r0 = r6.getData()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L64
            java.lang.Object r6 = r6.getData()     // Catch: java.lang.Throwable -> L65
            com.softlabs.network.model.response.userSettings.UserRemotePreferences r6 = (com.softlabs.network.model.response.userSettings.UserRemotePreferences) r6     // Catch: java.lang.Throwable -> L65
            r3 = r6
        L64:
            return r3
        L65:
            r6 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)
            java.lang.Throwable r6 = kotlin.Result.m7706exceptionOrNullimpl(r6)
            if (r6 == 0) goto L7b
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            r0.e(r6)
        L7b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl.loadPreferences(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    @Override // com.softlabs.bet20.architecture.features.settings.data.SettingsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object savePreferences(com.softlabs.network.model.response.userSettings.UserRemotePreferences r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$savePreferences$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$savePreferences$1 r0 = (com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$savePreferences$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$savePreferences$1 r0 = new com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl$savePreferences$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L5e
            goto L46
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L5e
            r7 = r5
            com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl r7 = (com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl) r7     // Catch: java.lang.Throwable -> L5e
            com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository r7 = r5.repository     // Catch: java.lang.Throwable -> L5e
            r0.label = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r7.saveUserRemotePreferences(r6, r0)     // Catch: java.lang.Throwable -> L5e
            if (r7 != r1) goto L46
            return r1
        L46:
            com.softlabs.network.model.response.BaseApiResponse r7 = (com.softlabs.network.model.response.BaseApiResponse) r7     // Catch: java.lang.Throwable -> L5e
            java.lang.Integer r6 = r7.getCode()     // Catch: java.lang.Throwable -> L5e
            if (r6 != 0) goto L4f
            goto L58
        L4f:
            int r6 = r6.intValue()     // Catch: java.lang.Throwable -> L5e
            r7 = 200(0xc8, float:2.8E-43)
            if (r6 != r7) goto L58
            goto L59
        L58:
            r4 = r3
        L59:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)     // Catch: java.lang.Throwable -> L5e
            return r6
        L5e:
            r6 = move-exception
            kotlin.Result$Companion r7 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m7703constructorimpl(r6)
            java.lang.Throwable r6 = kotlin.Result.m7706exceptionOrNullimpl(r6)
            if (r6 == 0) goto L74
            timber.log.Timber$Forest r7 = timber.log.Timber.Forest
            r7.e(r6)
        L74:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.settings.data.SettingsRepositoryImpl.savePreferences(com.softlabs.network.model.response.userSettings.UserRemotePreferences, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
