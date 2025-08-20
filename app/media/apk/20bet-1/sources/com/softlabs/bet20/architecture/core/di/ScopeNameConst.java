package com.softlabs.bet20.architecture.core.di;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DiScopeConst.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/core/di/ScopeNameConst;", "", "scopeId", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getScopeId", "()Ljava/lang/String;", "BETTORS_TOURNAMENTS_CACHE_SCOPE", "MY_BETS_DATA_CACHE_SCOPE", "PROMOTIONS_DATA_MANAGER", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScopeNameConst {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ScopeNameConst[] $VALUES;
    public static final ScopeNameConst BETTORS_TOURNAMENTS_CACHE_SCOPE = new ScopeNameConst("BETTORS_TOURNAMENTS_CACHE_SCOPE", 0, "moreFragment");
    public static final ScopeNameConst MY_BETS_DATA_CACHE_SCOPE = new ScopeNameConst("MY_BETS_DATA_CACHE_SCOPE", 1, "MyBetsFragment");
    public static final ScopeNameConst PROMOTIONS_DATA_MANAGER = new ScopeNameConst("PROMOTIONS_DATA_MANAGER", 2, "PromotionsFragment");
    private final String scopeId;

    private static final /* synthetic */ ScopeNameConst[] $values() {
        return new ScopeNameConst[]{BETTORS_TOURNAMENTS_CACHE_SCOPE, MY_BETS_DATA_CACHE_SCOPE, PROMOTIONS_DATA_MANAGER};
    }

    public static EnumEntries<ScopeNameConst> getEntries() {
        return $ENTRIES;
    }

    public static ScopeNameConst valueOf(String str) {
        return (ScopeNameConst) Enum.valueOf(ScopeNameConst.class, str);
    }

    public static ScopeNameConst[] values() {
        return (ScopeNameConst[]) $VALUES.clone();
    }

    private ScopeNameConst(String str, int i, String str2) {
        this.scopeId = str2;
    }

    public final String getScopeId() {
        return this.scopeId;
    }

    static {
        ScopeNameConst[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
