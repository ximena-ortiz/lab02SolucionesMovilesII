package com.softlabs.bet20.architecture.features.market.marketUtils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketTypeConstants.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b)\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+¨\u0006,"}, d2 = {"Lcom/softlabs/bet20/architecture/features/market/marketUtils/AppSports;", "", "id", "", "(Ljava/lang/String;IJ)V", "getId", "()J", "FOOTBALL", "BASKETBALL", "TENNIS", "HOCKEY", "VOLLEYBAL", "HANDBALL", "SNOOKER", "TABLE_TENNIS", "BADMINTON", "FUTSAL", "WATER_POLO", "BASEBALL", "RUGBY", "AMERICAN_FOOTBAL", "DARTS", "CHESS", "CYCLING", "BEACH_VOLLEYBALL", "AUSSIE_RULES", "BASKET_3_ON_3", "BOWLS", "BOXING", "CRICKET", "BEACH_SOCCER", "KABADDI", "MMA", "SOCCER_MYTH", "SQUASH", "F1", "E_SPORTS", "LOL", "DOTA", "DOTA_UNDERLORDS", "STAR_CRAFT", "COUNTER_STRIKE", "KING_OF_GLORY", "CALL_OF_DUTY", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class AppSports {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppSports[] $VALUES;
    private final long id;
    public static final AppSports FOOTBALL = new AppSports("FOOTBALL", 0, 1);
    public static final AppSports BASKETBALL = new AppSports("BASKETBALL", 1, 2);
    public static final AppSports TENNIS = new AppSports("TENNIS", 2, 3);
    public static final AppSports HOCKEY = new AppSports("HOCKEY", 3, 4);
    public static final AppSports VOLLEYBAL = new AppSports("VOLLEYBAL", 4, 7);
    public static final AppSports HANDBALL = new AppSports("HANDBALL", 5, 10);
    public static final AppSports SNOOKER = new AppSports("SNOOKER", 6, 8);
    public static final AppSports TABLE_TENNIS = new AppSports("TABLE_TENNIS", 7, 15);
    public static final AppSports BADMINTON = new AppSports("BADMINTON", 8, 12);
    public static final AppSports FUTSAL = new AppSports("FUTSAL", 9, 14);
    public static final AppSports WATER_POLO = new AppSports("WATER_POLO", 10, 31);
    public static final AppSports BASEBALL = new AppSports("BASEBALL", 11, 5);
    public static final AppSports RUGBY = new AppSports("RUGBY", 12, 13);
    public static final AppSports AMERICAN_FOOTBAL = new AppSports("AMERICAN_FOOTBAL", 13, 17);
    public static final AppSports DARTS = new AppSports("DARTS", 14, 18);
    public static final AppSports CHESS = new AppSports("CHESS", 15, 27);
    public static final AppSports CYCLING = new AppSports("CYCLING", 16, 37);
    public static final AppSports BEACH_VOLLEYBALL = new AppSports("BEACH_VOLLEYBALL", 17, 16);
    public static final AppSports AUSSIE_RULES = new AppSports("AUSSIE_RULES", 18, 1008);
    public static final AppSports BASKET_3_ON_3 = new AppSports("BASKET_3_ON_3", 19, 1013);
    public static final AppSports BOWLS = new AppSports("BOWLS", 20, 21);
    public static final AppSports BOXING = new AppSports("BOXING", 21, 11);
    public static final AppSports CRICKET = new AppSports("CRICKET", 22, 22);
    public static final AppSports BEACH_SOCCER = new AppSports("BEACH_SOCCER", 23, 40);
    public static final AppSports KABADDI = new AppSports("KABADDI", 24, 98);
    public static final AppSports MMA = new AppSports("MMA", 25, 1122);
    public static final AppSports SOCCER_MYTH = new AppSports("SOCCER_MYTH", 26, 1165);
    public static final AppSports SQUASH = new AppSports("SQUASH", 27, 29);
    public static final AppSports F1 = new AppSports("F1", 28, 6);
    public static final AppSports E_SPORTS = new AppSports("E_SPORTS", 29, 1054);
    public static final AppSports LOL = new AppSports("LOL", 30, 1067);
    public static final AppSports DOTA = new AppSports("DOTA", 31, 1056);
    public static final AppSports DOTA_UNDERLORDS = new AppSports("DOTA_UNDERLORDS", 32, 1057);
    public static final AppSports STAR_CRAFT = new AppSports("STAR_CRAFT", 33, 1080);
    public static final AppSports COUNTER_STRIKE = new AppSports("COUNTER_STRIKE", 34, 1054);
    public static final AppSports KING_OF_GLORY = new AppSports("KING_OF_GLORY", 35, 1066);
    public static final AppSports CALL_OF_DUTY = new AppSports("CALL_OF_DUTY", 36, 1051);

    private static final /* synthetic */ AppSports[] $values() {
        return new AppSports[]{FOOTBALL, BASKETBALL, TENNIS, HOCKEY, VOLLEYBAL, HANDBALL, SNOOKER, TABLE_TENNIS, BADMINTON, FUTSAL, WATER_POLO, BASEBALL, RUGBY, AMERICAN_FOOTBAL, DARTS, CHESS, CYCLING, BEACH_VOLLEYBALL, AUSSIE_RULES, BASKET_3_ON_3, BOWLS, BOXING, CRICKET, BEACH_SOCCER, KABADDI, MMA, SOCCER_MYTH, SQUASH, F1, E_SPORTS, LOL, DOTA, DOTA_UNDERLORDS, STAR_CRAFT, COUNTER_STRIKE, KING_OF_GLORY, CALL_OF_DUTY};
    }

    public static EnumEntries<AppSports> getEntries() {
        return $ENTRIES;
    }

    public static AppSports valueOf(String str) {
        return (AppSports) Enum.valueOf(AppSports.class, str);
    }

    public static AppSports[] values() {
        return (AppSports[]) $VALUES.clone();
    }

    private AppSports(String str, int i, long j) {
        this.id = j;
    }

    public final long getId() {
        return this.id;
    }

    static {
        AppSports[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
