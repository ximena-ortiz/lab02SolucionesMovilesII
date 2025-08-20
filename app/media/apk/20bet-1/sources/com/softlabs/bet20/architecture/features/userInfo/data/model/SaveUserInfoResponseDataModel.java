package com.softlabs.bet20.architecture.features.userInfo.data.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SaveUserInfoResponseDataModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0017\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\t\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/model/SaveUserInfoResponseDataModel;", "", "data", "", "", "(Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveUserInfoResponseDataModel {
    public static final int $stable = 8;
    private final Map<String, String> data;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SaveUserInfoResponseDataModel copy$default(SaveUserInfoResponseDataModel saveUserInfoResponseDataModel, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = saveUserInfoResponseDataModel.data;
        }
        return saveUserInfoResponseDataModel.copy(map);
    }

    public final Map<String, String> component1() {
        return this.data;
    }

    public final SaveUserInfoResponseDataModel copy(Map<String, String> map) {
        return new SaveUserInfoResponseDataModel(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SaveUserInfoResponseDataModel) && Intrinsics.areEqual(this.data, ((SaveUserInfoResponseDataModel) obj).data);
    }

    public int hashCode() {
        Map<String, String> map = this.data;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        Map<String, String> map = this.data;
        return "SaveUserInfoResponseDataModel(data=" + map + ")";
    }

    public SaveUserInfoResponseDataModel(Map<String, String> map) {
        this.data = map;
    }

    public final Map<String, String> getData() {
        return this.data;
    }
}
