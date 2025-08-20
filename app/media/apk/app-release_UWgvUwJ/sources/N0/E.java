package N0;

import M0.C0060j;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
public final class E implements OnSuccessListener, OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f1112b;

    public /* synthetic */ E(int i3, TaskCompletionSource taskCompletionSource) {
        this.f1111a = i3;
        this.f1112b = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        String message = exc.getMessage();
        Log.e("o", "Failed to get reCAPTCHA token with error [" + message + "]- calling backend without app verification");
        boolean z3 = exc instanceof C0060j;
        TaskCompletionSource taskCompletionSource = this.f1112b;
        if (z3 && ((C0060j) exc).f1016a.endsWith("UNAUTHORIZED_DOMAIN")) {
            taskCompletionSource.setException(exc);
        } else {
            taskCompletionSource.setResult(new G(null, null, null));
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f1111a) {
            case 0:
                this.f1112b.setResult(new G(null, null, (String) obj));
                return;
            default:
                this.f1112b.setResult(new G((String) obj, null, null));
                return;
        }
    }
}
