package com.softlabs.bet20.architecture.core.common.base;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.skydoves.balloon.Balloon;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.userinfo.domain.user.domain.BanData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BaseDialogFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0007\b\u0016¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\r\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0002\u0010\u0012J\r\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fJ+\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ+\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001cJO\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0007\u0018\u00010!¢\u0006\u0002\u0010#J+\u0010$\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001a¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/base/BaseDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "contentLayoutId", "", "(I)V", "()V", "banUser", "", "banData", "Lcom/softlabs/userinfo/domain/user/domain/BanData;", "(Lcom/softlabs/userinfo/domain/user/domain/BanData;)Lkotlin/Unit;", "hideKeyboard", "()Lkotlin/Unit;", "isClickAllowed", "", "openBanDialog", "banType", "statusBarTransparent", "(IZ)Lkotlin/Unit;", "openCashOut", "showErrorBalloonSnack", "message", "duration", "Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;", "icon", "Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;", "(ILcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;)Lkotlin/Unit;", "", "(Ljava/lang/String;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;)Lkotlin/Unit;", "showSuccessBalloonSnack", "actionMessage", "Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$MessageResourceType;", "actionClick", "Lkotlin/Function1;", "Lcom/skydoves/balloon/Balloon;", "(ILcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$LengthOfBalloonSnack;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$BalloonIcon;Lcom/softlabs/bet20/architecture/core/view/snacks/BalloonSnack$MessageResourceType;Lkotlin/jvm/functions/Function1;)Lkotlin/Unit;", "showWarningBalloonSnack", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class BaseDialogFragment extends DialogFragment {
    public static final int $stable = 0;

    public BaseDialogFragment(int i) {
        super(i);
    }

    public BaseDialogFragment() {
    }

    public static /* synthetic */ Unit openBanDialog$default(BaseDialogFragment baseDialogFragment, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            return baseDialogFragment.openBanDialog(i, z);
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

    public final Unit hideKeyboard() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.hideKeyboard();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ Unit showSuccessBalloonSnack$default(BaseDialogFragment baseDialogFragment, int i, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, BalloonSnack.MessageResourceType messageResourceType, Function1 function1, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack2 = lengthOfBalloonSnack;
            if ((i2 & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.SUCCESS;
            }
            return baseDialogFragment.showSuccessBalloonSnack(i, lengthOfBalloonSnack2, balloonIcon, (i2 & 8) != 0 ? null : messageResourceType, (i2 & 16) != 0 ? null : function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSuccessBalloonSnack");
    }

    public final Unit showSuccessBalloonSnack(int i, BalloonSnack.LengthOfBalloonSnack duration, BalloonSnack.BalloonIcon icon, BalloonSnack.MessageResourceType messageResourceType, Function1<? super Balloon, Unit> function1) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(icon, "icon");
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.showSuccessBalloonSnack(new BalloonSnack.MessageResourceType.MessageId(i), messageResourceType, duration, icon, function1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* synthetic */ Unit showErrorBalloonSnack$default(BaseDialogFragment baseDialogFragment, int i, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i2 & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ERROR;
            }
            return baseDialogFragment.showErrorBalloonSnack(i, lengthOfBalloonSnack, balloonIcon);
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

    public static /* synthetic */ Unit showErrorBalloonSnack$default(BaseDialogFragment baseDialogFragment, String str, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ERROR;
            }
            return baseDialogFragment.showErrorBalloonSnack(str, lengthOfBalloonSnack, balloonIcon);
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

    public static /* synthetic */ Unit showWarningBalloonSnack$default(BaseDialogFragment baseDialogFragment, int i, BalloonSnack.LengthOfBalloonSnack lengthOfBalloonSnack, BalloonSnack.BalloonIcon balloonIcon, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                lengthOfBalloonSnack = BalloonSnack.LengthOfBalloonSnack.LONG;
            }
            if ((i2 & 4) != 0) {
                balloonIcon = BalloonSnack.BalloonIcon.ALERT_ROUND;
            }
            return baseDialogFragment.showWarningBalloonSnack(i, lengthOfBalloonSnack, balloonIcon);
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

    public final Unit openCashOut() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        if (baseActivity != null) {
            baseActivity.openCashOut();
            return Unit.INSTANCE;
        }
        return null;
    }

    public final boolean isClickAllowed() {
        FragmentActivity requireActivity = requireActivity();
        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
        return baseActivity != null && baseActivity.isClickAllowed();
    }
}
