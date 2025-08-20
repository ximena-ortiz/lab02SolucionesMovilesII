package com.softlabs.bet20.architecture.features.settings.domain;

import com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveUserOddFormatUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/domain/SaveUserOddFormatUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/settings/domain/SaveUserOddFormatUseCase;", "userInfoRepository", "Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;Lcom/softlabs/preferences/AppPrefs;)V", "execute", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "input", "(Lcom/softlabs/core/domain/enums/OddsFormatType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveUserOddFormatUseCaseImpl implements SaveUserOddFormatUseCase {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final UserInfoRepository userInfoRepository;

    public SaveUserOddFormatUseCaseImpl(UserInfoRepository userInfoRepository, AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(userInfoRepository, "userInfoRepository");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.userInfoRepository = userInfoRepository;
        this.appPrefs = appPrefs;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.core.domain.enums.OddsFormatType r5, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.enums.OddsFormatType> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            com.softlabs.core.domain.enums.OddsFormatType r5 = (com.softlabs.core.domain.enums.OddsFormatType) r5
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl r0 = (com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository r6 = r4.userInfoRepository
            int r2 = r5.getId()
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.saveUserOddFormat(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r0 = r4
        L51:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto L61
            com.softlabs.preferences.AppPrefs r6 = r0.appPrefs
            com.fredporciuncula.flow.preferences.Preference r6 = r6.getOddsFormat()
            r6.set(r5)
            goto L65
        L61:
            boolean r0 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r0 != 0) goto L66
        L65:
            return r5
        L66:
            java.lang.Exception r5 = new java.lang.Exception
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.settings.domain.SaveUserOddFormatUseCaseImpl.execute(com.softlabs.core.domain.enums.OddsFormatType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
