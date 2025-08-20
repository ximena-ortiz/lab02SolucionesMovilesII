package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TournamentsPresentationModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/StatusOfTournament;", "", "(Ljava/lang/String;I)V", "IN_GAME", "IN_LEADERBOARDS", "WIN", "LOSE", "LOADING", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StatusOfTournament {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatusOfTournament[] $VALUES;
    public static final StatusOfTournament IN_GAME = new StatusOfTournament("IN_GAME", 0);
    public static final StatusOfTournament IN_LEADERBOARDS = new StatusOfTournament("IN_LEADERBOARDS", 1);
    public static final StatusOfTournament WIN = new StatusOfTournament("WIN", 2);
    public static final StatusOfTournament LOSE = new StatusOfTournament("LOSE", 3);
    public static final StatusOfTournament LOADING = new StatusOfTournament("LOADING", 4);

    private static final /* synthetic */ StatusOfTournament[] $values() {
        return new StatusOfTournament[]{IN_GAME, IN_LEADERBOARDS, WIN, LOSE, LOADING};
    }

    public static EnumEntries<StatusOfTournament> getEntries() {
        return $ENTRIES;
    }

    public static StatusOfTournament valueOf(String str) {
        return (StatusOfTournament) Enum.valueOf(StatusOfTournament.class, str);
    }

    public static StatusOfTournament[] values() {
        return (StatusOfTournament[]) $VALUES.clone();
    }

    private StatusOfTournament(String str, int i) {
    }

    static {
        StatusOfTournament[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
