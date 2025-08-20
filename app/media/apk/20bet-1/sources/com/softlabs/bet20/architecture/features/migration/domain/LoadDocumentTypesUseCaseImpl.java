package com.softlabs.bet20.architecture.features.migration.domain;

import com.softlabs.bet20.architecture.features.migration.data.MigrationRepository;
import com.softlabs.network.model.response.migration.DocumentTypesResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadDocumentTypesUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/LoadDocumentTypesUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/migration/domain/LoadDocumentTypesUseCase;", "migrationRepository", "Lcom/softlabs/bet20/architecture/features/migration/data/MigrationRepository;", "(Lcom/softlabs/bet20/architecture/features/migration/data/MigrationRepository;)V", "execute", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/migration/DocumentTypesResponse;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadDocumentTypesUseCaseImpl implements LoadDocumentTypesUseCase {
    public static final int $stable = 8;
    private final MigrationRepository migrationRepository;

    public LoadDocumentTypesUseCaseImpl(MigrationRepository migrationRepository) {
        Intrinsics.checkNotNullParameter(migrationRepository, "migrationRepository");
        this.migrationRepository = migrationRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super ApiResult<? extends DocumentTypesResponse>> continuation) {
        return execute2(unit, (Continuation<? super ApiResult<DocumentTypesResponse>>) continuation);
    }

    /* renamed from: execute  reason: avoid collision after fix types in other method */
    public Object execute2(Unit unit, Continuation<? super ApiResult<DocumentTypesResponse>> continuation) {
        return this.migrationRepository.getDocumentTypes(continuation);
    }
}
