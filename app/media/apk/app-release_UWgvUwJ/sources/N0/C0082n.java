package N0;

import android.content.Context;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
/* renamed from: N0.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0082n implements OnFailureListener, OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1172a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f1173b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f1174c;

    public /* synthetic */ C0082n(TaskCompletionSource taskCompletionSource, Context context, int i3) {
        this.f1172a = i3;
        this.f1173b = taskCompletionSource;
        this.f1174c = context;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        switch (this.f1172a) {
            case 0:
                this.f1173b.setException(exc);
                B.b.e(this.f1174c);
                return;
            case 1:
                this.f1173b.setException(exc);
                B.b.e(this.f1174c);
                return;
            default:
                this.f1173b.setException(exc);
                B.b.e(this.f1174c);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public /* synthetic */ void onSuccess(Object obj) {
        switch (this.f1172a) {
            case 2:
                this.f1173b.setResult((O) obj);
                B.b.e(this.f1174c);
                return;
            case 3:
            default:
                this.f1173b.setResult((O) obj);
                B.b.e(this.f1174c);
                return;
            case 4:
                this.f1173b.setResult((O) obj);
                B.b.e(this.f1174c);
                return;
        }
    }
}
