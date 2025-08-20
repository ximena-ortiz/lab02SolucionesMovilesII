package io.flutter.plugins.firebase.auth;

import O0.b;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import n1.C;
/* loaded from: classes.dex */
public class FlutterFirebaseAuthRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        return Collections.singletonList(C.j("flutter-fire-auth", "5.5.4"));
    }
}
