package M1;

import android.util.Log;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1044a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1045b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1046c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f1044a = i3;
        this.f1046c = obj;
        this.f1045b = obj2;
    }

    @Override // M1.e
    public final void a(ByteBuffer byteBuffer) {
        switch (this.f1044a) {
            case 0:
                A1.b bVar = (A1.b) this.f1046c;
                try {
                    ((c) this.f1045b).b(((l) bVar.f7c).b(byteBuffer));
                    return;
                } catch (RuntimeException e3) {
                    Log.e("BasicMessageChannel#" + ((String) bVar.f6b), "Failed to handle message reply", e3);
                    return;
                }
            default:
                A1.b bVar2 = (A1.b) this.f1046c;
                L1.i iVar = (L1.i) this.f1045b;
                try {
                    if (byteBuffer == null) {
                        iVar.getClass();
                    } else {
                        try {
                            iVar.c(((n) bVar2.f7c).f(byteBuffer));
                        } catch (j e4) {
                            iVar.a(e4.f1053b, e4.f1052a, e4.getMessage());
                        }
                    }
                    return;
                } catch (RuntimeException e5) {
                    Log.e("MethodChannel#" + ((String) bVar2.f6b), "Failed to handle method call result", e5);
                    return;
                }
        }
    }
}
