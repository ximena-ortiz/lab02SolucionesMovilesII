package com.softlabs.bet20.architecture.features.my_bets.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.databinding.ViewSportIconsBinding;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportIconsView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/presentation/SportIconsView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/ViewSportIconsBinding;", "sportIconsList", "", "Landroid/widget/ImageView;", "hideSportsIcons", "", "setSportsIcons", "sportIcons", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportIconsView extends RelativeLayout {
    public static final int $stable = 8;
    private final ViewSportIconsBinding binding;
    private List<? extends ImageView> sportIconsList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportIconsView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sportIconsList = CollectionsKt.emptyList();
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_sport_icons);
        ViewSportIconsBinding bind = ViewSportIconsBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        ImageView sportIcon0 = bind.sportIcon0;
        Intrinsics.checkNotNullExpressionValue(sportIcon0, "sportIcon0");
        ImageView sportIcon1 = bind.sportIcon1;
        Intrinsics.checkNotNullExpressionValue(sportIcon1, "sportIcon1");
        ImageView sportIcon2 = bind.sportIcon2;
        Intrinsics.checkNotNullExpressionValue(sportIcon2, "sportIcon2");
        ImageView sportIcon3 = bind.sportIcon3;
        Intrinsics.checkNotNullExpressionValue(sportIcon3, "sportIcon3");
        ImageView sportIcon4 = bind.sportIcon4;
        Intrinsics.checkNotNullExpressionValue(sportIcon4, "sportIcon4");
        ImageView sportIcon5 = bind.sportIcon5;
        Intrinsics.checkNotNullExpressionValue(sportIcon5, "sportIcon5");
        this.sportIconsList = CollectionsKt.listOf((Object[]) new ImageView[]{sportIcon0, sportIcon1, sportIcon2, sportIcon3, sportIcon4, sportIcon5});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportIconsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.sportIconsList = CollectionsKt.emptyList();
        ImageViewUtilsKt.inflateSelf(this, R.layout.view_sport_icons);
        ViewSportIconsBinding bind = ViewSportIconsBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        ImageView sportIcon0 = bind.sportIcon0;
        Intrinsics.checkNotNullExpressionValue(sportIcon0, "sportIcon0");
        ImageView sportIcon1 = bind.sportIcon1;
        Intrinsics.checkNotNullExpressionValue(sportIcon1, "sportIcon1");
        ImageView sportIcon2 = bind.sportIcon2;
        Intrinsics.checkNotNullExpressionValue(sportIcon2, "sportIcon2");
        ImageView sportIcon3 = bind.sportIcon3;
        Intrinsics.checkNotNullExpressionValue(sportIcon3, "sportIcon3");
        ImageView sportIcon4 = bind.sportIcon4;
        Intrinsics.checkNotNullExpressionValue(sportIcon4, "sportIcon4");
        ImageView sportIcon5 = bind.sportIcon5;
        Intrinsics.checkNotNullExpressionValue(sportIcon5, "sportIcon5");
        this.sportIconsList = CollectionsKt.listOf((Object[]) new ImageView[]{sportIcon0, sportIcon1, sportIcon2, sportIcon3, sportIcon4, sportIcon5});
    }

    public final void setSportsIcons(List<String> list) {
        int i = 0;
        for (Object obj : this.sportIconsList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageView imageView = (ImageView) obj;
            if (list != null && (!list.isEmpty()) && list.size() > i) {
                imageView.setVisibility(0);
                String str = list.get(i);
                if (str == null) {
                    str = "sports/0.webp";
                }
                ImageViewUtilsKt.setAssetsImage(imageView, str);
                ImageViewUtilsKt.setImageColor(imageView, R.color.dtWhite);
            }
            i = i2;
        }
        if (list == null || !(!list.isEmpty()) || list.size() - 6 <= 0) {
            return;
        }
        TextView otherOutcomesCount = this.binding.otherOutcomesCount;
        Intrinsics.checkNotNullExpressionValue(otherOutcomesCount, "otherOutcomesCount");
        otherOutcomesCount.setVisibility(0);
        TextView textView = this.binding.otherOutcomesCount;
        String string = getContext().getString(R.string.plus);
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append(list.size() - 6);
        textView.setText(sb.toString());
    }

    public final void hideSportsIcons() {
        for (ImageView imageView : this.sportIconsList) {
            imageView.setVisibility(8);
        }
        TextView otherOutcomesCount = this.binding.otherOutcomesCount;
        Intrinsics.checkNotNullExpressionValue(otherOutcomesCount, "otherOutcomesCount");
        otherOutcomesCount.setVisibility(8);
    }
}
