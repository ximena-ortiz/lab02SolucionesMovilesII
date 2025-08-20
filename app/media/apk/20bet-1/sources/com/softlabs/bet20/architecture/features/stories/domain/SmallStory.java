package com.softlabs.bet20.architecture.features.stories.domain;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StoriesDomainModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory;", "", "data", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory$StaticData;", "(Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory$StaticData;)V", "getData", "()Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory$StaticData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StaticData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmallStory {
    public static final int $stable = 0;
    private final StaticData data;

    public static /* synthetic */ SmallStory copy$default(SmallStory smallStory, StaticData staticData, int i, Object obj) {
        if ((i & 1) != 0) {
            staticData = smallStory.data;
        }
        return smallStory.copy(staticData);
    }

    public final StaticData component1() {
        return this.data;
    }

    public final SmallStory copy(StaticData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new SmallStory(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SmallStory) && Intrinsics.areEqual(this.data, ((SmallStory) obj).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        StaticData staticData = this.data;
        return "SmallStory(data=" + staticData + ")";
    }

    public SmallStory(StaticData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public final StaticData getData() {
        return this.data;
    }

    /* compiled from: StoriesDomainModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory$StaticData;", "", GlobalKt.ARG_TITLE, "", "imageUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getImageUrl", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class StaticData {
        public static final int $stable = 0;
        private final String imageUrl;
        private final String title;

        public static /* synthetic */ StaticData copy$default(StaticData staticData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = staticData.title;
            }
            if ((i & 2) != 0) {
                str2 = staticData.imageUrl;
            }
            return staticData.copy(str, str2);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.imageUrl;
        }

        public final StaticData copy(String title, String imageUrl) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            return new StaticData(title, imageUrl);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof StaticData) {
                StaticData staticData = (StaticData) obj;
                return Intrinsics.areEqual(this.title, staticData.title) && Intrinsics.areEqual(this.imageUrl, staticData.imageUrl);
            }
            return false;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.imageUrl.hashCode();
        }

        public String toString() {
            String str = this.title;
            String str2 = this.imageUrl;
            return "StaticData(title=" + str + ", imageUrl=" + str2 + ")";
        }

        public StaticData(String title, String imageUrl) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            this.title = title;
            this.imageUrl = imageUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }
    }
}
