package com.softlabs.bet20.architecture.core.common.eventlist.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData;
import com.softlabs.bet20.architecture.features.fullEvent.data.OutcomeMode;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.core.utils.FormatterUtilsKt;
import com.softlabs.network.model.response.events.EventStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000b\u001aB\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016\u001aU\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\t\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010!\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"STATISTIC_IS_ON", "", "calculateIsUp", "", "outcome", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Outcome;", "(Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Outcome;)Ljava/lang/Boolean;", "mapOutcomeStatus", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus;", "isOnlyForecastItems", "isUp", "(ZLcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Outcome;Ljava/lang/Boolean;)Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$Outcome$OutcomeStatus;", "mapOutcomes", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData$OutcomeGroup;", "markets", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData$Market;", "isTop", "isLiveTop", "screenName", "", "oddFormat", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "mapToPresentation", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData;", "previousLeagueId", "", "onClick", "Lkotlin/Function0;", "", AppLanguageManagerKt.ARG_APPLICATION_LANGUAGE_DATA, "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "(Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData;ZLjava/lang/Long;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/softlabs/core/data/models/ApplicationLanguageData;ZLcom/softlabs/core/domain/enums/OddsFormatType;)Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MapToPresentationKt {
    private static final int STATISTIC_IS_ON = 1;

    /* compiled from: MapToPresentation.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EventStatus.values().length];
            try {
                iArr[EventStatus.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventStatus.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EventStatus.ONLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EventStatus.DEAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EventStatus.ENDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EventStatus.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EventStatus.LINE_ONLINE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EventStatus.CANCELLED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ EventListPresentationData mapToPresentation$default(EventListDomainData eventListDomainData, boolean z, Long l, String str, Function0 function0, ApplicationLanguageData applicationLanguageData, boolean z2, OddsFormatType oddsFormatType, int i, Object obj) {
        return mapToPresentation(eventListDomainData, z, l, str, (i & 8) != 0 ? null : function0, applicationLanguageData, (i & 32) != 0 ? false : z2, oddsFormatType);
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData mapToPresentation(com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData r28, boolean r29, java.lang.Long r30, java.lang.String r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, com.softlabs.core.data.models.ApplicationLanguageData r33, boolean r34, com.softlabs.core.domain.enums.OddsFormatType r35) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.common.eventlist.presentation.MapToPresentationKt.mapToPresentation(com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData, boolean, java.lang.Long, java.lang.String, kotlin.jvm.functions.Function0, com.softlabs.core.data.models.ApplicationLanguageData, boolean, com.softlabs.core.domain.enums.OddsFormatType):com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListPresentationData");
    }

    public static final List<EventListPresentationData.OutcomeGroup> mapOutcomes(List<EventListDomainData.Market> markets, final boolean z, final boolean z2, final String screenName, boolean z3, OddsFormatType oddsFormatType) {
        EventListPresentationData.Outcome.Odds odds;
        Iterator it;
        EventListPresentationData.Outcome.OutcomeClick outcomeClick;
        OddsFormatType oddFormat = oddsFormatType;
        Intrinsics.checkNotNullParameter(markets, "markets");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(oddFormat, "oddFormat");
        List<EventListDomainData.Market> list = markets;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            EventListDomainData.Market market = (EventListDomainData.Market) it2.next();
            String name = market.getName();
            int status = market.getStatus();
            List<EventListDomainData.Outcome> outcomes = market.getOutcomes();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(outcomes, i));
            for (final EventListDomainData.Outcome outcome : outcomes) {
                Boolean calculateIsUp = calculateIsUp(outcome);
                EventListPresentationData.Outcome.OutcomeStatus mapOutcomeStatus = mapOutcomeStatus(z3, outcome, calculateIsUp);
                String outcomeName = outcome.getOutcomeName();
                if (outcome.getOddsNew() != null) {
                    odds = new EventListPresentationData.Outcome.Odds(FormatterUtilsKt.oddsToString(outcome.getOddsNew(), oddFormat), calculateIsUp);
                } else {
                    odds = new EventListPresentationData.Outcome.Odds("--", null);
                }
                if (mapOutcomeStatus.getStatus() != EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeSuspended) {
                    it = it2;
                    outcomeClick = new EventListPresentationData.Outcome.OutcomeClick(mapOutcomeStatus.isSelected(), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.common.eventlist.presentation.MapToPresentationKt$mapOutcomes$1$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke  reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Function5<EventListDomainData.Outcome, Boolean, Boolean, Boolean, String, Unit> onClick = EventListDomainData.Outcome.this.getOnClick();
                            EventListDomainData.Outcome outcome2 = EventListDomainData.Outcome.this;
                            onClick.invoke(outcome2, Boolean.valueOf(outcome2.isSelected()), Boolean.valueOf(z), Boolean.valueOf(z2), screenName);
                        }
                    });
                } else {
                    it = it2;
                    outcomeClick = null;
                }
                arrayList2.add(new EventListPresentationData.Outcome(mapOutcomeStatus, outcomeName, odds, outcomeClick, outcome.getMode()));
                oddFormat = oddsFormatType;
                it2 = it;
            }
            arrayList.add(new EventListPresentationData.OutcomeGroup(arrayList2, name, status));
            oddFormat = oddsFormatType;
            it2 = it2;
            i = 10;
        }
        return arrayList;
    }

    public static final Boolean calculateIsUp(EventListDomainData.Outcome outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (outcome.getOddsNew() == null || outcome.getOddsOld() == null || outcome.isSelected()) {
            return null;
        }
        if (outcome.getOddsNew().floatValue() - outcome.getOddsOld().floatValue() > 0.001d) {
            return true;
        }
        return ((double) (outcome.getOddsNew().floatValue() - outcome.getOddsOld().floatValue())) < -0.001d ? false : null;
    }

    public static final EventListPresentationData.Outcome.OutcomeStatus mapOutcomeStatus(boolean z, EventListDomainData.Outcome outcome, Boolean bool) {
        EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus enumC0107OutcomeStatus;
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        boolean isSelected = outcome.isSelected();
        if (outcome.getMode() == OutcomeMode.FORECAST || z) {
            enumC0107OutcomeStatus = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.Forecast;
        } else if (outcome.getOddsNew() == null) {
            enumC0107OutcomeStatus = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeNull;
        } else if (outcome.isBetAnimation()) {
            enumC0107OutcomeStatus = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeBetAnimated;
        } else if (outcome.isSelected()) {
            enumC0107OutcomeStatus = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeSimple;
        } else if (bool != null && outcome.getOddsTime() != null) {
            float nanoTime = ((float) (System.nanoTime() - outcome.getOddsTime().longValue())) / 1000000000;
            if (0.0f < nanoTime && nanoTime < 2.0f) {
                EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus enumC0107OutcomeStatus2 = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeOddAnimation;
            } else {
                EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus enumC0107OutcomeStatus3 = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeSimple;
            }
            enumC0107OutcomeStatus = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeOddAnimation;
        } else {
            enumC0107OutcomeStatus = EventListPresentationData.Outcome.OutcomeStatus.EnumC0107OutcomeStatus.OutcomeSimple;
        }
        return new EventListPresentationData.Outcome.OutcomeStatus(enumC0107OutcomeStatus, isSelected);
    }
}
