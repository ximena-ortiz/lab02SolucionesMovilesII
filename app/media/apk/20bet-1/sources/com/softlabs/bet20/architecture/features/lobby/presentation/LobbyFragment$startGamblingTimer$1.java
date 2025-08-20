package com.softlabs.bet20.architecture.features.lobby.presentation;

import androidx.fragment.app.FragmentActivity;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
/* compiled from: LobbyFragment.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class LobbyFragment$startGamblingTimer$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ LobbyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LobbyFragment$startGamblingTimer$1(LobbyFragment lobbyFragment) {
        super(0);
        this.this$0 = lobbyFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AppPrefs appPrefs;
        appPrefs = this.this$0.getAppPrefs();
        appPrefs.isNeedShowGamblingSnack().set(true);
        FragmentActivity requireActivity = this.this$0.requireActivity();
        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
        if (homeActivity != null) {
            homeActivity.showGamblingSnack();
        }
    }
}
