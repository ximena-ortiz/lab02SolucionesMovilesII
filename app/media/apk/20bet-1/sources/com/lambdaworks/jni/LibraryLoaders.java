package com.lambdaworks.jni;

import androidx.core.app.NotificationCompat;
/* loaded from: classes5.dex */
public class LibraryLoaders {
    public static LibraryLoader loader() {
        String property = System.getProperty("com.lambdaworks.jni.loader");
        if (property == null) {
            return System.getProperty("java.vm.specification.name").startsWith("Java") ? new JarLibraryLoader() : new SysLibraryLoader();
        } else if (property.equals(NotificationCompat.CATEGORY_SYSTEM)) {
            return new SysLibraryLoader();
        } else {
            if (property.equals("nil")) {
                return new NilLibraryLoader();
            }
            if (property.equals("jar")) {
                return new JarLibraryLoader();
            }
            throw new IllegalStateException("Illegal value for com.lambdaworks.jni.loader: " + property);
        }
    }
}
