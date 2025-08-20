package com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy;

import com.airbnb.epoxy.TypedEpoxyController;
import com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyData;
import com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model.CurrencyEpoxyModelModel_;
import com.softlabs.network.model.response.common.Currency;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: UserInfoDetailController.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001d\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/epoxy/UserInfoDetailController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/softlabs/network/model/response/common/Currency;", "currencyClicked", "Lkotlin/Function1;", "", "", "(Lkotlin/jvm/functions/Function1;)V", "getCurrencyClicked", "()Lkotlin/jvm/functions/Function1;", "buildModels", "data", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoDetailController extends TypedEpoxyController<List<? extends Currency>> {
    public static final int $stable = 0;
    private final Function1<String, Unit> currencyClicked;

    public UserInfoDetailController() {
        this(null, 1, null);
    }

    public /* synthetic */ UserInfoDetailController(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends Currency> list) {
        buildModels2((List<Currency>) list);
    }

    public final Function1<String, Unit> getCurrencyClicked() {
        return this.currencyClicked;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoDetailController(Function1<? super String, Unit> function1) {
        this.currencyClicked = function1;
    }

    /* renamed from: buildModels  reason: avoid collision after fix types in other method */
    protected void buildModels2(List<Currency> list) {
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Currency currency = (Currency) obj;
                CurrencyData currencyData = new CurrencyData(currency, this.currencyClicked, i);
                CurrencyEpoxyModelModel_ currencyEpoxyModelModel_ = new CurrencyEpoxyModelModel_();
                CurrencyEpoxyModelModel_ currencyEpoxyModelModel_2 = currencyEpoxyModelModel_;
                currencyEpoxyModelModel_2.mo7107id((CharSequence) "currencyItem_", currency.getId() + i);
                currencyEpoxyModelModel_2.currencyData(currencyData);
                add(currencyEpoxyModelModel_);
                i = i2;
            }
        }
    }
}
