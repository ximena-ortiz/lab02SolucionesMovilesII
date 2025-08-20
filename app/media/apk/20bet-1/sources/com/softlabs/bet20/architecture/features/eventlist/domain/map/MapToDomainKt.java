package com.softlabs.bet20.architecture.features.eventlist.domain.map;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel;
import com.softlabs.bet20.architecture.features.eventlist.data.EventData;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventCompetitor;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventMarket;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventOutcome;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventPlayer;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations;
import com.softlabs.bet20.architecture.features.fullEvent.data.OutcomeMode;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.market.marketUtils.MarketNameParserKt;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.core.domain.enums.MarketStatus;
import com.softlabs.network.model.response.events.Player;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastOutcomesWithEventId;
import com.softlabs.network.model.response.forecast.forecastActive.Outcome;
import com.softlabs.network.model.response.market.MarketDescription;
import com.softlabs.network.model.response.market.MatchStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToDomain.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aR\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00010\b2\u0006\u0010\f\u001a\u00020\u0004\u001a*\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0001\u001aª\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00010\b2*\u0010\u0018\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010\u001d\u001a\u00020\n2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 `!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\b2\"\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b0\u001fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b`!2\u0006\u0010%\u001a\u00020&2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+\u001aÒ\u0001\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042*\u0010\u0018\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010\u001d\u001a\u00020\n2\"\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b0\u001fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b`!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010*\u001a\u00020+\u001a\u009a\u0002\u00101\u001a\u00020\u0011*\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00010\b2*\u0010\u0018\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010\u001d\u001a\u00020\n2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 0\u001fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020 `!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\b2\"\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b0\u001fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b`!2\u0006\u0010%\u001a\u00020&2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002\u001az\u00102\u001a\u00020\u001a*\u0002032\b\u00104\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u001b2*\u0010\u0018\u001a&\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u00107\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\nH\u0002¨\u00068"}, d2 = {"getMarket", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventMarket;", GlobalKt.ARG_EVENT_ID, "", "relations", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "marketsWithMain", "", "", "", "marketsOrder", "kindOfSportId", "getMarketForForecast", "forecastForecastOutcomesEvents", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastOutcomesWithEventId;", "mapToDomain", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData;", "events", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData$Event;", "oldEventList", FirebaseAnalytics.Param.COUPON, "Lcom/softlabs/bet20/architecture/features/coupon/domain/LiteCouponDomainModel;", "orderedMarkets", "onClick", "Lkotlin/Function5;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Outcome;", "", "", "apiIsEnabled", "matchStatuses", "Ljava/util/HashMap;", "Lcom/softlabs/network/model/response/market/MatchStatus;", "Lkotlin/collections/HashMap;", "marketDescriptionMap", "Lcom/softlabs/network/model/response/market/MarketDescription;", "outcomeTypes", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "forecastOutcomesEvents", AppLanguageManagerKt.ARG_APPLICATION_LANGUAGE_DATA, "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "toDomainMarket", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Market;", "oldMarkets", "competitor1Id", "competitor2Id", "toEvent", "toOutcome", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventOutcome;", "oldOutcome", "market", "specifiers", "name", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MapToDomainKt {
    public static final List<EventListDomainData> mapToDomain(FullEventRelations relations, List<EventData.Event> events, List<EventListDomainData> list, List<LiteCouponDomainModel> list2, Map<Integer, Boolean> marketsWithMain, Map<Integer, ? extends List<Integer>> orderedMarkets, Function5<? super EventListDomainData.Outcome, ? super Boolean, ? super Boolean, ? super Boolean, ? super String, Unit> onClick, boolean z, HashMap<Long, MatchStatus> matchStatuses, Map<Long, MarketDescription> marketDescriptionMap, HashMap<Long, String> outcomeTypes, AppTranslationsManager appTranslationsManager, List<ForecastOutcomesWithEventId> list3, ApplicationLanguageData applicationLanguageData, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(relations, "relations");
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(marketsWithMain, "marketsWithMain");
        Intrinsics.checkNotNullParameter(orderedMarkets, "orderedMarkets");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(matchStatuses, "matchStatuses");
        Intrinsics.checkNotNullParameter(marketDescriptionMap, "marketDescriptionMap");
        Intrinsics.checkNotNullParameter(outcomeTypes, "outcomeTypes");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        List<EventData.Event> list4 = events;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        for (EventData.Event event : list4) {
            arrayList.add(toEvent(event, relations, list, list2, marketsWithMain, orderedMarkets, onClick, z, matchStatuses, marketDescriptionMap, outcomeTypes, appTranslationsManager, list3, applicationLanguageData, resourceProvider));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0457 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x04e1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData toEvent(com.softlabs.bet20.architecture.features.eventlist.data.EventData.Event r47, com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations r48, java.util.List<com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData> r49, java.util.List<com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel> r50, java.util.Map<java.lang.Integer, java.lang.Boolean> r51, java.util.Map<java.lang.Integer, ? extends java.util.List<java.lang.Integer>> r52, kotlin.jvm.functions.Function5<? super com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData.Outcome, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r53, boolean r54, java.util.HashMap<java.lang.Long, com.softlabs.network.model.response.market.MatchStatus> r55, java.util.Map<java.lang.Long, com.softlabs.network.model.response.market.MarketDescription> r56, java.util.HashMap<java.lang.Long, java.lang.String> r57, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager r58, java.util.List<com.softlabs.network.model.response.forecast.forecastActive.ForecastOutcomesWithEventId> r59, com.softlabs.core.data.models.ApplicationLanguageData r60, com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider r61) {
        /*
            Method dump skipped, instructions count: 1624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.domain.map.MapToDomainKt.toEvent(com.softlabs.bet20.architecture.features.eventlist.data.EventData$Event, com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations, java.util.List, java.util.List, java.util.Map, java.util.Map, kotlin.jvm.functions.Function5, boolean, java.util.HashMap, java.util.Map, java.util.HashMap, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager, java.util.List, com.softlabs.core.data.models.ApplicationLanguageData, com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider):com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData");
    }

    public static final List<FullEventMarket> getMarketForForecast(long j, FullEventRelations relations, List<ForecastOutcomesWithEventId> forecastForecastOutcomesEvents) {
        Object obj;
        Object obj2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(relations, "relations");
        Intrinsics.checkNotNullParameter(forecastForecastOutcomesEvents, "forecastForecastOutcomesEvents");
        Iterator<T> it = forecastForecastOutcomesEvents.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            Long idEvent = ((ForecastOutcomesWithEventId) obj2).getIdEvent();
            if (idEvent != null && idEvent.longValue() == j) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        ForecastOutcomesWithEventId forecastOutcomesWithEventId = (ForecastOutcomesWithEventId) obj2;
        if (forecastOutcomesWithEventId != null) {
            List<FullEventMarket> list = relations.getOdds().get(Long.valueOf(j));
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (((FullEventMarket) next).getId() == forecastOutcomesWithEventId.getOutcomesList().get(0).getMarketId()) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        obj = next;
                        break;
                    }
                }
                obj = (FullEventMarket) obj;
            }
            if (obj != null) {
                return CollectionsKt.listOf(obj);
            }
            long marketId = forecastOutcomesWithEventId.getOutcomesList().get(0).getMarketId();
            int id = MarketStatus.ACTIVE.getId();
            List<Outcome> sortedWith = CollectionsKt.sortedWith(forecastOutcomesWithEventId.getOutcomesList(), new Comparator() { // from class: com.softlabs.bet20.architecture.features.eventlist.domain.map.MapToDomainKt$getMarketForForecast$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((Outcome) t).getId()), Long.valueOf(((Outcome) t2).getId()));
                }
            });
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
            for (Outcome outcome : sortedWith) {
                arrayList.add(new FullEventOutcome(outcome.getId(), null, 0, 0, false, null, null, null, OutcomeMode.FORECAST, false, null, 1790, null));
            }
            return CollectionsKt.listOf(new FullEventMarket(marketId, 0, id, null, arrayList, 0, null, 0, null, null, 1002, null));
        }
        return CollectionsKt.emptyList();
    }

    public static final List<FullEventMarket> getMarket(long j, FullEventRelations relations, Map<Integer, Boolean> marketsWithMain, final Map<Integer, ? extends List<Integer>> marketsOrder, final long j2) {
        ArrayList emptyList;
        float f;
        Intrinsics.checkNotNullParameter(relations, "relations");
        Intrinsics.checkNotNullParameter(marketsWithMain, "marketsWithMain");
        Intrinsics.checkNotNullParameter(marketsOrder, "marketsOrder");
        List<FullEventMarket> list = relations.getOdds().get(Long.valueOf(j));
        int i = 1;
        if (list == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual((Object) marketsWithMain.get(Integer.valueOf((int) ((FullEventMarket) obj).getId())), (Object) true)) {
                    arrayList.add(obj);
                }
            }
            emptyList = arrayList;
        }
        List sortedWith = CollectionsKt.sortedWith(emptyList, new Comparator() { // from class: com.softlabs.bet20.architecture.features.eventlist.domain.map.MapToDomainKt$getMarket$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FullEventMarket fullEventMarket = (FullEventMarket) t;
                List list2 = (List) marketsOrder.get(Integer.valueOf((int) j2));
                Integer valueOf = list2 != null ? Integer.valueOf(list2.indexOf(Integer.valueOf((int) fullEventMarket.getId()))) : null;
                if (valueOf != null && valueOf.intValue() == -1) {
                    valueOf = Integer.MAX_VALUE;
                }
                Integer num = valueOf;
                FullEventMarket fullEventMarket2 = (FullEventMarket) t2;
                List list3 = (List) marketsOrder.get(Integer.valueOf((int) j2));
                Integer valueOf2 = list3 != null ? Integer.valueOf(list3.indexOf(Integer.valueOf((int) fullEventMarket2.getId()))) : null;
                if (valueOf2 != null && valueOf2.intValue() == -1) {
                    valueOf2 = Integer.MAX_VALUE;
                }
                return ComparisonsKt.compareValues(num, valueOf2);
            }
        });
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : sortedWith) {
            Long valueOf = Long.valueOf(((FullEventMarket) obj2).getId());
            Object obj3 = linkedHashMap.get(valueOf);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(valueOf, obj3);
            }
            ((List) obj3).add(obj2);
        }
        int i2 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (i2 == 4) {
                break;
            }
            if ((((Collection) entry.getValue()).isEmpty() ^ i) != 0) {
                int i3 = -1;
                float f2 = Float.MAX_VALUE;
                int i4 = 0;
                for (Object obj4 : (Iterable) entry.getValue()) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    FullEventMarket fullEventMarket = (FullEventMarket) obj4;
                    List<FullEventOutcome> outcomes = fullEventMarket.getOutcomes();
                    if (((outcomes == null || outcomes.isEmpty()) ? i : 0) == 0) {
                        if (fullEventMarket.getOutcomes().size() != i) {
                            f = Float.MAX_VALUE;
                            for (FullEventOutcome fullEventOutcome : fullEventMarket.getOutcomes()) {
                                for (FullEventOutcome fullEventOutcome2 : fullEventMarket.getOutcomes()) {
                                    if (!Intrinsics.areEqual(fullEventOutcome.getOdds(), fullEventOutcome2.getOdds()) && fullEventOutcome.getOdds() != null && fullEventOutcome2.getOdds() != null) {
                                        float abs = Math.abs(fullEventOutcome.getOdds().floatValue() - fullEventOutcome2.getOdds().floatValue());
                                        if (abs < f) {
                                            f = abs;
                                        }
                                    }
                                }
                            }
                        } else {
                            f = 0.0f;
                        }
                        if (f < f2) {
                            i3 = i4;
                            f2 = f;
                        }
                    }
                    i4 = i5;
                    i = 1;
                }
                if (i3 >= 0) {
                    arrayList2.add(((List) entry.getValue()).get(i3));
                    i2++;
                }
            }
            i = 1;
        }
        return arrayList2;
    }

    public static final List<EventListDomainData.Market> toDomainMarket(List<FullEventMarket> list, List<EventListDomainData.Market> list2, FullEventRelations relations, List<LiteCouponDomainModel> list3, long j, long j2, long j3, Function5<? super EventListDomainData.Outcome, ? super Boolean, ? super Boolean, ? super Boolean, ? super String, Unit> onClick, boolean z, HashMap<Long, String> outcomeTypes, Map<Long, MarketDescription> marketDescriptionMap, AppTranslationsManager appTranslationsManager, ResourceProvider resourceProvider) {
        int i;
        Object obj;
        Object obj2;
        EventListDomainData.Market market;
        List<FullEventOutcome> subList;
        ArrayList emptyList;
        EventListDomainData.Outcome outcome;
        Iterator it;
        String str;
        ArrayList emptyList2;
        List<EventListDomainData.Outcome> outcomes;
        Object obj3;
        int i2;
        Object obj4;
        int i3;
        String name;
        boolean z2;
        String name2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(relations, "relations");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(outcomeTypes, "outcomeTypes");
        Intrinsics.checkNotNullParameter(marketDescriptionMap, "marketDescriptionMap");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Iterator<T> it2 = relations.getCompetitors().iterator();
        while (true) {
            i = 0;
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((FullEventCompetitor) obj).getId() == j2) {
                z3 = true;
                continue;
            } else {
                z3 = false;
                continue;
            }
            if (z3) {
                break;
            }
        }
        FullEventCompetitor fullEventCompetitor = (FullEventCompetitor) obj;
        String str2 = "";
        String str3 = (fullEventCompetitor == null || (name2 = fullEventCompetitor.getName()) == null) ? "" : name2;
        Iterator<T> it3 = relations.getCompetitors().iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it3.next();
            if (((FullEventCompetitor) obj2).getId() == j3) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        FullEventCompetitor fullEventCompetitor2 = (FullEventCompetitor) obj2;
        String str4 = (fullEventCompetitor2 == null || (name = fullEventCompetitor2.getName()) == null) ? "" : name;
        List<FullEventMarket> list4 = list;
        int i4 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it4 = list4.iterator();
        while (it4.hasNext()) {
            FullEventMarket fullEventMarket = (FullEventMarket) it4.next();
            if (list2 != null) {
                Iterator<T> it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it5.next();
                    if (((EventListDomainData.Market) obj4).getId() == fullEventMarket.getId()) {
                        i3 = 1;
                        continue;
                    } else {
                        i3 = i;
                        continue;
                    }
                    if (i3 != 0) {
                        break;
                    }
                }
                market = (EventListDomainData.Market) obj4;
            } else {
                market = null;
            }
            List<FullEventOutcome> outcomes2 = fullEventMarket.getOutcomes();
            if ((outcomes2 != null ? outcomes2.size() : i) <= 3) {
                subList = fullEventMarket.getOutcomes();
                if (subList == null) {
                    subList = CollectionsKt.emptyList();
                }
            } else {
                List<FullEventOutcome> outcomes3 = fullEventMarket.getOutcomes();
                if (outcomes3 == null) {
                    outcomes3 = CollectionsKt.emptyList();
                }
                subList = outcomes3.subList(i, 3);
            }
            long id = fullEventMarket.getId();
            List<FullEventOutcome> list5 = subList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, i4));
            for (FullEventOutcome fullEventOutcome : list5) {
                if (market == null || (outcomes = market.getOutcomes()) == null) {
                    outcome = null;
                } else {
                    Iterator<T> it6 = outcomes.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            obj3 = null;
                            break;
                        }
                        obj3 = it6.next();
                        if (((EventListDomainData.Outcome) obj3).getId() == fullEventOutcome.getId()) {
                            i2 = 1;
                            continue;
                        } else {
                            i2 = i;
                            continue;
                        }
                        if (i2 != 0) {
                            break;
                        }
                    }
                    outcome = (EventListDomainData.Outcome) obj3;
                }
                long id2 = fullEventMarket.getId();
                long id3 = fullEventOutcome.getId();
                int type = fullEventMarket.getType();
                String specifiers = fullEventMarket.getSpecifiers();
                boolean isPlayer = fullEventOutcome.isPlayer();
                List<FullEventPlayer> players = relations.getPlayers();
                if (players == null) {
                    it = it4;
                    str = str2;
                    emptyList2 = CollectionsKt.emptyList();
                } else {
                    List<FullEventPlayer> list6 = players;
                    it = it4;
                    str = str2;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, i4));
                    for (Iterator it7 = list6.iterator(); it7.hasNext(); it7 = it7) {
                        FullEventPlayer fullEventPlayer = (FullEventPlayer) it7.next();
                        arrayList3.add(new Player(fullEventPlayer.getId(), fullEventPlayer.getName()));
                    }
                    emptyList2 = arrayList3;
                }
                String outcomeNameById$default = MarketNameParserKt.getOutcomeNameById$default(id2, id3, type, specifiers, str3, str4, isPlayer, emptyList2, fullEventOutcome.getPlayerId(), false, true, relations.getVariants(), outcomeTypes, appTranslationsManager, false, null, 33280, null);
                String specifiers2 = fullEventMarket.getSpecifiers();
                if (specifiers2 == null) {
                    specifiers2 = str;
                }
                ArrayList arrayList4 = arrayList2;
                arrayList4.add(toOutcome(fullEventOutcome, outcome, list3, j, fullEventMarket, specifiers2, onClick, outcomeNameById$default, z));
                it4 = it;
                str2 = str;
                arrayList2 = arrayList4;
                arrayList = arrayList;
                i4 = 10;
                i = 0;
            }
            Iterator it8 = it4;
            String str5 = str2;
            int i5 = i4;
            ArrayList arrayList5 = arrayList;
            int i6 = i;
            ArrayList arrayList6 = arrayList2;
            long id4 = fullEventMarket.getId();
            String specifiers3 = fullEventMarket.getSpecifiers();
            List<FullEventPlayer> players2 = relations.getPlayers();
            if (players2 == null) {
                emptyList = CollectionsKt.emptyList();
            } else {
                List<FullEventPlayer> list7 = players2;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, i5));
                for (FullEventPlayer fullEventPlayer2 : list7) {
                    arrayList7.add(new Player(fullEventPlayer2.getId(), fullEventPlayer2.getName()));
                }
                emptyList = arrayList7;
            }
            arrayList5.add(new EventListDomainData.Market(id, arrayList6, fullEventMarket.getStatus(), MarketNameParserKt.getMarketNameById$default(id4, specifiers3, str3, str4, emptyList, marketDescriptionMap, appTranslationsManager, resourceProvider, null, 256, null)));
            it4 = it8;
            str2 = str5;
            arrayList = arrayList5;
            i4 = i5;
            i = i6;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0051 A[EDGE_INSN: B:56:0x0051->B:21:0x0051 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData.Outcome toOutcome(com.softlabs.bet20.architecture.features.fullEvent.data.FullEventOutcome r27, com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData.Outcome r28, java.util.List<com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel> r29, long r30, com.softlabs.bet20.architecture.features.fullEvent.data.FullEventMarket r32, java.lang.String r33, kotlin.jvm.functions.Function5<? super com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData.Outcome, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r34, java.lang.String r35, boolean r36) {
        /*
            r0 = 0
            r1 = 1
            r2 = 0
            if (r29 == 0) goto L54
            r3 = r29
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4e
            java.lang.Object r4 = r3.next()
            r5 = r4
            com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel r5 = (com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel) r5
            long r6 = r5.getEventId()
            int r6 = (r6 > r30 ? 1 : (r6 == r30 ? 0 : -1))
            if (r6 != 0) goto L48
            long r6 = r5.getMarketId()
            long r8 = r32.getId()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L48
            long r6 = r5.getOutcomeId()
            long r8 = r27.getId()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L48
            java.lang.String r5 = r5.getSpecifiers()
            r6 = r33
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L4a
            r5 = r1
            goto L4b
        L48:
            r6 = r33
        L4a:
            r5 = r0
        L4b:
            if (r5 == 0) goto Ld
            goto L51
        L4e:
            r6 = r33
            r4 = r2
        L51:
            com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel r4 = (com.softlabs.bet20.architecture.features.coupon.domain.LiteCouponDomainModel) r4
            goto L57
        L54:
            r6 = r33
            r4 = r2
        L57:
            long r9 = r27.getId()
            java.lang.Float r3 = r27.getOdds()
            r5 = 0
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L74
            int r3 = r27.getActive()
            if (r3 != r1) goto L74
            if (r36 == 0) goto L74
            java.lang.Float r3 = r27.getOdds()
            r12 = r3
            goto L75
        L74:
            r12 = r2
        L75:
            int r14 = r32.getStatus()
            if (r28 == 0) goto L81
            java.lang.Float r3 = r28.getOddsNew()
            r13 = r3
            goto L82
        L81:
            r13 = r2
        L82:
            java.lang.Float r3 = r27.getOdds()
            if (r28 == 0) goto L8d
            java.lang.Float r5 = r28.getOddsNew()
            goto L8e
        L8d:
            r5 = r2
        L8e:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 == 0) goto L9b
            if (r28 == 0) goto La3
            java.lang.Long r2 = r28.getOddsTime()
            goto La3
        L9b:
            long r2 = java.lang.System.nanoTime()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        La3:
            r15 = r2
            int r16 = r27.getActive()
            int r17 = r27.getType()
            long r20 = r32.getId()
            if (r4 == 0) goto Lb5
            r23 = r1
            goto Lb7
        Lb5:
            r23 = r0
        Lb7:
            if (r28 == 0) goto Lbe
            boolean r2 = r28.isBetAnimation()
            goto Lbf
        Lbe:
            r2 = r0
        Lbf:
            if (r2 == 0) goto Lc6
            if (r4 != 0) goto Lc6
            r24 = r1
            goto Lc8
        Lc6:
            r24 = r0
        Lc8:
            com.softlabs.bet20.architecture.features.fullEvent.data.OutcomeMode r26 = r27.getMode()
            com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$Outcome r0 = new com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$Outcome
            r8 = r0
            r11 = r35
            r18 = r30
            r22 = r33
            r25 = r34
            r8.<init>(r9, r11, r12, r13, r14, r15, r16, r17, r18, r20, r22, r23, r24, r25, r26)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.domain.map.MapToDomainKt.toOutcome(com.softlabs.bet20.architecture.features.fullEvent.data.FullEventOutcome, com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$Outcome, java.util.List, long, com.softlabs.bet20.architecture.features.fullEvent.data.FullEventMarket, java.lang.String, kotlin.jvm.functions.Function5, java.lang.String, boolean):com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$Outcome");
    }
}
