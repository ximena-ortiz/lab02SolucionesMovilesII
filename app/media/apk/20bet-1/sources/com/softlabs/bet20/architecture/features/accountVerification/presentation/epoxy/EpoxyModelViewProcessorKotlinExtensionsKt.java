package com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy;

import com.airbnb.epoxy.ModelCollector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyModelViewProcessorKotlinExtensions.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a)\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"documentItem", "", "Lcom/airbnb/epoxy/ModelCollector;", "modelInitializer", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/epoxy/DocumentItemModelBuilder;", "Lkotlin/ExtensionFunctionType;", "loaderDocumentItem", "Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/epoxy/LoaderDocumentItemModelBuilder;", "uploadDocumentsEpoxyModel", "Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/epoxy/UploadDocumentsEpoxyModelModelBuilder;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpoxyModelViewProcessorKotlinExtensionsKt {
    public static final void documentItem(ModelCollector modelCollector, Function1<? super DocumentItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        DocumentItemModel_ documentItemModel_ = new DocumentItemModel_();
        modelInitializer.invoke(documentItemModel_);
        modelCollector.add(documentItemModel_);
    }

    public static final void loaderDocumentItem(ModelCollector modelCollector, Function1<? super LoaderDocumentItemModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        LoaderDocumentItemModel_ loaderDocumentItemModel_ = new LoaderDocumentItemModel_();
        modelInitializer.invoke(loaderDocumentItemModel_);
        modelCollector.add(loaderDocumentItemModel_);
    }

    public static final void uploadDocumentsEpoxyModel(ModelCollector modelCollector, Function1<? super UploadDocumentsEpoxyModelModelBuilder, Unit> modelInitializer) {
        Intrinsics.checkNotNullParameter(modelCollector, "<this>");
        Intrinsics.checkNotNullParameter(modelInitializer, "modelInitializer");
        UploadDocumentsEpoxyModelModel_ uploadDocumentsEpoxyModelModel_ = new UploadDocumentsEpoxyModelModel_();
        modelInitializer.invoke(uploadDocumentsEpoxyModelModel_);
        modelCollector.add(uploadDocumentsEpoxyModelModel_);
    }
}
