package b2;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* renamed from: b2.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0359o extends C0360p {
    public static final A1.b d;

    /* renamed from: e  reason: collision with root package name */
    public static final A1.b f3574e;

    /* renamed from: f  reason: collision with root package name */
    public static final A1.b f3575f;

    /* renamed from: g  reason: collision with root package name */
    public static final A1.b f3576g;

    /* renamed from: h  reason: collision with root package name */
    public static final A1.b f3577h;

    /* renamed from: i  reason: collision with root package name */
    public static final A1.b f3578i;

    /* renamed from: j  reason: collision with root package name */
    public static final Method f3579j;

    /* renamed from: k  reason: collision with root package name */
    public static final Method f3580k;

    /* renamed from: l  reason: collision with root package name */
    public static final Method f3581l;

    /* renamed from: m  reason: collision with root package name */
    public static final Method f3582m;

    /* renamed from: n  reason: collision with root package name */
    public static final Method f3583n;

    /* renamed from: o  reason: collision with root package name */
    public static final Method f3584o;

    /* renamed from: p  reason: collision with root package name */
    public static final Constructor f3585p;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Constructor<?> constructor;
        Logger logger = C0360p.f3586b;
        Class<?> cls = Boolean.TYPE;
        d = new A1.b((Object) null, (Object) "setUseSessionTickets", (Object) new Class[]{cls});
        f3574e = new A1.b((Object) null, (Object) "setHostname", (Object) new Class[]{String.class});
        f3575f = new A1.b((Object) byte[].class, (Object) "getAlpnSelectedProtocol", (Object) new Class[0]);
        f3576g = new A1.b((Object) null, (Object) "setAlpnProtocols", (Object) new Class[]{byte[].class});
        f3577h = new A1.b((Object) byte[].class, (Object) "getNpnSelectedProtocol", (Object) new Class[0]);
        f3578i = new A1.b((Object) null, (Object) "setNpnProtocols", (Object) new Class[]{byte[].class});
        try {
            method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method3 = SSLParameters.class.getMethod("getApplicationProtocols", null);
            } catch (ClassNotFoundException e3) {
                e = e3;
                method2 = null;
                method3 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f3581l = method;
                f3582m = method3;
                f3583n = method4;
                f3579j = method2;
                f3580k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                try {
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                } catch (ClassNotFoundException e4) {
                    e = e4;
                    logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    constructor = null;
                    f3584o = method6;
                    f3585p = constructor;
                } catch (NoSuchMethodException e5) {
                    e = e5;
                    logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    constructor = null;
                    f3584o = method6;
                    f3585p = constructor;
                }
                f3584o = method6;
                f3585p = constructor;
            } catch (NoSuchMethodException e6) {
                e = e6;
                method2 = null;
                method3 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f3581l = method;
                f3582m = method3;
                f3583n = method4;
                f3579j = method2;
                f3580k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f3584o = method6;
                f3585p = constructor;
            }
            try {
                method4 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                try {
                    Class<?> cls2 = Class.forName("android.net.ssl.SSLSockets");
                    method2 = cls2.getMethod("isSupportedSocket", SSLSocket.class);
                    try {
                        method5 = cls2.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                    } catch (ClassNotFoundException e7) {
                        e = e7;
                        logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                        f3581l = method;
                        f3582m = method3;
                        f3583n = method4;
                        f3579j = method2;
                        f3580k = method5;
                        method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                        f3584o = method6;
                        f3585p = constructor;
                    } catch (NoSuchMethodException e8) {
                        e = e8;
                        logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                        method5 = null;
                        f3581l = method;
                        f3582m = method3;
                        f3583n = method4;
                        f3579j = method2;
                        f3580k = method5;
                        method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                        f3584o = method6;
                        f3585p = constructor;
                    }
                } catch (ClassNotFoundException e9) {
                    e = e9;
                    method2 = null;
                } catch (NoSuchMethodException e10) {
                    e = e10;
                    method2 = null;
                }
            } catch (ClassNotFoundException e11) {
                e = e11;
                method2 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f3581l = method;
                f3582m = method3;
                f3583n = method4;
                f3579j = method2;
                f3580k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f3584o = method6;
                f3585p = constructor;
            } catch (NoSuchMethodException e12) {
                e = e12;
                method2 = null;
                method4 = null;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f3581l = method;
                f3582m = method3;
                f3583n = method4;
                f3579j = method2;
                f3580k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f3584o = method6;
                f3585p = constructor;
            }
        } catch (ClassNotFoundException e13) {
            e = e13;
            method = null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            method = null;
        }
        f3581l = method;
        f3582m = method3;
        f3583n = method4;
        f3579j = method2;
        f3580k = method5;
        try {
            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException e15) {
            e = e15;
            method6 = null;
        } catch (NoSuchMethodException e16) {
            e = e16;
            method6 = null;
        }
        f3584o = method6;
        f3585p = constructor;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    @Override // b2.C0360p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(javax.net.ssl.SSLSocket r9, java.lang.String r10, java.util.List r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C0359o.a(javax.net.ssl.SSLSocket, java.lang.String, java.util.List):void");
    }

    @Override // b2.C0360p
    public final String b(SSLSocket sSLSocket) {
        Logger logger = C0360p.f3586b;
        Method method = f3583n;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, null);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException(e3);
            } catch (InvocationTargetException e4) {
                if (e4.getTargetException() instanceof UnsupportedOperationException) {
                    logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                } else {
                    throw new RuntimeException(e4);
                }
            }
        }
        c2.j jVar = this.f3588a;
        if (jVar.e() == 1) {
            try {
                byte[] bArr = (byte[]) f3575f.Y(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, c2.m.f3854b);
                }
            } catch (Exception e5) {
                logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e5);
            }
        }
        if (jVar.e() != 3) {
            try {
                byte[] bArr2 = (byte[]) f3577h.Y(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, c2.m.f3854b);
                }
            } catch (Exception e6) {
                logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e6);
            }
        }
        return null;
    }

    @Override // b2.C0360p
    public final String d(SSLSocket sSLSocket, String str, List list) {
        String b3 = b(sSLSocket);
        if (b3 == null) {
            return super.d(sSLSocket, str, list);
        }
        return b3;
    }
}
