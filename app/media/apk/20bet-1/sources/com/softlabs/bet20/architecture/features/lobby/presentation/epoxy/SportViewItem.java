package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import com.softlabs.bet20.databinding.ItemHomelobbySportBannerItemBinding;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportViewItem.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/SportViewItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ItemHomelobbySportBannerItemBinding;", "setData", "", "data", "Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/SportViewItem$EventBannerData;", "setSportClickAction", "action", "Lkotlin/Function0;", "setSportData", "Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "EventBannerData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportViewItem extends ConstraintLayout {
    public static final int $stable = 8;
    private final ItemHomelobbySportBannerItemBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportViewItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_homelobby_sport_banner_item);
        ItemHomelobbySportBannerItemBinding bind = ItemHomelobbySportBannerItemBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.banner.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportViewItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.item_homelobby_sport_banner_item);
        ItemHomelobbySportBannerItemBinding bind = ItemHomelobbySportBannerItemBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.banner.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    public final void setSportData(NumberOfSports numberOfSports) {
        if (numberOfSports != null) {
            setData(new EventBannerData(R.string.sport, numberOfSports.getCount(), numberOfSports.getSports(), R.drawable.bg_prematch_banner_background));
            this.binding.loader.cancelAnimation();
            this.binding.loader.setVisibility(8);
            this.binding.banner.setVisibility(0);
            return;
        }
        this.binding.loader.setVisibility(0);
        this.binding.loader.playAnimation();
        this.binding.banner.setVisibility(4);
    }

    public final void setSportClickAction(final Function0<Unit> function0) {
        this.binding.banner.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.SportViewItem$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportViewItem.setSportClickAction$lambda$0(Function0.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSportClickAction$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setData(EventBannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int size = data.getSports().size();
        ItemHomelobbySportBannerItemBinding itemHomelobbySportBannerItemBinding = this.binding;
        itemHomelobbySportBannerItemBinding.title.setText(data.getTitle());
        itemHomelobbySportBannerItemBinding.subtitle.setText(getContext().getString(R.string.event_count, Integer.valueOf(data.getEventsCount())));
        if (size > 0) {
            itemHomelobbySportBannerItemBinding.sportIcon1.setVisibility(0);
            ImageView sportIcon1 = itemHomelobbySportBannerItemBinding.sportIcon1;
            Intrinsics.checkNotNullExpressionValue(sportIcon1, "sportIcon1");
            Long l = data.getSports().get(0);
            ImageViewUtilsKt.setAssetsImage(sportIcon1, "sports/" + l + ".webp");
            ImageView sportIcon12 = itemHomelobbySportBannerItemBinding.sportIcon1;
            Intrinsics.checkNotNullExpressionValue(sportIcon12, "sportIcon1");
            ImageViewUtilsKt.setImageColor(sportIcon12, R.color.dtWhite);
        }
        if (size > 1) {
            itemHomelobbySportBannerItemBinding.sportIcon2.setVisibility(0);
            ImageView sportIcon2 = itemHomelobbySportBannerItemBinding.sportIcon2;
            Intrinsics.checkNotNullExpressionValue(sportIcon2, "sportIcon2");
            Long l2 = data.getSports().get(1);
            ImageViewUtilsKt.setAssetsImage(sportIcon2, "sports/" + l2 + ".webp");
            ImageView sportIcon22 = itemHomelobbySportBannerItemBinding.sportIcon2;
            Intrinsics.checkNotNullExpressionValue(sportIcon22, "sportIcon2");
            ImageViewUtilsKt.setImageColor(sportIcon22, R.color.dtWhite);
        }
        if (size > 2) {
            itemHomelobbySportBannerItemBinding.sportIcon3.setVisibility(0);
            ImageView sportIcon3 = itemHomelobbySportBannerItemBinding.sportIcon3;
            Intrinsics.checkNotNullExpressionValue(sportIcon3, "sportIcon3");
            Long l3 = data.getSports().get(2);
            ImageViewUtilsKt.setAssetsImage(sportIcon3, "sports/" + l3 + ".webp");
            ImageView sportIcon32 = itemHomelobbySportBannerItemBinding.sportIcon3;
            Intrinsics.checkNotNullExpressionValue(sportIcon32, "sportIcon3");
            ImageViewUtilsKt.setImageColor(sportIcon32, R.color.dtWhite);
        }
        if (size > 3) {
            itemHomelobbySportBannerItemBinding.sportIcon4.setVisibility(0);
            ImageView sportIcon4 = itemHomelobbySportBannerItemBinding.sportIcon4;
            Intrinsics.checkNotNullExpressionValue(sportIcon4, "sportIcon4");
            Long l4 = data.getSports().get(3);
            ImageViewUtilsKt.setAssetsImage(sportIcon4, "sports/" + l4 + ".webp");
            ImageView sportIcon42 = itemHomelobbySportBannerItemBinding.sportIcon4;
            Intrinsics.checkNotNullExpressionValue(sportIcon42, "sportIcon4");
            ImageViewUtilsKt.setImageColor(sportIcon42, R.color.dtWhite);
        }
        if (size > 4) {
            itemHomelobbySportBannerItemBinding.sportIcon5.setVisibility(0);
            ImageView sportIcon5 = itemHomelobbySportBannerItemBinding.sportIcon5;
            Intrinsics.checkNotNullExpressionValue(sportIcon5, "sportIcon5");
            Long l5 = data.getSports().get(4);
            ImageViewUtilsKt.setAssetsImage(sportIcon5, "sports/" + l5 + ".webp");
            ImageView sportIcon52 = itemHomelobbySportBannerItemBinding.sportIcon5;
            Intrinsics.checkNotNullExpressionValue(sportIcon52, "sportIcon5");
            ImageViewUtilsKt.setImageColor(sportIcon52, R.color.dtWhite);
        }
        if (size > 5) {
            TextView textView = itemHomelobbySportBannerItemBinding.otherSportsCount;
            textView.setText("+" + (size - 5));
        }
        itemHomelobbySportBannerItemBinding.banner.setBackgroundResource(data.getBackground());
        if (data.getBackground() == R.drawable.bg_prematch_banner_background) {
            itemHomelobbySportBannerItemBinding.banner.setElevation(0.0f);
        } else if (Build.VERSION.SDK_INT >= 28) {
            itemHomelobbySportBannerItemBinding.banner.setOutlineAmbientShadowColor(getContext().getColor(R.color.dtLive60));
            itemHomelobbySportBannerItemBinding.banner.setOutlineSpotShadowColor(getContext().getColor(R.color.dtLive60));
        } else {
            itemHomelobbySportBannerItemBinding.banner.setElevation(0.0f);
        }
    }

    /* compiled from: SportViewItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/SportViewItem$EventBannerData;", "", GlobalKt.ARG_TITLE, "", "eventsCount", FullLeagueRepositoryKt.RELATION_SPORTS, "", "", "background", "(IILjava/util/List;I)V", "getBackground", "()I", "getEventsCount", "getSports", "()Ljava/util/List;", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class EventBannerData {
        public static final int $stable = 8;
        private final int background;
        private final int eventsCount;
        private final List<Long> sports;
        private final int title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EventBannerData copy$default(EventBannerData eventBannerData, int i, int i2, List list, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = eventBannerData.title;
            }
            if ((i4 & 2) != 0) {
                i2 = eventBannerData.eventsCount;
            }
            if ((i4 & 4) != 0) {
                list = eventBannerData.sports;
            }
            if ((i4 & 8) != 0) {
                i3 = eventBannerData.background;
            }
            return eventBannerData.copy(i, i2, list, i3);
        }

        public final int component1() {
            return this.title;
        }

        public final int component2() {
            return this.eventsCount;
        }

        public final List<Long> component3() {
            return this.sports;
        }

        public final int component4() {
            return this.background;
        }

        public final EventBannerData copy(int i, int i2, List<Long> sports, int i3) {
            Intrinsics.checkNotNullParameter(sports, "sports");
            return new EventBannerData(i, i2, sports, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EventBannerData) {
                EventBannerData eventBannerData = (EventBannerData) obj;
                return this.title == eventBannerData.title && this.eventsCount == eventBannerData.eventsCount && Intrinsics.areEqual(this.sports, eventBannerData.sports) && this.background == eventBannerData.background;
            }
            return false;
        }

        public int hashCode() {
            return (((((this.title * 31) + this.eventsCount) * 31) + this.sports.hashCode()) * 31) + this.background;
        }

        public String toString() {
            int i = this.title;
            int i2 = this.eventsCount;
            List<Long> list = this.sports;
            int i3 = this.background;
            return "EventBannerData(title=" + i + ", eventsCount=" + i2 + ", sports=" + list + ", background=" + i3 + ")";
        }

        public EventBannerData(int i, int i2, List<Long> sports, int i3) {
            Intrinsics.checkNotNullParameter(sports, "sports");
            this.title = i;
            this.eventsCount = i2;
            this.sports = sports;
            this.background = i3;
        }

        public final int getBackground() {
            return this.background;
        }

        public final int getEventsCount() {
            return this.eventsCount;
        }

        public final List<Long> getSports() {
            return this.sports;
        }

        public final int getTitle() {
            return this.title;
        }
    }
}
