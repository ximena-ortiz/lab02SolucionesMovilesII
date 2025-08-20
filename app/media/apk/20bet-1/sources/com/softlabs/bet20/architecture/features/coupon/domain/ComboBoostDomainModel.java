package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.Calendar;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDomainModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\nj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005`\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J%\u00101\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\nj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005`\u000bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\u008d\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032$\b\u0002\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\nj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005`\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0003HÖ\u0001J\t\u0010:\u001a\u00020;HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0011\u0010!\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0016R-\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\nj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005`\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\u0016R\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b)\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0016¨\u0006<"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/ComboBoostDomainModel;", "", "id", "", "maxOdd", "", "maxSelections", "minOdd", "minSelections", FullLeagueRepositoryKt.RELATION_ODDS, "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "dateFrom", "Ljava/util/Calendar;", "dateTill", "odd", "qualifiedEventsCount", "(IFIFILjava/util/LinkedHashMap;Ljava/util/Calendar;Ljava/util/Calendar;FI)V", "getDateFrom", "()Ljava/util/Calendar;", "getDateTill", "getId", "()I", "getMaxOdd", "()F", "getMaxSelections", "getMinOdd", "getMinSelections", "getOdd", "oddPosition", "getOddPosition$annotations", "()V", "getOddPosition", "oddPositionProgress", "getOddPositionProgress", "getOdds", "()Ljava/util/LinkedHashMap;", "oddsCount", "getOddsCount$annotations", "getOddsCount", "oddsCountProgress", "getOddsCountProgress", "getQualifiedEventsCount", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ComboBoostDomainModel {
    public static final int $stable = 8;
    private final Calendar dateFrom;
    private final Calendar dateTill;
    private final int id;
    private final float maxOdd;
    private final int maxSelections;
    private final float minOdd;
    private final int minSelections;
    private final float odd;
    private final LinkedHashMap<Integer, Float> odds;
    private final int qualifiedEventsCount;

    @Deprecated(message = "for old progress", replaceWith = @ReplaceWith(expression = "oddPositionProgress", imports = {}))
    public static /* synthetic */ void getOddPosition$annotations() {
    }

    @Deprecated(message = "for old progress", replaceWith = @ReplaceWith(expression = "oddsCountProgress", imports = {}))
    public static /* synthetic */ void getOddsCount$annotations() {
    }

    public final int component1() {
        return this.id;
    }

    public final int component10() {
        return this.qualifiedEventsCount;
    }

    public final float component2() {
        return this.maxOdd;
    }

    public final int component3() {
        return this.maxSelections;
    }

    public final float component4() {
        return this.minOdd;
    }

    public final int component5() {
        return this.minSelections;
    }

    public final LinkedHashMap<Integer, Float> component6() {
        return this.odds;
    }

    public final Calendar component7() {
        return this.dateFrom;
    }

    public final Calendar component8() {
        return this.dateTill;
    }

    public final float component9() {
        return this.odd;
    }

    public final ComboBoostDomainModel copy(int i, float f, int i2, float f2, int i3, LinkedHashMap<Integer, Float> odds, Calendar calendar, Calendar calendar2, float f3, int i4) {
        Intrinsics.checkNotNullParameter(odds, "odds");
        return new ComboBoostDomainModel(i, f, i2, f2, i3, odds, calendar, calendar2, f3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ComboBoostDomainModel) {
            ComboBoostDomainModel comboBoostDomainModel = (ComboBoostDomainModel) obj;
            return this.id == comboBoostDomainModel.id && Float.compare(this.maxOdd, comboBoostDomainModel.maxOdd) == 0 && this.maxSelections == comboBoostDomainModel.maxSelections && Float.compare(this.minOdd, comboBoostDomainModel.minOdd) == 0 && this.minSelections == comboBoostDomainModel.minSelections && Intrinsics.areEqual(this.odds, comboBoostDomainModel.odds) && Intrinsics.areEqual(this.dateFrom, comboBoostDomainModel.dateFrom) && Intrinsics.areEqual(this.dateTill, comboBoostDomainModel.dateTill) && Float.compare(this.odd, comboBoostDomainModel.odd) == 0 && this.qualifiedEventsCount == comboBoostDomainModel.qualifiedEventsCount;
        }
        return false;
    }

    public int hashCode() {
        int floatToIntBits = ((((((((((this.id * 31) + Float.floatToIntBits(this.maxOdd)) * 31) + this.maxSelections) * 31) + Float.floatToIntBits(this.minOdd)) * 31) + this.minSelections) * 31) + this.odds.hashCode()) * 31;
        Calendar calendar = this.dateFrom;
        int hashCode = (floatToIntBits + (calendar == null ? 0 : calendar.hashCode())) * 31;
        Calendar calendar2 = this.dateTill;
        return ((((hashCode + (calendar2 != null ? calendar2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.odd)) * 31) + this.qualifiedEventsCount;
    }

    public String toString() {
        int i = this.id;
        float f = this.maxOdd;
        int i2 = this.maxSelections;
        float f2 = this.minOdd;
        int i3 = this.minSelections;
        LinkedHashMap<Integer, Float> linkedHashMap = this.odds;
        Calendar calendar = this.dateFrom;
        Calendar calendar2 = this.dateTill;
        float f3 = this.odd;
        int i4 = this.qualifiedEventsCount;
        return "ComboBoostDomainModel(id=" + i + ", maxOdd=" + f + ", maxSelections=" + i2 + ", minOdd=" + f2 + ", minSelections=" + i3 + ", odds=" + linkedHashMap + ", dateFrom=" + calendar + ", dateTill=" + calendar2 + ", odd=" + f3 + ", qualifiedEventsCount=" + i4 + ")";
    }

    public ComboBoostDomainModel(int i, float f, int i2, float f2, int i3, LinkedHashMap<Integer, Float> odds, Calendar calendar, Calendar calendar2, float f3, int i4) {
        Intrinsics.checkNotNullParameter(odds, "odds");
        this.id = i;
        this.maxOdd = f;
        this.maxSelections = i2;
        this.minOdd = f2;
        this.minSelections = i3;
        this.odds = odds;
        this.dateFrom = calendar;
        this.dateTill = calendar2;
        this.odd = f3;
        this.qualifiedEventsCount = i4;
    }

    public final int getId() {
        return this.id;
    }

    public final float getMaxOdd() {
        return this.maxOdd;
    }

    public final int getMaxSelections() {
        return this.maxSelections;
    }

    public final float getMinOdd() {
        return this.minOdd;
    }

    public final int getMinSelections() {
        return this.minSelections;
    }

    public final LinkedHashMap<Integer, Float> getOdds() {
        return this.odds;
    }

    public final Calendar getDateFrom() {
        return this.dateFrom;
    }

    public final Calendar getDateTill() {
        return this.dateTill;
    }

    public final float getOdd() {
        return this.odd;
    }

    public final int getQualifiedEventsCount() {
        return this.qualifiedEventsCount;
    }

    public final int getOddPositionProgress() {
        return this.qualifiedEventsCount;
    }

    public final int getOddsCountProgress() {
        return (this.odds.size() + this.minSelections) - 1;
    }

    public final int getOddPosition() {
        return (this.qualifiedEventsCount - this.minSelections) + 1;
    }

    public final int getOddsCount() {
        return this.odds.size();
    }
}
