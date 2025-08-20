package com.softlabs.core.domain.enums;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RelationTypes.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/softlabs/core/domain/enums/RelationTypes;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ODDS", "LEAGUE", "SPORT_CATEGORIES", "COMPETITORS", "SPORT", "TIPS", "ADDITIONAL_INFO", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RelationTypes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RelationTypes[] $VALUES;
    private final String value;
    public static final RelationTypes ODDS = new RelationTypes("ODDS", 0, FullLeagueRepositoryKt.RELATION_ODDS);
    public static final RelationTypes LEAGUE = new RelationTypes("LEAGUE", 1, "league");
    public static final RelationTypes SPORT_CATEGORIES = new RelationTypes("SPORT_CATEGORIES", 2, "sportCategories");
    public static final RelationTypes COMPETITORS = new RelationTypes("COMPETITORS", 3, "competitors");
    public static final RelationTypes SPORT = new RelationTypes("SPORT", 4, "sport");
    public static final RelationTypes TIPS = new RelationTypes("TIPS", 5, "tips");
    public static final RelationTypes ADDITIONAL_INFO = new RelationTypes("ADDITIONAL_INFO", 6, "additionalInfo");

    private static final /* synthetic */ RelationTypes[] $values() {
        return new RelationTypes[]{ODDS, LEAGUE, SPORT_CATEGORIES, COMPETITORS, SPORT, TIPS, ADDITIONAL_INFO};
    }

    public static EnumEntries<RelationTypes> getEntries() {
        return $ENTRIES;
    }

    public static RelationTypes valueOf(String str) {
        return (RelationTypes) Enum.valueOf(RelationTypes.class, str);
    }

    public static RelationTypes[] values() {
        return (RelationTypes[]) $VALUES.clone();
    }

    private RelationTypes(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        RelationTypes[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
