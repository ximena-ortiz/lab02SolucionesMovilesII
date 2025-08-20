package com.softlabs.bet20.architecture.features.stories.domain;

import com.softlabs.core.data.domain.models.LangAndAttemptsDto;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadStoriesWithAttemptsUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/stories/domain/LoadStoriesWithAttemptsUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/stories/domain/LoadStoriesWithAttemptsUseCase;", "loadStoriesUseCase", "Lcom/softlabs/bet20/architecture/features/stories/domain/LoadStoriesUseCase;", "(Lcom/softlabs/bet20/architecture/features/stories/domain/LoadStoriesUseCase;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStoryList;", "input", "Lcom/softlabs/core/data/domain/models/LangAndAttemptsDto;", "(Lcom/softlabs/core/data/domain/models/LangAndAttemptsDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadStoriesWithAttemptsUseCaseImpl implements LoadStoriesWithAttemptsUseCase {
    public static final int $stable = 8;
    private final LoadStoriesUseCase loadStoriesUseCase;

    public LoadStoriesWithAttemptsUseCaseImpl(LoadStoriesUseCase loadStoriesUseCase) {
        Intrinsics.checkNotNullParameter(loadStoriesUseCase, "loadStoriesUseCase");
        this.loadStoriesUseCase = loadStoriesUseCase;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(LangAndAttemptsDto langAndAttemptsDto, Continuation<? super OperationStatus<? extends SmallStoryList>> continuation) {
        return execute2(langAndAttemptsDto, (Continuation<? super OperationStatus<SmallStoryList>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl] */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(com.softlabs.core.data.domain.models.LangAndAttemptsDto r7, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r8
            com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl$execute$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L8d
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$1
            com.softlabs.core.data.domain.models.LangAndAttemptsDto r7 = (com.softlabs.core.data.domain.models.LangAndAttemptsDto) r7
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl r2 = (com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L58
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesUseCase r8 = r6.loadStoriesUseCase
            java.lang.String r2 = r7.getLang()
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.execute(r2, r0)
            if (r8 != r1) goto L57
            return r1
        L57:
            r2 = r6
        L58:
            com.softlabs.core.domain.OperationStatus r8 = (com.softlabs.core.domain.OperationStatus) r8
            boolean r5 = r8 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r5 == 0) goto L6c
            com.softlabs.core.domain.OperationStatus$Success r7 = new com.softlabs.core.domain.OperationStatus$Success
            com.softlabs.core.domain.OperationStatus$Success r8 = (com.softlabs.core.domain.OperationStatus.Success) r8
            java.lang.Object r8 = r8.getData()
            r7.<init>(r8)
            com.softlabs.core.domain.OperationStatus r7 = (com.softlabs.core.domain.OperationStatus) r7
            goto Lab
        L6c:
            boolean r5 = r8 instanceof com.softlabs.core.domain.OperationStatus.Error
            if (r5 == 0) goto La3
            int r8 = r7.getAttempts()
            if (r8 < 0) goto L8e
            int r8 = r7.getAttempts()
            int r8 = r8 - r4
            r5 = 0
            com.softlabs.core.data.domain.models.LangAndAttemptsDto r7 = com.softlabs.core.data.domain.models.LangAndAttemptsDto.copy$default(r7, r5, r8, r4, r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r2.execute2(r7, r0)
            if (r8 != r1) goto L8d
            return r1
        L8d:
            return r8
        L8e:
            com.softlabs.core.domain.OperationStatus$Success r7 = new com.softlabs.core.domain.OperationStatus$Success
            com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList r8 = new com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r8.<init>(r0, r1)
            r7.<init>(r8)
            com.softlabs.core.domain.OperationStatus r7 = (com.softlabs.core.domain.OperationStatus) r7
            goto Lab
        La3:
            boolean r7 = r8 instanceof com.softlabs.core.domain.OperationStatus.Loading
            if (r7 == 0) goto Lac
            com.softlabs.core.domain.OperationStatus$Loading r7 = com.softlabs.core.domain.OperationStatus.Loading.INSTANCE
            com.softlabs.core.domain.OperationStatus r7 = (com.softlabs.core.domain.OperationStatus) r7
        Lab:
            return r7
        Lac:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.stories.domain.LoadStoriesWithAttemptsUseCaseImpl.execute2(com.softlabs.core.data.domain.models.LangAndAttemptsDto, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
