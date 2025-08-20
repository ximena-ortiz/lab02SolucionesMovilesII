package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.InterfaceC0442d;
import com.google.android.gms.common.internal.InterfaceC0443e;
import com.google.android.gms.common.internal.InterfaceC0452n;
import e0.C0539c;
import java.util.Set;
/* loaded from: classes.dex */
public interface g extends b {
    void connect(InterfaceC0442d interfaceC0442d);

    void disconnect();

    void disconnect(String str);

    C0539c[] getAvailableFeatures();

    String getEndpointPackageName();

    String getLastDisconnectMessage();

    int getMinApkVersion();

    void getRemoteService(InterfaceC0452n interfaceC0452n, Set set);

    Set getScopesForConnectionlessNonSignIn();

    boolean isConnected();

    boolean isConnecting();

    void onUserSignOut(InterfaceC0443e interfaceC0443e);

    boolean requiresGooglePlayServices();

    boolean requiresSignIn();
}
