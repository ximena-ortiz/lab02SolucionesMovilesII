package com.google.android.gms.internal.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import m.h;
/* loaded from: classes.dex */
public final class zao extends h {
    @Deprecated
    public static Intent zaa(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i3;
        Intent registerReceiver;
        if (zan.zaa()) {
            if (true != zan.zaa()) {
                i3 = 0;
            } else {
                i3 = 2;
            }
            registerReceiver = context.registerReceiver(broadcastReceiver, intentFilter, i3);
            return registerReceiver;
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
