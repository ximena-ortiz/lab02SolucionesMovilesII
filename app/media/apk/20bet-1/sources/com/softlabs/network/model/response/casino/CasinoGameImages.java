package com.softlabs.network.model.response.casino;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoGamesResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoGameImages;", "", "rect", "", "rectX2", "square", "squareX2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRect", "()Ljava/lang/String;", "getRectX2", "getSquare", "getSquareX2", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoGameImages {
    private final String rect;
    @SerializedName("rect_x2")
    private final String rectX2;
    private final String square;
    @SerializedName("square_x2")
    private final String squareX2;

    public static /* synthetic */ CasinoGameImages copy$default(CasinoGameImages casinoGameImages, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = casinoGameImages.rect;
        }
        if ((i & 2) != 0) {
            str2 = casinoGameImages.rectX2;
        }
        if ((i & 4) != 0) {
            str3 = casinoGameImages.square;
        }
        if ((i & 8) != 0) {
            str4 = casinoGameImages.squareX2;
        }
        return casinoGameImages.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.rect;
    }

    public final String component2() {
        return this.rectX2;
    }

    public final String component3() {
        return this.square;
    }

    public final String component4() {
        return this.squareX2;
    }

    public final CasinoGameImages copy(String rect, String rectX2, String square, String squareX2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(rectX2, "rectX2");
        Intrinsics.checkNotNullParameter(square, "square");
        Intrinsics.checkNotNullParameter(squareX2, "squareX2");
        return new CasinoGameImages(rect, rectX2, square, squareX2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoGameImages) {
            CasinoGameImages casinoGameImages = (CasinoGameImages) obj;
            return Intrinsics.areEqual(this.rect, casinoGameImages.rect) && Intrinsics.areEqual(this.rectX2, casinoGameImages.rectX2) && Intrinsics.areEqual(this.square, casinoGameImages.square) && Intrinsics.areEqual(this.squareX2, casinoGameImages.squareX2);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.rect.hashCode() * 31) + this.rectX2.hashCode()) * 31) + this.square.hashCode()) * 31) + this.squareX2.hashCode();
    }

    public String toString() {
        String str = this.rect;
        String str2 = this.rectX2;
        String str3 = this.square;
        String str4 = this.squareX2;
        return "CasinoGameImages(rect=" + str + ", rectX2=" + str2 + ", square=" + str3 + ", squareX2=" + str4 + ")";
    }

    public CasinoGameImages(String rect, String rectX2, String square, String squareX2) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(rectX2, "rectX2");
        Intrinsics.checkNotNullParameter(square, "square");
        Intrinsics.checkNotNullParameter(squareX2, "squareX2");
        this.rect = rect;
        this.rectX2 = rectX2;
        this.square = square;
        this.squareX2 = squareX2;
    }

    public final String getRect() {
        return this.rect;
    }

    public final String getRectX2() {
        return this.rectX2;
    }

    public final String getSquare() {
        return this.square;
    }

    public final String getSquareX2() {
        return this.squareX2;
    }
}
