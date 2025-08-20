package com.softlabs.network.model.response.vipWidget;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VipWidgetResponse.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "Ljava/io/Serializable;", "progress", "", "currentLevel", "Lcom/softlabs/network/model/response/vipWidget/CurrentLevel;", "levels", "", "Lcom/softlabs/network/model/response/vipWidget/Levels;", "(Ljava/lang/Integer;Lcom/softlabs/network/model/response/vipWidget/CurrentLevel;Ljava/util/List;)V", "getCurrentLevel", "()Lcom/softlabs/network/model/response/vipWidget/CurrentLevel;", "getLevels", "()Ljava/util/List;", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Lcom/softlabs/network/model/response/vipWidget/CurrentLevel;Ljava/util/List;)Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "equals", "", "other", "", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipWidgetResponse implements Serializable {
    @SerializedName("currentLevel")
    private final CurrentLevel currentLevel;
    @SerializedName("levels")
    private final List<Levels> levels;
    @SerializedName("progress")
    private final Integer progress;

    public VipWidgetResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VipWidgetResponse copy$default(VipWidgetResponse vipWidgetResponse, Integer num, CurrentLevel currentLevel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = vipWidgetResponse.progress;
        }
        if ((i & 2) != 0) {
            currentLevel = vipWidgetResponse.currentLevel;
        }
        if ((i & 4) != 0) {
            list = vipWidgetResponse.levels;
        }
        return vipWidgetResponse.copy(num, currentLevel, list);
    }

    public final Integer component1() {
        return this.progress;
    }

    public final CurrentLevel component2() {
        return this.currentLevel;
    }

    public final List<Levels> component3() {
        return this.levels;
    }

    public final VipWidgetResponse copy(Integer num, CurrentLevel currentLevel, List<Levels> list) {
        return new VipWidgetResponse(num, currentLevel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VipWidgetResponse) {
            VipWidgetResponse vipWidgetResponse = (VipWidgetResponse) obj;
            return Intrinsics.areEqual(this.progress, vipWidgetResponse.progress) && Intrinsics.areEqual(this.currentLevel, vipWidgetResponse.currentLevel) && Intrinsics.areEqual(this.levels, vipWidgetResponse.levels);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.progress;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        CurrentLevel currentLevel = this.currentLevel;
        int hashCode2 = (hashCode + (currentLevel == null ? 0 : currentLevel.hashCode())) * 31;
        List<Levels> list = this.levels;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.progress;
        CurrentLevel currentLevel = this.currentLevel;
        List<Levels> list = this.levels;
        return "VipWidgetResponse(progress=" + num + ", currentLevel=" + currentLevel + ", levels=" + list + ")";
    }

    public VipWidgetResponse(Integer num, CurrentLevel currentLevel, List<Levels> list) {
        this.progress = num;
        this.currentLevel = currentLevel;
        this.levels = list;
    }

    public /* synthetic */ VipWidgetResponse(Integer num, CurrentLevel currentLevel, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : currentLevel, (i & 4) != 0 ? null : list);
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final CurrentLevel getCurrentLevel() {
        return this.currentLevel;
    }

    public final List<Levels> getLevels() {
        return this.levels;
    }
}
