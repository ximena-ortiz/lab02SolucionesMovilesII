package com.softlabs.bet20.architecture.features.language.presentation.epoxy;

import com.airbnb.epoxy.EpoxyController;
import com.softlabs.core.data.models.ApplicationLanguageData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LanguageController.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0007H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/presentation/epoxy/LanguageController;", "Lcom/airbnb/epoxy/EpoxyController;", "currentLanguage", "", "onClicked", "Lkotlin/Function1;", "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "value", "", "languages", "getLanguages", "()Ljava/util/List;", "setLanguages", "(Ljava/util/List;)V", "buildModels", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageController extends EpoxyController {
    public static final int $stable = 8;
    private final String currentLanguage;
    private List<ApplicationLanguageData> languages;
    private final Function1<ApplicationLanguageData, Unit> onClicked;

    /* JADX WARN: Multi-variable type inference failed */
    public LanguageController(String currentLanguage, Function1<? super ApplicationLanguageData, Unit> onClicked) {
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(onClicked, "onClicked");
        this.currentLanguage = currentLanguage;
        this.onClicked = onClicked;
        this.languages = CollectionsKt.emptyList();
    }

    public final List<ApplicationLanguageData> getLanguages() {
        return this.languages;
    }

    public final void setLanguages(List<ApplicationLanguageData> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.languages = value;
        requestModelBuild();
    }

    @Override // com.airbnb.epoxy.EpoxyController
    protected void buildModels() {
        for (ApplicationLanguageData applicationLanguageData : this.languages) {
            new LanguageModel(this.currentLanguage, applicationLanguageData, this.onClicked).id(applicationLanguageData.getLocaleData().getLocale()).addTo(this);
        }
    }
}
