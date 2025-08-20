package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.databinding.TablayoutLobbyViewItemBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TabLayoutViewItem.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u000bH\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/TabLayoutViewItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/softlabs/bet20/databinding/TablayoutLobbyViewItemBinding;", "selectedTabId", "", "getSelectedTabId", "()I", "setSelectedTabId", "(I)V", "setClickAction", "", "action", "Lkotlin/Function1;", "setSelectedTab", "id", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TabLayoutViewItem extends FrameLayout {
    public static final int $stable = 8;
    private final TablayoutLobbyViewItemBinding binding;
    private int selectedTabId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLayoutViewItem(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.tablayout_lobby_view_item);
        TablayoutLobbyViewItemBinding bind = TablayoutLobbyViewItemBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.tabLayout.addTab(bind.tabLayout.newTab().setText(R.string.topLive));
        bind.tabLayout.addTab(bind.tabLayout.newTab().setText(R.string.topPreMatch));
        bind.tabLayout.addTab(bind.tabLayout.newTab().setText(R.string.topLeague));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLayoutViewItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageViewUtilsKt.inflateSelf(this, R.layout.tablayout_lobby_view_item);
        TablayoutLobbyViewItemBinding bind = TablayoutLobbyViewItemBinding.bind(this);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
        bind.tabLayout.addTab(bind.tabLayout.newTab().setText(R.string.topLive));
        bind.tabLayout.addTab(bind.tabLayout.newTab().setText(R.string.topPreMatch));
        bind.tabLayout.addTab(bind.tabLayout.newTab().setText(R.string.topLeague));
    }

    public final int getSelectedTabId() {
        return this.selectedTabId;
    }

    public final void setSelectedTabId(int i) {
        this.selectedTabId = i;
    }

    public final void setSelectedTab(int i) {
        if (this.selectedTabId != i) {
            this.binding.tabLayout.selectTab(this.binding.tabLayout.getTabAt(i));
        }
    }

    public final void setClickAction(final Function1<? super Integer, Unit> function1) {
        this.binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.softlabs.bet20.architecture.features.lobby.presentation.epoxy.TabLayoutViewItem$setClickAction$1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab != null) {
                    TabLayoutViewItem.this.setSelectedTabId(tab.getPosition());
                    Function1<Integer, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(tab.getPosition()));
                    }
                }
            }
        });
    }
}
