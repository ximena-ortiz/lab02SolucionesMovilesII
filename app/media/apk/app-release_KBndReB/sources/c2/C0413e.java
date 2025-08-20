package c2;

import java.security.PrivilegedExceptionAction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* renamed from: c2.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0413e implements PrivilegedExceptionAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3823a;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        switch (this.f3823a) {
            case 0:
                return SSLEngine.class.getMethod("getApplicationProtocol", null);
            case 1:
                return SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            default:
                return SSLSocket.class.getMethod("getApplicationProtocol", null);
        }
    }
}
