package P0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public static final j f1279a;

    /* renamed from: b  reason: collision with root package name */
    public static final Handler f1280b;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ j[] f1281c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, P0.j] */
    static {
        ?? r12 = new Enum("INSTANCE", 0);
        f1279a = r12;
        f1281c = new j[]{r12};
        f1280b = new Handler(Looper.getMainLooper());
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f1281c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f1280b.post(runnable);
    }
}
