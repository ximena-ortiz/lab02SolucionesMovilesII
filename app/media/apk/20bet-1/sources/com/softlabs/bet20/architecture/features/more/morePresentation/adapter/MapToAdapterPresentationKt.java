package com.softlabs.bet20.architecture.features.more.morePresentation.adapter;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.MapToPresentationKt;
import com.softlabs.bet20.architecture.features.more.morePresentation.adapter.model.ViewPagerPresentationModel;
import com.softlabs.database.entities.PromoBlockers;
import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import com.softlabs.network.model.response.bettorTournaments.TournamentParticipationInfoResponse;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToAdapterPresentation.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0002\u001a^\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¨\u0006\u0014"}, d2 = {"addVipCasinoWidget", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel;", "promoBlockers", "Lcom/softlabs/database/entities/PromoBlockers;", "casinoRate", "", "addVipSportWidget", "sportRate", "mapToAdapter", "", "tournamentData", "Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "participationInfoList", "Lcom/softlabs/network/model/response/bettorTournaments/TournamentParticipationInfoResponse;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "isAuth", "", "vipSportWidgetFeatureEnabled", "vipCasinoWidgetFeatureEnabled", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MapToAdapterPresentationKt {
    public static final List<ViewPagerPresentationModel> mapToAdapter(PromoBlockers promoBlockers, ActiveTournamentsResponse activeTournamentsResponse, List<TournamentParticipationInfoResponse> list, ResourceProvider resourceProvider, boolean z, double d, double d2, boolean z2, boolean z3) {
        ViewPagerPresentationModel addVipCasinoWidget;
        ViewPagerPresentationModel addVipSportWidget;
        Intrinsics.checkNotNullParameter(promoBlockers, "promoBlockers");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        List<ViewPagerPresentationModel.BettersTournamentsPresentationModel> mapToPresentation = MapToPresentationKt.mapToPresentation(activeTournamentsResponse, list, resourceProvider, z);
        if (mapToPresentation == null) {
            mapToPresentation = CollectionsKt.emptyList();
        }
        List<ViewPagerPresentationModel> mutableList = CollectionsKt.toMutableList((Collection) mapToPresentation);
        if ((!promoBlockers.isBlockedVip() || !promoBlockers.isBlockedPromotions()) && z) {
            if (z2 && (addVipSportWidget = addVipSportWidget(promoBlockers, d2)) != null) {
                mutableList.add(addVipSportWidget);
            }
            if (z3 && !promoBlockers.isBlockedCasino() && (addVipCasinoWidget = addVipCasinoWidget(promoBlockers, d)) != null) {
                mutableList.add(addVipCasinoWidget);
            }
        }
        return mutableList;
    }

    private static final ViewPagerPresentationModel addVipCasinoWidget(PromoBlockers promoBlockers, double d) {
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (promoBlockers.isBlockedCasino() && promoBlockers.isBlockedPromotions())) {
            return null;
        }
        return ViewPagerPresentationModel.VipCasinoWidget.INSTANCE;
    }

    private static final ViewPagerPresentationModel addVipSportWidget(PromoBlockers promoBlockers, double d) {
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || (promoBlockers.isBlockedVip() && promoBlockers.isBlockedPromotions())) {
            return null;
        }
        return ViewPagerPresentationModel.VipSportWidget.INSTANCE;
    }
}
