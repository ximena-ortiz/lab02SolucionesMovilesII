package com.softlabs.bet20.architecture.core.common.base;

import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.amplitude.api.DeviceInfo;
import com.skydoves.balloon.Balloon;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment;
import com.softlabs.bet20.architecture.features.betslip.presentation.BetFragment;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragment;
import com.softlabs.bet20.architecture.features.start.block.AccountBlockedIdFragment;
import com.softlabs.bet20.architecture.features.start.pin.presentation.PinFragment;
import com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoFragment;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentFragment;
import com.softlabs.network.model.response.casino.CasinoGame;
import com.softlabs.userinfo.domain.user.domain.BanData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BaseFragment.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0007\b\u0016¢\u0006\u0002\u0010\u0005J\u0015\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\r\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\r\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0015\u001a\u00020\u0003J\r\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0010J\b\u0010\u001b\u001a\u00020\nH\u0016J\b\u0010\u001c\u001a\u00020\nH\u0016J\u0012\u0010\u001d\u001a\u00020\n2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fJ*\u0010\u001d\u001a\u00020\n2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#J\u001f\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u0010¢\u0006\u0002\u0010'J\r\u0010(\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\u000e\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\nJ\r\u0010-\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J+\u0010.\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u000203¢\u0006\u0002\u00104J+\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u0001052\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u000203¢\u0006\u0002\u00106J\u0015\u00107\u001a\u0004\u0018\u00010\n2\u0006\u00108\u001a\u000209¢\u0006\u0002\u0010:J\u0006\u0010;\u001a\u00020\nJ\r\u0010<\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\u0006\u0010=\u001a\u00020\nJC\u0010>\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002032\u0016\b\u0002\u0010?\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\n\u0018\u00010@¢\u0006\u0002\u0010BJA\u0010>\u001a\u0004\u0018\u00010\n2\u0006\u0010/\u001a\u0002052\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002032\u0016\b\u0002\u0010?\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\n\u0018\u00010@¢\u0006\u0002\u0010CJ+\u0010D\u001a\u0004\u0018\u00010\n2\b\b\u0001\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u000203¢\u0006\u0002\u00104J)\u0010D\u001a\u0004\u0018\u00010\n2\u0006\u0010/\u001a\u0002052\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u000203¢\u0006\u0002\u00106R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "Landroidx/fragment/app/Fragment;", "contentLayoutId", "", "(I)V", "()V", "gameActivityLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "banUser", "", "banData", "Lcom/softlabs/userinfo/domain/user/domain/BanData;", "(Lcom/softlabs/userinfo/domain/user/domain/BanData;)Lkotlin/Unit;", "bottomBarVisibility", "isVisible", "", "(Z)Lkotlin/Unit;", "closeActivity", "()Lkotlin/Unit;", "finish", "getStatusBarHeight", "hideKeyboard", "initStatusBarColor", "color", "isClickAllowed", "isNetworkDisabled", "onDestroy", "onResume", "openActivity", "activity", "Ljava/lang/Class;", "bundle", "Landroid/os/Bundle;", "transitionType", "Lcom/softlabs/bet20/architecture/core/common/base/TransitionType;", "openBanDialog", "banType", "statusBarTransparent", "(IZ)Lkotlin/Unit;", "openCashOut", "openGame", "game", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "openNotificationSettings", "openSupportWindow", "showErrorBalloonSnack", "message", "duration", "Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;", "icon", "Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;", "(ILcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;)Lkotlin/Unit;", "", "(Ljava/lang/String;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;)Lkotlin/Unit;", "showKeyboard", "view", "Landroid/view/View;", "(Landroid/view/View;)Lkotlin/Unit;", "showLoginDialog", "showNeedLoginDialog", "showRegistrationDialog", "showSuccessBalloonSnack", "actionClick", "Lkotlin/Function1;", "Lcom/skydoves/balloon/Balloon;", "(ILcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "(Ljava/lang/String;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "showWarningBalloonSnack", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BaseFragment extends Fragment {
    public static final int $stable = 8;
    private ActivityResultLauncher<Intent> gameActivityLauncher;

    public BaseFragment(int i) {
        super(i);
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: com.softlabs.bet20.architecture.core.common.base.BaseFragment.1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(ActivityResult activityResult) {
                int resultCode = activityResult.getResultCode();
                if (resultCode == 992) {
                    BaseFragment.this.openSupportWindow();
                } else if (resultCode != 994) {
                } else {
                    BaseFragment.this.openCashOut();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.gameActivityLauncher = registerForActivityResult;
    }

    public BaseFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: com.softlabs.bet20.architecture.core.common.base.BaseFragment.1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(ActivityResult activityResult) {
                int resultCode = activityResult.getResultCode();
                if (resultCode == 992) {
                    BaseFragment.this.openSupportWindow();
                } else if (resultCode != 994) {
                } else {
                    BaseFragment.this.openCashOut();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.gameActivityLauncher = registerForActivityResult;
    }

    public final void openGame(CasinoGame game) {
        Intrinsics.checkNotNullParameter(game, "game");
        FragmentActivity requireActivity = requireActivity();
        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
        if (homeActivity != null) {
            HomeActivity.showFastBet$default(homeActivity, false, false, 2, null);
        }
        Intent intent = new Intent(getContext(), GameActivity.class);
        intent.putExtra("identifier", game.getIdentifier());
        intent.putExtra(CasinoConstantsKt.ARG_HAS_LIVE, game.getHasLive());
        intent.putExtra(CasinoConstantsKt.ARG_CATEGORY_NAME, game.getCategory());
        intent.putExtra(CasinoConstantsKt.ARG_GAME_NAME, game.getTitle());
        this.gameActivityLauncher.launch(intent);
    }

    public final void openActivity(Class<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        openActivity$default(this, activity, null, null, 4, null);
    }

    public final Unit finish() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.finish();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ void openActivity$default(BaseFragment baseFragment, Class cls, Bundle bundle, TransitionType transitionType, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openActivity");
        }
        if ((i & 2) != 0) {
            bundle = null;
        }
        if ((i & 4) != 0) {
            transitionType = TransitionType.LEFT_RIGHT;
        }
        baseFragment.openActivity(cls, bundle, transitionType);
    }

    public final void openActivity(Class<?> activity, Bundle bundle, TransitionType transitionType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.openActivity(activity, bundle, transitionType);
        }
    }

    public static /* synthetic */ Unit showWarningBalloonSnack$default(BaseFragment baseFragment, int i, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i2 & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ALERT_ROUND;
            }
            return baseFragment.showWarningBalloonSnack(i, lengthOfBalloonSnack, balloonIcon);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWarningBalloonSnack");
    }

    public final Unit showWarningBalloonSnack(int i, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showWarningBalloonSnack(new BalloonSnack.MessageResourceType.MessageId(i), duration, icon);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ Unit showWarningBalloonSnack$default(BaseFragment baseFragment, String str, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ALERT_ROUND;
            }
            return baseFragment.showWarningBalloonSnack(str, lengthOfBalloonSnack, balloonIcon);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWarningBalloonSnack");
    }

    public final Unit showWarningBalloonSnack(String message, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showWarningBalloonSnack(new BalloonSnack.MessageResourceType.Message(message), duration, icon);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Unit showSuccessBalloonSnack$default(BaseFragment baseFragment, int i, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, Function1 function1, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i2 & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.SUCCESS;
            }
            if ((i2 & 8) != 0) {
                function1 = null;
            }
            return baseFragment.showSuccessBalloonSnack(i, lengthOfBalloonSnack, balloonIcon, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSuccessBalloonSnack");
    }

    public final Unit showSuccessBalloonSnack(int i, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon, Function1<? super Balloon, Unit> function1) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            BaseActivity.showSuccessBalloonSnack$default(baseActivity, new BalloonSnack.MessageResourceType.MessageId(i), null, duration, icon, function1, 2, null);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Unit showSuccessBalloonSnack$default(BaseFragment baseFragment, String str, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.SUCCESS;
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            return baseFragment.showSuccessBalloonSnack(str, lengthOfBalloonSnack, balloonIcon, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSuccessBalloonSnack");
    }

    public final Unit showSuccessBalloonSnack(String message, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon, Function1<? super Balloon, Unit> function1) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            BaseActivity.showSuccessBalloonSnack$default(baseActivity, new BalloonSnack.MessageResourceType.Message(message), null, duration, icon, function1, 2, null);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ Unit showErrorBalloonSnack$default(BaseFragment baseFragment, int i, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i2 & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ERROR;
            }
            return baseFragment.showErrorBalloonSnack(i, lengthOfBalloonSnack, balloonIcon);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorBalloonSnack");
    }

    public final Unit showErrorBalloonSnack(int i, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.MessageId(i), duration, icon);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ Unit showErrorBalloonSnack$default(BaseFragment baseFragment, String str, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ERROR;
            }
            return baseFragment.showErrorBalloonSnack(str, lengthOfBalloonSnack, balloonIcon);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorBalloonSnack");
    }

    public final Unit showErrorBalloonSnack(String str, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            if (str == null) {
                str = getResources().getString(R.string.wrongData1);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            baseActivity.showErrorBalloonSnack(new BalloonSnack.MessageResourceType.Message(str), duration, icon);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final boolean isClickAllowed() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        return baseActivity != null && baseActivity.isClickAllowed();
    }

    public final Unit openSupportWindow() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.openSupportWindow();
            return Unit.INSTANCE;
        }
        return null;
    }

    public final Unit showNeedLoginDialog() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            BaseActivity.showNeedLoginDialog$default(baseActivity, false, 1, null);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final Unit openCashOut() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.openCashOut();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ Unit openBanDialog$default(BaseFragment baseFragment, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            return baseFragment.openBanDialog(i, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBanDialog");
    }

    public final Unit openBanDialog(int i, boolean z) {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.openBanDialog(i, z);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final Unit banUser(BanData banData) {
        Intrinsics.checkNotNullParameter(banData, "banData");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.banUser(banData);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final Unit closeActivity() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.closeActivity();
            return Unit.INSTANCE;
        }
        return null;
    }

    public final Unit hideKeyboard() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.hideKeyboard();
            return Unit.INSTANCE;
        }
        return null;
    }

    public final Unit showKeyboard(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showKeyboard(view);
            return Unit.INSTANCE;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        FragmentActivity activity;
        Window window;
        if (!(this instanceof AccountBlockedIdFragment) && !(this instanceof AccountVerificationFragment) && !(this instanceof PinFragment)) {
            FragmentActivity requireActivity = requireActivity();
            HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
            if (homeActivity != null) {
                homeActivity.startSessionValidationJob();
            }
        }
        if (((this instanceof BetFragment) || (this instanceof WebContentFragment) || (this instanceof UserInfoFragment)) && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        if (!(this instanceof PinFragment) && !(this instanceof KeyboardTypeFragment)) {
            FragmentActivity requireActivity2 = requireActivity();
            BaseActivity baseActivity = requireActivity2 instanceof BaseActivity ? (BaseActivity) requireActivity2 : null;
            if (baseActivity != null) {
                baseActivity.showGamblingSnack();
            }
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        FragmentActivity activity;
        Window window;
        if (((this instanceof BetFragment) || (this instanceof WebContentFragment) || (this instanceof UserInfoFragment)) && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        super.onDestroy();
    }

    public final int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", DeviceInfo.OS_NAME);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        Rect rect = new Rect();
        requireActivity().getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    public final Unit bottomBarVisibility(boolean z) {
        FragmentActivity requireActivity = requireActivity();
        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
        if (homeActivity != null) {
            homeActivity.bottomBarVisibility(z);
            return Unit.INSTANCE;
        }
        return null;
    }

    public final void openNotificationSettings() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", requireContext().getPackageName());
        } else {
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addCategory("android.intent.category.DEFAULT");
            String packageName = requireContext().getPackageName();
            intent.setData(Uri.parse("package:" + packageName));
        }
        requireContext().startActivity(intent);
    }

    public final boolean isNetworkDisabled() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        return baseActivity != null && baseActivity.isNetworkDisabled();
    }

    public final void initStatusBarColor(int i) {
        requireActivity().getWindow().setStatusBarColor(ContextCompat.getColor(requireContext(), i));
    }

    public final void showLoginDialog() {
        if (isClickAllowed()) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.core.common.base.BaseActivity");
            BaseActivity.showNeedLoginDialog$default((BaseActivity) requireActivity, false, 1, null);
        }
    }

    public final void showRegistrationDialog() {
        if (isClickAllowed()) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.core.common.base.BaseActivity");
            ((BaseActivity) requireActivity).showNeedLoginDialog(false);
        }
    }
}
