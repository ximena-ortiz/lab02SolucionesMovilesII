package com.softlabs.bet20.architecture.features.transactionHistory.presentation;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.softlabs.bet20.GlobalKt;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TransactionViewPagerAdapter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0006\u0010\u0013\u001a\u00020\u0014R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionViewPagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "tabsCount", "", "(Landroidx/fragment/app/Fragment;I)V", "currentPosition", "getCurrentPosition", "()Ljava/lang/Integer;", "setCurrentPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "fragmentList", "", "Lcom/softlabs/bet20/architecture/features/transactionHistory/presentation/TransactionItemFragment;", "createFragment", GlobalKt.STORY_POSITION, "getItemCount", "refreshDataFragment", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TransactionViewPagerAdapter extends FragmentStateAdapter {
    public static final int $stable = 8;
    private Integer currentPosition;
    private final List<TransactionItemFragment> fragmentList;
    private final int tabsCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionViewPagerAdapter(Fragment fragment, int i) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.tabsCount = i;
        this.fragmentList = new ArrayList();
    }

    public final Integer getCurrentPosition() {
        return this.currentPosition;
    }

    public final void setCurrentPosition(Integer num) {
        this.currentPosition = num;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabsCount;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        TransactionItemFragment newInstance = TransactionItemFragment.Companion.newInstance(i);
        this.fragmentList.add(newInstance);
        return newInstance;
    }

    public final void refreshDataFragment() {
        int i = 0;
        for (Object obj : this.fragmentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TransactionItemFragment transactionItemFragment = (TransactionItemFragment) obj;
            Integer num = this.currentPosition;
            if (num != null && num.intValue() == i) {
                transactionItemFragment.refreshDataFragment();
            }
            i = i2;
        }
    }
}
