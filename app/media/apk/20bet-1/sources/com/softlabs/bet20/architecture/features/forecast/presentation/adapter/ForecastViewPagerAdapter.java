package com.softlabs.bet20.architecture.features.forecast.presentation.adapter;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastTabFragment;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastViewPagerAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/adapter/ForecastViewPagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "isNeedLoadForecastHistory", "", "(Landroidx/fragment/app/Fragment;Z)V", "forecastDisplayModeList", "", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/fragments/ForecastTabFragment$ForecastDisplayMode;", "createFragment", GlobalKt.STORY_POSITION, "", "getItemCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastViewPagerAdapter extends FragmentStateAdapter {
    public static final int $stable = 8;
    private final List<ForecastTabFragment.ForecastDisplayMode> forecastDisplayModeList;
    private final boolean isNeedLoadForecastHistory;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewPagerAdapter(Fragment fragment, boolean z) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.isNeedLoadForecastHistory = z;
        this.forecastDisplayModeList = CollectionsKt.listOf((Object[]) new ForecastTabFragment.ForecastDisplayMode[]{ForecastTabFragment.ForecastDisplayMode.ACTIVE, ForecastTabFragment.ForecastDisplayMode.HISTORY});
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (i == 1) {
            return ForecastTabFragment.Companion.newInstance(this.forecastDisplayModeList.get(i), this.isNeedLoadForecastHistory);
        }
        return ForecastTabFragment.Companion.newInstance(this.forecastDisplayModeList.get(i), false);
    }
}
