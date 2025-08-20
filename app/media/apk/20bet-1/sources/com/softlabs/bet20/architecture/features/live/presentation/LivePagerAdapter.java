package com.softlabs.bet20.architecture.features.live.presentation;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.presentation.fragments.SportExListFragment;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LivePagerAdapter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/presentation/LivePagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentEventList", "Landroidx/fragment/app/Fragment;", Request.JsonKeys.FRAGMENT, "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;)V", "modeList", "", "", "getModeList", "()Ljava/util/List;", "createFragment", GlobalKt.STORY_POSITION, "", "getItemCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LivePagerAdapter extends FragmentStateAdapter {
    public static final int $stable = 8;
    private final Fragment fragmentEventList;
    private final List<String> modeList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePagerAdapter(Fragment fragmentEventList, Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragmentEventList, "fragmentEventList");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragmentEventList = fragmentEventList;
        this.modeList = CollectionsKt.listOf((Object[]) new String[]{"EVENTS", "SPORTS"});
    }

    public final List<String> getModeList() {
        return this.modeList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.modeList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (i == 0) {
            return this.fragmentEventList;
        }
        return SportExListFragment.Companion.newInstance$default(SportExListFragment.Companion, PreMatchMode.Live.INSTANCE, false, null, 6, null);
    }
}
