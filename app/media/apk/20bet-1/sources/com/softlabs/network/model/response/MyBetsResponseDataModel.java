package com.softlabs.network.model.response;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/network/model/response/MyBetsResponseDataModel;", "", "total", "", "bets", "Lcom/softlabs/network/model/response/MyBetsDataModel;", "(ILcom/softlabs/network/model/response/MyBetsDataModel;)V", "getBets", "()Lcom/softlabs/network/model/response/MyBetsDataModel;", "getTotal", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsResponseDataModel {
    private final MyBetsDataModel bets;
    private final int total;

    public MyBetsResponseDataModel() {
        this(0, null, 3, null);
    }

    public static /* synthetic */ MyBetsResponseDataModel copy$default(MyBetsResponseDataModel myBetsResponseDataModel, int i, MyBetsDataModel myBetsDataModel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = myBetsResponseDataModel.total;
        }
        if ((i2 & 2) != 0) {
            myBetsDataModel = myBetsResponseDataModel.bets;
        }
        return myBetsResponseDataModel.copy(i, myBetsDataModel);
    }

    public final int component1() {
        return this.total;
    }

    public final MyBetsDataModel component2() {
        return this.bets;
    }

    public final MyBetsResponseDataModel copy(int i, MyBetsDataModel myBetsDataModel) {
        return new MyBetsResponseDataModel(i, myBetsDataModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetsResponseDataModel) {
            MyBetsResponseDataModel myBetsResponseDataModel = (MyBetsResponseDataModel) obj;
            return this.total == myBetsResponseDataModel.total && Intrinsics.areEqual(this.bets, myBetsResponseDataModel.bets);
        }
        return false;
    }

    public int hashCode() {
        int i = this.total * 31;
        MyBetsDataModel myBetsDataModel = this.bets;
        return i + (myBetsDataModel == null ? 0 : myBetsDataModel.hashCode());
    }

    public String toString() {
        int i = this.total;
        MyBetsDataModel myBetsDataModel = this.bets;
        return "MyBetsResponseDataModel(total=" + i + ", bets=" + myBetsDataModel + ")";
    }

    public MyBetsResponseDataModel(int i, MyBetsDataModel myBetsDataModel) {
        this.total = i;
        this.bets = myBetsDataModel;
    }

    public /* synthetic */ MyBetsResponseDataModel(int i, MyBetsDataModel myBetsDataModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : myBetsDataModel);
    }

    public final int getTotal() {
        return this.total;
    }

    public final MyBetsDataModel getBets() {
        return this.bets;
    }
}
