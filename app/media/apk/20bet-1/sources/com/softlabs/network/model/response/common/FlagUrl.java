package com.softlabs.network.model.response.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Country.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/common/FlagUrl;", "", "square", "", "rectangle", "(Ljava/lang/String;Ljava/lang/String;)V", "getRectangle", "()Ljava/lang/String;", "getSquare", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FlagUrl {
    private final String rectangle;
    private final String square;

    public static /* synthetic */ FlagUrl copy$default(FlagUrl flagUrl, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = flagUrl.square;
        }
        if ((i & 2) != 0) {
            str2 = flagUrl.rectangle;
        }
        return flagUrl.copy(str, str2);
    }

    public final String component1() {
        return this.square;
    }

    public final String component2() {
        return this.rectangle;
    }

    public final FlagUrl copy(String square, String rectangle) {
        Intrinsics.checkNotNullParameter(square, "square");
        Intrinsics.checkNotNullParameter(rectangle, "rectangle");
        return new FlagUrl(square, rectangle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlagUrl) {
            FlagUrl flagUrl = (FlagUrl) obj;
            return Intrinsics.areEqual(this.square, flagUrl.square) && Intrinsics.areEqual(this.rectangle, flagUrl.rectangle);
        }
        return false;
    }

    public int hashCode() {
        return (this.square.hashCode() * 31) + this.rectangle.hashCode();
    }

    public String toString() {
        String str = this.square;
        String str2 = this.rectangle;
        return "FlagUrl(square=" + str + ", rectangle=" + str2 + ")";
    }

    public FlagUrl(String square, String rectangle) {
        Intrinsics.checkNotNullParameter(square, "square");
        Intrinsics.checkNotNullParameter(rectangle, "rectangle");
        this.square = square;
        this.rectangle = rectangle;
    }

    public final String getSquare() {
        return this.square;
    }

    public final String getRectangle() {
        return this.rectangle;
    }
}
