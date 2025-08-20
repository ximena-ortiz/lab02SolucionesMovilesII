package com.softlabs.bet20.architecture.features.market.marketUtils;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
/* compiled from: MarketTypeConstants.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002\"\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0003\u0010\u0004\"\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0007\u0010\u0004\"\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\t\u0010\u0004\"\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u000b\u0010\u0004\"\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\r\u0010\u0004¨\u0006\u0011"}, d2 = {"mainHandicapMarkets", "", "", "getMainHandicapMarkets", "()[Ljava/lang/Long;", "[Ljava/lang/Long;", "mainTotalMarkets", "getMainTotalMarkets", "outcomeColumnSpan2", "getOutcomeColumnSpan2", "outcomeColumnSpan3", "getOutcomeColumnSpan3", "pointMarkets", "getPointMarkets", "mappedBySport", "Lcom/softlabs/bet20/architecture/features/market/marketUtils/MarketGroup;", GlobalKt.ARG_SPORT_ID, "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketTypeConstantsKt {
    private static final Long[] outcomeColumnSpan2 = {557L, 289L, 6L, 68L, 143L, 148L, 178L, 197L, 247L, 290L, 376L, 393L, 410L, 424L, 439L, 509L, 522L, 611L, 622L, 624L, 642L, 646L, 679L, 718L, 757L, 814L, 820L, 855L, 954L, 1090L, 1091L};
    private static final Long[] outcomeColumnSpan3 = {621L, 910L, 921L, 545L};
    private static final Long[] mainHandicapMarkets = {557L, 893L, 1060L};
    private static final Long[] mainTotalMarkets = {289L, 884L};
    private static final Long[] pointMarkets = {Long.valueOf(BetRadarFactorTypes.POINT_HANDICAP.getId()), Long.valueOf(BetRadarFactorTypes.TOTAL_POINTS.getId()), Long.valueOf(BetRadarFactorTypes.TOTAL_GAMES.getId()), Long.valueOf(BetRadarFactorTypes.GAME_HANDICAP.getId()), Long.valueOf(BetRadarFactorTypes.TOTAL_SETS.getId())};

    public static final MarketGroup mappedBySport(long j) {
        if (j == AppSports.FOOTBALL.getId()) {
            return MarketGroup.FOOTBAL_MARKETS;
        }
        if (j == AppSports.TENNIS.getId()) {
            return MarketGroup.TENNIS_MARKETS;
        }
        if (j == AppSports.BASKETBALL.getId()) {
            return MarketGroup.BASKETBALL;
        }
        if (j == AppSports.AMERICAN_FOOTBAL.getId()) {
            return MarketGroup.AMERICAN_FOOTBALL;
        }
        if (j == AppSports.HOCKEY.getId()) {
            return MarketGroup.FIELD_HOCKEY;
        }
        if (j == AppSports.TABLE_TENNIS.getId()) {
            return MarketGroup.TABLE_TENNIS;
        }
        if (j == AppSports.BASEBALL.getId()) {
            return MarketGroup.BASE_BALL;
        }
        if (j == AppSports.BEACH_VOLLEYBALL.getId()) {
            return MarketGroup.BEACH_VOLLEYBALL;
        }
        if (j == AppSports.AUSSIE_RULES.getId()) {
            return MarketGroup.AUSI_RULLES;
        }
        if (j == AppSports.RUGBY.getId()) {
            return MarketGroup.RUGBY;
        }
        if (j == AppSports.VOLLEYBAL.getId()) {
            return MarketGroup.VOLLEYBALL;
        }
        if (j == AppSports.BADMINTON.getId()) {
            return MarketGroup.BADMINTON;
        }
        if (j == AppSports.BASKET_3_ON_3.getId()) {
            return MarketGroup.BASKET_3_ON_3;
        }
        if (j == AppSports.BOWLS.getId()) {
            return MarketGroup.BOWLS;
        }
        if (j == AppSports.BOXING.getId()) {
            return MarketGroup.BOXING;
        }
        if (j == AppSports.CRICKET.getId()) {
            return MarketGroup.CRICKET;
        }
        if (j == AppSports.COUNTER_STRIKE.getId()) {
            return MarketGroup.CS;
        }
        if (j == AppSports.DARTS.getId()) {
            return MarketGroup.DARTS;
        }
        if (j != AppSports.DOTA.getId() && j != AppSports.DOTA_UNDERLORDS.getId()) {
            return j == AppSports.LOL.getId() ? MarketGroup.LOL : j == AppSports.BEACH_SOCCER.getId() ? MarketGroup.BEACH_SOCCER : j == AppSports.STAR_CRAFT.getId() ? MarketGroup.SC : j == AppSports.FUTSAL.getId() ? MarketGroup.FUTSAL : j == AppSports.HANDBALL.getId() ? MarketGroup.HANDBALL : j == AppSports.KABADDI.getId() ? MarketGroup.KABADDI : j == AppSports.MMA.getId() ? MarketGroup.MMA : j == AppSports.SNOOKER.getId() ? MarketGroup.SNOOKER : j == AppSports.SOCCER_MYTH.getId() ? MarketGroup.SOCCKE_MYTH : j == AppSports.SQUASH.getId() ? MarketGroup.SQUASH : j == AppSports.CALL_OF_DUTY.getId() ? MarketGroup.DOTA : MarketGroup.FOOTBAL_MARKETS;
        }
        return MarketGroup.DOTA;
    }

    public static final Long[] getOutcomeColumnSpan2() {
        return outcomeColumnSpan2;
    }

    public static final Long[] getOutcomeColumnSpan3() {
        return outcomeColumnSpan3;
    }

    public static final Long[] getMainHandicapMarkets() {
        return mainHandicapMarkets;
    }

    public static final Long[] getMainTotalMarkets() {
        return mainTotalMarkets;
    }

    public static final Long[] getPointMarkets() {
        return pointMarkets;
    }
}
