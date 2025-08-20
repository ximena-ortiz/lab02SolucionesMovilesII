package D;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final IntentFilter f342a;

    /* renamed from: b  reason: collision with root package name */
    public final BroadcastReceiver f343b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f344c;
    public boolean d;

    public b(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
        this.f342a = intentFilter;
        this.f343b = broadcastReceiver;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("Receiver{");
        sb.append(this.f343b);
        sb.append(" filter=");
        sb.append(this.f342a);
        if (this.d) {
            sb.append(" DEAD");
        }
        sb.append("}");
        return sb.toString();
    }
}
