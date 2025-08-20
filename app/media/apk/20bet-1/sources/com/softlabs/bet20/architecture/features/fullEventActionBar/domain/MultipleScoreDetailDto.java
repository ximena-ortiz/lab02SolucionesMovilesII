package com.softlabs.bet20.architecture.features.fullEventActionBar.domain;

import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.ScoreDetailPresentationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/domain/MultipleScoreDetailDto;", "", "()V", "scoreDetailDTOMain", "", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ScoreDetailPresentationModel$ScoreDetailDTO;", "scoreDetailDTOSub", "(Ljava/util/List;Ljava/util/List;)V", "getScoreDetailDTOMain", "()Ljava/util/List;", "getScoreDetailDTOSub", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class MultipleScoreDetailDto {
    private final List<ScoreDetailPresentationModel.ScoreDetailDTO> scoreDetailDTOMain;
    private final List<ScoreDetailPresentationModel.ScoreDetailDTO> scoreDetailDTOSub;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultipleScoreDetailDto copy$default(MultipleScoreDetailDto multipleScoreDetailDto, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = multipleScoreDetailDto.scoreDetailDTOMain;
        }
        if ((i & 2) != 0) {
            list2 = multipleScoreDetailDto.scoreDetailDTOSub;
        }
        return multipleScoreDetailDto.copy(list, list2);
    }

    public final List<ScoreDetailPresentationModel.ScoreDetailDTO> component1() {
        return this.scoreDetailDTOMain;
    }

    public final List<ScoreDetailPresentationModel.ScoreDetailDTO> component2() {
        return this.scoreDetailDTOSub;
    }

    public final MultipleScoreDetailDto copy(List<ScoreDetailPresentationModel.ScoreDetailDTO> scoreDetailDTOMain, List<ScoreDetailPresentationModel.ScoreDetailDTO> scoreDetailDTOSub) {
        Intrinsics.checkNotNullParameter(scoreDetailDTOMain, "scoreDetailDTOMain");
        Intrinsics.checkNotNullParameter(scoreDetailDTOSub, "scoreDetailDTOSub");
        return new MultipleScoreDetailDto(scoreDetailDTOMain, scoreDetailDTOSub);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MultipleScoreDetailDto) {
            MultipleScoreDetailDto multipleScoreDetailDto = (MultipleScoreDetailDto) obj;
            return Intrinsics.areEqual(this.scoreDetailDTOMain, multipleScoreDetailDto.scoreDetailDTOMain) && Intrinsics.areEqual(this.scoreDetailDTOSub, multipleScoreDetailDto.scoreDetailDTOSub);
        }
        return false;
    }

    public int hashCode() {
        return (this.scoreDetailDTOMain.hashCode() * 31) + this.scoreDetailDTOSub.hashCode();
    }

    public String toString() {
        List<ScoreDetailPresentationModel.ScoreDetailDTO> list = this.scoreDetailDTOMain;
        List<ScoreDetailPresentationModel.ScoreDetailDTO> list2 = this.scoreDetailDTOSub;
        return "MultipleScoreDetailDto(scoreDetailDTOMain=" + list + ", scoreDetailDTOSub=" + list2 + ")";
    }

    public MultipleScoreDetailDto(List<ScoreDetailPresentationModel.ScoreDetailDTO> scoreDetailDTOMain, List<ScoreDetailPresentationModel.ScoreDetailDTO> scoreDetailDTOSub) {
        Intrinsics.checkNotNullParameter(scoreDetailDTOMain, "scoreDetailDTOMain");
        Intrinsics.checkNotNullParameter(scoreDetailDTOSub, "scoreDetailDTOSub");
        this.scoreDetailDTOMain = scoreDetailDTOMain;
        this.scoreDetailDTOSub = scoreDetailDTOSub;
    }

    public final List<ScoreDetailPresentationModel.ScoreDetailDTO> getScoreDetailDTOMain() {
        return this.scoreDetailDTOMain;
    }

    public final List<ScoreDetailPresentationModel.ScoreDetailDTO> getScoreDetailDTOSub() {
        return this.scoreDetailDTOSub;
    }

    public MultipleScoreDetailDto() {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
