package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/Tip;", "", "tipText", "", "isVisible", "", "(Ljava/lang/String;Z)V", "()Z", "getTipText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Tip {
    public static final int $stable = 0;
    private final boolean isVisible;
    private final String tipText;

    public static /* synthetic */ Tip copy$default(Tip tip, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tip.tipText;
        }
        if ((i & 2) != 0) {
            z = tip.isVisible;
        }
        return tip.copy(str, z);
    }

    public final String component1() {
        return this.tipText;
    }

    public final boolean component2() {
        return this.isVisible;
    }

    public final Tip copy(String str, boolean z) {
        return new Tip(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Tip) {
            Tip tip = (Tip) obj;
            return Intrinsics.areEqual(this.tipText, tip.tipText) && this.isVisible == tip.isVisible;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.tipText;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.isVisible;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        String str = this.tipText;
        boolean z = this.isVisible;
        return "Tip(tipText=" + str + ", isVisible=" + z + ")";
    }

    public Tip(String str, boolean z) {
        this.tipText = str;
        this.isVisible = z;
    }

    public final String getTipText() {
        return this.tipText;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }
}
