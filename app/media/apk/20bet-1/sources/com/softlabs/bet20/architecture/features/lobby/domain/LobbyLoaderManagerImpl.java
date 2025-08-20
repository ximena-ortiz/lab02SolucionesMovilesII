package com.softlabs.bet20.architecture.features.lobby.domain;

import com.softlabs.bet20.architecture.features.home.domain.SportManager;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLineWithAttemptsUseCase;
import com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveWithAttemptsUseCase;
import com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCase;
import com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList;
import com.softlabs.core.data.domain.models.LangAndAttemptsDto;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LobbyLoaderManager.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/domain/LobbyLoaderManagerImpl;", "Lcom/softlabs/bet20/architecture/features/lobby/domain/LobbyLoaderManager;", "loadStoriesWithAttemptsUseCase", "Lcom/softlabs/bet20/architecture/features/stories/domain/LoadStoriesWithAttemptsUseCase;", "loadSportMenuLineWithAttemptsUseCase", "Lcom/softlabs/bet20/architecture/features/sport_menu/domain/LoadSportMenuLineWithAttemptsUseCase;", "loadSportMenuLiveWithAttemptsUseCase", "Lcom/softlabs/bet20/architecture/features/sport_menu/domain/LoadSportMenuLiveWithAttemptsUseCase;", "sportManager", "Lcom/softlabs/bet20/architecture/features/home/domain/SportManager;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "(Lcom/softlabs/bet20/architecture/features/stories/domain/LoadStoriesWithAttemptsUseCase;Lcom/softlabs/bet20/architecture/features/sport_menu/domain/LoadSportMenuLineWithAttemptsUseCase;Lcom/softlabs/bet20/architecture/features/sport_menu/domain/LoadSportMenuLiveWithAttemptsUseCase;Lcom/softlabs/bet20/architecture/features/home/domain/SportManager;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;)V", "loadSportMenuLineWithAttempts", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSportMenuLiveWithAttempts", "loadStoriesWithAttempts", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStoryList;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LobbyLoaderManagerImpl implements LobbyLoaderManager {
    public static final int $stable = 0;
    private final AppLanguageManager appLanguageManager;
    private final LoadSportMenuLineWithAttemptsUseCase loadSportMenuLineWithAttemptsUseCase;
    private final LoadSportMenuLiveWithAttemptsUseCase loadSportMenuLiveWithAttemptsUseCase;
    private final LoadStoriesWithAttemptsUseCase loadStoriesWithAttemptsUseCase;
    private final SportManager sportManager;

    public LobbyLoaderManagerImpl(LoadStoriesWithAttemptsUseCase loadStoriesWithAttemptsUseCase, LoadSportMenuLineWithAttemptsUseCase loadSportMenuLineWithAttemptsUseCase, LoadSportMenuLiveWithAttemptsUseCase loadSportMenuLiveWithAttemptsUseCase, SportManager sportManager, AppLanguageManager appLanguageManager) {
        Intrinsics.checkNotNullParameter(loadStoriesWithAttemptsUseCase, "loadStoriesWithAttemptsUseCase");
        Intrinsics.checkNotNullParameter(loadSportMenuLineWithAttemptsUseCase, "loadSportMenuLineWithAttemptsUseCase");
        Intrinsics.checkNotNullParameter(loadSportMenuLiveWithAttemptsUseCase, "loadSportMenuLiveWithAttemptsUseCase");
        Intrinsics.checkNotNullParameter(sportManager, "sportManager");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        this.loadStoriesWithAttemptsUseCase = loadStoriesWithAttemptsUseCase;
        this.loadSportMenuLineWithAttemptsUseCase = loadSportMenuLineWithAttemptsUseCase;
        this.loadSportMenuLiveWithAttemptsUseCase = loadSportMenuLiveWithAttemptsUseCase;
        this.sportManager = sportManager;
        this.appLanguageManager = appLanguageManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadSportMenuLiveWithAttempts(kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLiveWithAttempts$1
            if (r0 == 0) goto L14
            r0 = r9
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLiveWithAttempts$1 r0 = (com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLiveWithAttempts$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLiveWithAttempts$1 r0 = new com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLiveWithAttempts$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl r0 = (com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveWithAttemptsUseCase r9 = r8.loadSportMenuLiveWithAttemptsUseCase
            com.softlabs.core.data.domain.models.LangAndAttemptsDto r2 = new com.softlabs.core.data.domain.models.LangAndAttemptsDto
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r4 = r8.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r4 = r4.getCurrentAppLanguageSynchronously()
            java.lang.String r4 = r4.getLang()
            r5 = 2
            r6 = 0
            r7 = 0
            r2.<init>(r4, r7, r5, r6)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r9.execute(r2, r0)
            if (r9 != r1) goto L58
            return r1
        L58:
            r0 = r8
        L59:
            com.softlabs.core.domain.OperationStatus r9 = (com.softlabs.core.domain.OperationStatus) r9
            boolean r1 = r9 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r1 == 0) goto L71
            com.softlabs.bet20.architecture.features.home.domain.SportManager r0 = r0.sportManager
            r1 = r9
            com.softlabs.core.domain.OperationStatus$Success r1 = (com.softlabs.core.domain.OperationStatus.Success) r1
            java.lang.Object r1 = r1.getData()
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r1 = (com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports) r1
            int r1 = r1.getCount()
            r0.updateLiveEventsCount(r1)
        L71:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl.loadSportMenuLiveWithAttempts(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadSportMenuLineWithAttempts(kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1
            if (r0 == 0) goto L14
            r0 = r9
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1 r0 = (com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1 r0 = new com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl$loadSportMenuLineWithAttempts$1
            r0.<init>(r8, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl r0 = (com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLineWithAttemptsUseCase r9 = r8.loadSportMenuLineWithAttemptsUseCase
            com.softlabs.core.data.domain.models.LangAndAttemptsDto r2 = new com.softlabs.core.data.domain.models.LangAndAttemptsDto
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r4 = r8.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r4 = r4.getCurrentAppLanguageSynchronously()
            java.lang.String r4 = r4.getLang()
            r5 = 2
            r6 = 0
            r7 = 0
            r2.<init>(r4, r7, r5, r6)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = r9.execute(r2, r0)
            if (r9 != r1) goto L58
            return r1
        L58:
            r0 = r8
        L59:
            com.softlabs.core.domain.OperationStatus r9 = (com.softlabs.core.domain.OperationStatus) r9
            boolean r1 = r9 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r1 == 0) goto L71
            com.softlabs.bet20.architecture.features.home.domain.SportManager r0 = r0.sportManager
            r1 = r9
            com.softlabs.core.domain.OperationStatus$Success r1 = (com.softlabs.core.domain.OperationStatus.Success) r1
            java.lang.Object r1 = r1.getData()
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r1 = (com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports) r1
            int r1 = r1.getCount()
            r0.updatePreMatchEventsCount(r1)
        L71:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManagerImpl.loadSportMenuLineWithAttempts(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.bet20.architecture.features.lobby.domain.LobbyLoaderManager
    public Object loadStoriesWithAttempts(Continuation<? super OperationStatus<SmallStoryList>> continuation) {
        return this.loadStoriesWithAttemptsUseCase.execute(new LangAndAttemptsDto(this.appLanguageManager.getCurrentAppLanguageSynchronously().getLang(), 0, 2, null), continuation);
    }
}
