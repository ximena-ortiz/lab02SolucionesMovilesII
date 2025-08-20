package com.softlabs.database.entities;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: PromoBlockersEntity.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/database/entities/PromoBlockers;", "", "id", "", "isBlockedCasino", "", "isBlockedPromotions", "isBlockedVip", "(JZZZ)V", "getId", "()J", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromoBlockers {
    private final long id;
    private final boolean isBlockedCasino;
    private final boolean isBlockedPromotions;
    private final boolean isBlockedVip;

    public static /* synthetic */ PromoBlockers copy$default(PromoBlockers promoBlockers, long j, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = promoBlockers.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            z = promoBlockers.isBlockedCasino;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            z2 = promoBlockers.isBlockedPromotions;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            z3 = promoBlockers.isBlockedVip;
        }
        return promoBlockers.copy(j2, z4, z5, z3);
    }

    public final long component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.isBlockedCasino;
    }

    public final boolean component3() {
        return this.isBlockedPromotions;
    }

    public final boolean component4() {
        return this.isBlockedVip;
    }

    public final PromoBlockers copy(long j, boolean z, boolean z2, boolean z3) {
        return new PromoBlockers(j, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromoBlockers) {
            PromoBlockers promoBlockers = (PromoBlockers) obj;
            return this.id == promoBlockers.id && this.isBlockedCasino == promoBlockers.isBlockedCasino && this.isBlockedPromotions == promoBlockers.isBlockedPromotions && this.isBlockedVip == promoBlockers.isBlockedVip;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        boolean z = this.isBlockedCasino;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (m + i) * 31;
        boolean z2 = this.isBlockedPromotions;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.isBlockedVip;
        return i4 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public String toString() {
        long j = this.id;
        boolean z = this.isBlockedCasino;
        boolean z2 = this.isBlockedPromotions;
        boolean z3 = this.isBlockedVip;
        return "PromoBlockers(id=" + j + ", isBlockedCasino=" + z + ", isBlockedPromotions=" + z2 + ", isBlockedVip=" + z3 + ")";
    }

    public PromoBlockers(long j, boolean z, boolean z2, boolean z3) {
        this.id = j;
        this.isBlockedCasino = z;
        this.isBlockedPromotions = z2;
        this.isBlockedVip = z3;
    }

    public /* synthetic */ PromoBlockers(long j, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, z, z2, z3);
    }

    public final long getId() {
        return this.id;
    }

    public final boolean isBlockedCasino() {
        return this.isBlockedCasino;
    }

    public final boolean isBlockedPromotions() {
        return this.isBlockedPromotions;
    }

    public final boolean isBlockedVip() {
        return this.isBlockedVip;
    }
}
