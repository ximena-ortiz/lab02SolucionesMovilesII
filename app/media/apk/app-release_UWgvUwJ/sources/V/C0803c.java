package v;

import Z.g;
import Z.m;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.j;
import u2.l;
/* renamed from: v.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0803c extends j implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HiddenActivity f5851b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5852c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0803c(HiddenActivity hiddenActivity, int i3, int i4) {
        super(1);
        this.f5850a = i4;
        this.f5851b = hiddenActivity;
        this.f5852c = i3;
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        switch (this.f5850a) {
            case 0:
                HiddenActivity hiddenActivity = this.f5851b;
                g gVar = (g) obj;
                try {
                    hiddenActivity.f3363b = true;
                    hiddenActivity.startIntentSenderForResult(gVar.f2606a.getIntentSender(), this.f5852c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e3) {
                    ResultReceiver resultReceiver = hiddenActivity.f3362a;
                    i.b(resultReceiver);
                    hiddenActivity.a(resultReceiver, "GET_UNKNOWN", "During begin sign in, one tap ui intent sender failure: " + e3.getMessage());
                }
                return j2.i.f5311a;
            case 1:
                HiddenActivity hiddenActivity2 = this.f5851b;
                m mVar = (m) obj;
                try {
                    hiddenActivity2.f3363b = true;
                    hiddenActivity2.startIntentSenderForResult(mVar.f2617a.getIntentSender(), this.f5852c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e4) {
                    ResultReceiver resultReceiver2 = hiddenActivity2.f3362a;
                    i.b(resultReceiver2);
                    hiddenActivity2.a(resultReceiver2, "CREATE_UNKNOWN", "During save password, found UI intent sender failure: " + e4.getMessage());
                }
                return j2.i.f5311a;
            case 2:
                HiddenActivity hiddenActivity3 = this.f5851b;
                PendingIntent result = (PendingIntent) obj;
                i.e(result, "result");
                try {
                    hiddenActivity3.f3363b = true;
                    hiddenActivity3.startIntentSenderForResult(result.getIntentSender(), this.f5852c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e5) {
                    ResultReceiver resultReceiver3 = hiddenActivity3.f3362a;
                    i.b(resultReceiver3);
                    hiddenActivity3.a(resultReceiver3, "CREATE_UNKNOWN", "During public key credential, found IntentSender failure on public key creation: " + e5.getMessage());
                }
                return j2.i.f5311a;
            default:
                HiddenActivity hiddenActivity4 = this.f5851b;
                PendingIntent pendingIntent = (PendingIntent) obj;
                try {
                    hiddenActivity4.f3363b = true;
                    hiddenActivity4.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f5852c, null, 0, 0, 0, null);
                } catch (IntentSender.SendIntentException e6) {
                    ResultReceiver resultReceiver4 = hiddenActivity4.f3362a;
                    i.b(resultReceiver4);
                    hiddenActivity4.a(resultReceiver4, "GET_UNKNOWN", "During get sign-in intent, one tap ui intent sender failure: " + e6.getMessage());
                }
                return j2.i.f5311a;
        }
    }
}
