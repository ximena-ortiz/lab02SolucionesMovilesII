package io.flutter.plugins.firebase.firestore;

import O0.b;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import n1.C;
/* loaded from: classes.dex */
public class FlutterFirebaseFirestoreRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        return Collections.singletonList(C.j("flutter-fire-fst", "5.6.8"));
    }
}
