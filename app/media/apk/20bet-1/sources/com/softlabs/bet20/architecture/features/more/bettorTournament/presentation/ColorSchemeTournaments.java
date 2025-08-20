package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import com.softlabs.bet20.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TournamentsPresentationModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/ColorSchemeTournaments;", "", "img", "", "id", "(Ljava/lang/String;III)V", "getId", "()I", "getImg", "GOLD", "SILVER", "BRONZE", "DEFAULT", "LOADING", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ColorSchemeTournaments {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ColorSchemeTournaments[] $VALUES;
    private final int id;
    private final int img;
    public static final ColorSchemeTournaments GOLD = new ColorSchemeTournaments("GOLD", 0, R.drawable.ic_gold_rectangle, 1);
    public static final ColorSchemeTournaments SILVER = new ColorSchemeTournaments("SILVER", 1, R.drawable.ic_silver_rectangle, 2);
    public static final ColorSchemeTournaments BRONZE = new ColorSchemeTournaments("BRONZE", 2, R.drawable.ic_bronze_rectangle, 3);
    public static final ColorSchemeTournaments DEFAULT = new ColorSchemeTournaments("DEFAULT", 3, R.drawable.bg_all_screens, 4);
    public static final ColorSchemeTournaments LOADING = new ColorSchemeTournaments("LOADING", 4, R.drawable.bg_loader_holder, 5);

    private static final /* synthetic */ ColorSchemeTournaments[] $values() {
        return new ColorSchemeTournaments[]{GOLD, SILVER, BRONZE, DEFAULT, LOADING};
    }

    public static EnumEntries<ColorSchemeTournaments> getEntries() {
        return $ENTRIES;
    }

    public static ColorSchemeTournaments valueOf(String str) {
        return (ColorSchemeTournaments) Enum.valueOf(ColorSchemeTournaments.class, str);
    }

    public static ColorSchemeTournaments[] values() {
        return (ColorSchemeTournaments[]) $VALUES.clone();
    }

    private ColorSchemeTournaments(String str, int i, int i2, int i3) {
        this.img = i2;
        this.id = i3;
    }

    public final int getImg() {
        return this.img;
    }

    public final int getId() {
        return this.id;
    }

    static {
        ColorSchemeTournaments[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
