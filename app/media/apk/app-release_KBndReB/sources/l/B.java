package l;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;
/* loaded from: classes.dex */
public final class B {

    /* renamed from: c  reason: collision with root package name */
    public static String f5356c;

    /* renamed from: f  reason: collision with root package name */
    public static ServiceConnectionC0608A f5358f;

    /* renamed from: a  reason: collision with root package name */
    public final NotificationManager f5359a;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f5355b = new Object();
    public static HashSet d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    public static final Object f5357e = new Object();

    public B(Context context) {
        this.f5359a = (NotificationManager) context.getSystemService("notification");
    }
}
