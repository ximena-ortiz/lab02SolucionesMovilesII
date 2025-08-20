package com.softlabs.bet20.architecture.features.migration.domain;

import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.migration.data.MigrationRepository;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CompleteMigrationUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/migration/domain/CompleteMigrationUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/migration/domain/CompleteMigrationUseCase;", "migrationRepository", "Lcom/softlabs/bet20/architecture/features/migration/data/MigrationRepository;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "(Lcom/softlabs/bet20/architecture/features/migration/data/MigrationRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;)V", "execute", "Lcom/softlabs/bet20/architecture/features/migration/domain/MigrationState;", "input", "Lcom/softlabs/network/model/request/migration/MigrationRequest;", "(Lcom/softlabs/network/model/request/migration/MigrationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CompleteMigrationUseCaseImpl implements CompleteMigrationUseCase {
    public static final int $stable = 0;
    private final AppTranslationsManager appTranslationsManager;
    private final MigrationRepository migrationRepository;
    private final ResourceProvider resourceProvider;

    /* compiled from: CompleteMigrationUseCase.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiResult.Error.Type.values().length];
            try {
                iArr[ApiResult.Error.Type.REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiResult.Error.Type.FORBIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CompleteMigrationUseCaseImpl(MigrationRepository migrationRepository, AppTranslationsManager appTranslationsManager, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(migrationRepository, "migrationRepository");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.migrationRepository = migrationRepository;
        this.appTranslationsManager = appTranslationsManager;
        this.resourceProvider = resourceProvider;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d4, code lost:
        if (r6 == null) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.network.model.request.migration.MigrationRequest r6, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.migration.domain.MigrationState> r7) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.migration.domain.CompleteMigrationUseCaseImpl.execute(com.softlabs.network.model.request.migration.MigrationRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
