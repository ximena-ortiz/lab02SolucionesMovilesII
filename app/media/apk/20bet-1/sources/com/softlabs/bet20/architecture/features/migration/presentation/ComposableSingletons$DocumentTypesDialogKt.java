package com.softlabs.bet20.architecture.features.migration.presentation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.softlabs.network.model.response.migration.DocumentType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DocumentTypesDialog.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ComposableSingletons$DocumentTypesDialogKt {
    public static final ComposableSingletons$DocumentTypesDialogKt INSTANCE = new ComposableSingletons$DocumentTypesDialogKt();

    /* renamed from: lambda-1  reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f70lambda1 = ComposableLambdaKt.composableLambdaInstance(158006890, false, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.ComposableSingletons$DocumentTypesDialogKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 11) != 2 || !composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(158006890, i, -1, "com.softlabs.bet20.architecture.features.migration.presentation.ComposableSingletons$DocumentTypesDialogKt.lambda-1.<anonymous> (DocumentTypesDialog.kt:148)");
                }
                DocumentTypesDialogKt.DocumentTypesDialog(new DocumentType(1, "Voter ID Card", ""), CollectionsKt.listOf((Object[]) new DocumentType[]{new DocumentType(1, "Voter ID Card", ""), new DocumentType(2, "Passport ID Cared", ""), new DocumentType(3, "Driver License Card", ""), new DocumentType(4, "SSNIT", "")}), new Function1<DocumentType, Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.ComposableSingletons$DocumentTypesDialogKt$lambda-1$1.1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2(DocumentType it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DocumentType documentType) {
                        invoke2(documentType);
                        return Unit.INSTANCE;
                    }
                }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.migration.presentation.ComposableSingletons$DocumentTypesDialogKt$lambda-1$1.2
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                }, composer, 3528);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: getLambda-1$app_bet20com_productionRelease  reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6941getLambda1$app_bet20com_productionRelease() {
        return f70lambda1;
    }
}
