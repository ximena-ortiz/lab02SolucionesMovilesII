package com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy;

import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyModelGroup;
import com.airbnb.epoxy.TypedEpoxyController;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.epoxy.NestedScrollCarouselModel_;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItem;
import com.softlabs.bet20.architecture.core.view.epoxy.UniversalMarginViewItemModel_;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilter;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterNameData;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterType;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.PreMatchFiltersPresentationModel;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.ScreenState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PreMatchFiltersEpoxyController.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072(\u0010\t\u001a$\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014J\u001a\u0010\u0013\u001a\u00020\u00052\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u0015H\u0002¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/epoxy/PreMatchFiltersEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/PreMatchFiltersPresentationModel;", "()V", "buildFilters", "Lcom/softlabs/bet20/architecture/core/view/epoxy/NestedScrollCarouselModel_;", "filtersList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilter;", "actionClick", "Lkotlin/Function4;", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "", "buildFiltersLoaders", "buildModels", "data", "createNestedScrollCarousel", "models", "", "Lcom/airbnb/epoxy/EpoxyModel;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchFiltersEpoxyController extends TypedEpoxyController<PreMatchFiltersPresentationModel> {
    public static final int $stable = 0;

    /* compiled from: PreMatchFiltersEpoxyController.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScreenState.values().length];
            try {
                iArr[ScreenState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenState.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PreMatchFilterType.values().length];
            try {
                iArr2[PreMatchFilterType.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PreMatchFilterType.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(PreMatchFiltersPresentationModel preMatchFiltersPresentationModel) {
        Object obj = null;
        ScreenState screenState = preMatchFiltersPresentationModel != null ? preMatchFiltersPresentationModel.getScreenState() : null;
        int i = screenState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[screenState.ordinal()];
        if (i == 1) {
            new EpoxyModelGroup((int) R.layout.prematch_filters_group, buildFiltersLoaders()).id(5, 1).addTo(this);
        } else if (i != 2) {
        } else {
            PreMatchFiltersEpoxyController preMatchFiltersEpoxyController = this;
            new EpoxyModelGroup((int) R.layout.prematch_filters_group, buildFilters(preMatchFiltersPresentationModel.getFilters(), preMatchFiltersPresentationModel.getClickFilterAction())).id(4, 1).addTo(preMatchFiltersEpoxyController);
            Iterator<T> it = preMatchFiltersPresentationModel.getFilters().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PreMatchFilter) next).isSelected()) {
                    obj = next;
                    break;
                }
            }
            PreMatchFilter preMatchFilter = (PreMatchFilter) obj;
            if (preMatchFilter != null) {
                List<PreMatchFilter> secondaryFilters = preMatchFilter.getSecondaryFilters();
                if (secondaryFilters == null || secondaryFilters.isEmpty()) {
                    return;
                }
                new EpoxyModelGroup((int) R.layout.prematch_filters_group, buildFilters(preMatchFilter.getSecondaryFilters(), preMatchFiltersPresentationModel.getClickFilterAction())).id(4, 2).addTo(preMatchFiltersEpoxyController);
            }
        }
    }

    private final NestedScrollCarouselModel_ buildFiltersLoaders() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 10; i++) {
            PreMatchFilterLoaderItemEpoxyModelModel_ mo6976id = new PreMatchFilterLoaderItemEpoxyModelModel_().mo6976id(6);
            Intrinsics.checkNotNullExpressionValue(mo6976id, "id(...)");
            arrayList.add(mo6976id);
        }
        return createNestedScrollCarousel(arrayList);
    }

    private final NestedScrollCarouselModel_ buildFilters(List<PreMatchFilter> list, final Function4<? super Integer, ? super PreMatchMode, ? super PreMatchFilterType, ? super PreMatchFilterNameData, Unit> function4) {
        EpoxyModel clickListener;
        ArrayList arrayList = new ArrayList();
        final int i = 0;
        for (Object obj : list) {
            ArrayList arrayList2 = arrayList;
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final PreMatchFilter preMatchFilter = (PreMatchFilter) obj;
            int i3 = WhenMappings.$EnumSwitchMapping$1[preMatchFilter.getType().ordinal()];
            if (i3 == 1) {
                clickListener = new PreMatchFilterMainItemEpoxyModelModel_().mo6984id(0, Integer.valueOf(i)).isSelected(preMatchFilter.isSelected()).text(preMatchFilter.getNameData()).clickListener(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFiltersEpoxyController$buildFilters$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (PreMatchFilter.this.isSelected()) {
                            return;
                        }
                        List<PreMatchFilter> secondaryFilters = PreMatchFilter.this.getSecondaryFilters();
                        if (secondaryFilters == null || secondaryFilters.isEmpty()) {
                            Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> function42 = function4;
                            if (function42 != null) {
                                function42.invoke(Integer.valueOf(i), PreMatchFilter.this.getMode(), PreMatchFilter.this.getType(), PreMatchFilter.this.getNameData());
                                return;
                            }
                            return;
                        }
                        Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> function43 = function4;
                        int i4 = i;
                        PreMatchFilter preMatchFilter2 = PreMatchFilter.this;
                        for (PreMatchFilter preMatchFilter3 : PreMatchFilter.this.getSecondaryFilters()) {
                            if (preMatchFilter3.isSelected() && function43 != null) {
                                function43.invoke(Integer.valueOf(i4), preMatchFilter3.getMode(), preMatchFilter2.getType(), preMatchFilter2.getNameData());
                            }
                        }
                    }
                });
            } else if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            } else {
                clickListener = new PreMatchFilterSecondaryItemEpoxyModelModel_().mo6992id(1, Integer.valueOf(i)).isSelected(preMatchFilter.isSelected()).isEnable(preMatchFilter.isEnable()).text(preMatchFilter.getNameData()).clickListener(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.PreMatchFiltersEpoxyController$buildFilters$1$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> function42;
                        if (PreMatchFilter.this.isSelected() || !PreMatchFilter.this.isEnable() || (function42 = function4) == null) {
                            return;
                        }
                        function42.invoke(Integer.valueOf(i), PreMatchFilter.this.getMode(), PreMatchFilter.this.getType(), PreMatchFilter.this.getNameData());
                    }
                });
            }
            Intrinsics.checkNotNull(clickListener);
            arrayList2.add(clickListener);
            i = i2;
        }
        return createNestedScrollCarousel(arrayList);
    }

    private final NestedScrollCarouselModel_ createNestedScrollCarousel(List<EpoxyModel<?>> list) {
        NestedScrollCarouselModel_ models = new NestedScrollCarouselModel_().mo6638id(3).models(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(new UniversalMarginViewItemModel_().mo6645id(2, 1).size(new UniversalMarginViewItem.ViewSize(2, 0))), (Iterable) list), (Iterable) CollectionsKt.listOf(new UniversalMarginViewItemModel_().mo6645id(2, 2).size(new UniversalMarginViewItem.ViewSize(2, 0)))));
        Intrinsics.checkNotNullExpressionValue(models, "models(...)");
        return models;
    }
}
