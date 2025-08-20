package com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote;

import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepository;
import com.softlabs.domain.promoBlockers.PromoBlockersManager;
import com.softlabs.userinfo.domain.user.domain.userComPointsData.UserComPointsDataManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetBettorTournamentsWithVipWidgetUseCaseImpl.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001b\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/domain/domainRemote/GetBettorTournamentsWithVipWidgetUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/domain/domainRemote/GetBettorTournamentsWithVipWidgetUseCase;", "bettorsTournamentRepository", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepository;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "promoBlockersManager", "Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;", "userComPointsDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepository;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;Lcom/softlabs/userinfo/domain/user/domain/userComPointsData/UserComPointsDataManager;)V", "execute", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState;", "input", "Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "(Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetBettorTournamentsWithVipWidgetUseCaseImpl implements GetBettorTournamentsWithVipWidgetUseCase {
    public static final int $stable = 8;
    private final BettorsTournamentRepository bettorsTournamentRepository;
    private final PromoBlockersManager promoBlockersManager;
    private final ResourceProvider resourceProvider;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;
    private final UserComPointsDataManager userComPointsDataManager;

    public GetBettorTournamentsWithVipWidgetUseCaseImpl(BettorsTournamentRepository bettorsTournamentRepository, ResourceProvider resourceProvider, UserAlreadyLoggedInManager userAlreadyLoggedInManager, PromoBlockersManager promoBlockersManager, UserComPointsDataManager userComPointsDataManager) {
        Intrinsics.checkNotNullParameter(bettorsTournamentRepository, "bettorsTournamentRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        Intrinsics.checkNotNullParameter(promoBlockersManager, "promoBlockersManager");
        Intrinsics.checkNotNullParameter(userComPointsDataManager, "userComPointsDataManager");
        this.bettorsTournamentRepository = bettorsTournamentRepository;
        this.resourceProvider = resourceProvider;
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
        this.promoBlockersManager = promoBlockersManager;
        this.userComPointsDataManager = userComPointsDataManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017b  */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse r26, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.more.morePresentation.models.MoreScreenPresentationState> r27) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainRemote.GetBettorTournamentsWithVipWidgetUseCaseImpl.execute(com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
