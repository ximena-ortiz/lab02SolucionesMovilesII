package com.softlabs.bet20.architecture.features.stories.domain;

import com.softlabs.network.model.response.stories.StoriesDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: StoriesDomainModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStoryList;", "", "smallStories", "", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStory;", "stories", "Lcom/softlabs/network/model/response/stories/StoriesDataModel$Story;", "(Ljava/util/List;Ljava/util/List;)V", "getSmallStories", "()Ljava/util/List;", "getStories", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmallStoryList {
    public static final int $stable = 8;
    private final List<SmallStory> smallStories;
    private final List<StoriesDataModel.Story> stories;

    public SmallStoryList() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmallStoryList copy$default(SmallStoryList smallStoryList, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = smallStoryList.smallStories;
        }
        if ((i & 2) != 0) {
            list2 = smallStoryList.stories;
        }
        return smallStoryList.copy(list, list2);
    }

    public final List<SmallStory> component1() {
        return this.smallStories;
    }

    public final List<StoriesDataModel.Story> component2() {
        return this.stories;
    }

    public final SmallStoryList copy(List<SmallStory> smallStories, List<StoriesDataModel.Story> list) {
        Intrinsics.checkNotNullParameter(smallStories, "smallStories");
        return new SmallStoryList(smallStories, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SmallStoryList) {
            SmallStoryList smallStoryList = (SmallStoryList) obj;
            return Intrinsics.areEqual(this.smallStories, smallStoryList.smallStories) && Intrinsics.areEqual(this.stories, smallStoryList.stories);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.smallStories.hashCode() * 31;
        List<StoriesDataModel.Story> list = this.stories;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        List<SmallStory> list = this.smallStories;
        List<StoriesDataModel.Story> list2 = this.stories;
        return "SmallStoryList(smallStories=" + list + ", stories=" + list2 + ")";
    }

    public SmallStoryList(List<SmallStory> smallStories, List<StoriesDataModel.Story> list) {
        Intrinsics.checkNotNullParameter(smallStories, "smallStories");
        this.smallStories = smallStories;
        this.stories = list;
    }

    public /* synthetic */ SmallStoryList(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.listOf((Object[]) new Void[]{null, null, null, null, null, null}) : list, (i & 2) != 0 ? null : list2);
    }

    public final List<SmallStory> getSmallStories() {
        return this.smallStories;
    }

    public final List<StoriesDataModel.Story> getStories() {
        return this.stories;
    }
}
