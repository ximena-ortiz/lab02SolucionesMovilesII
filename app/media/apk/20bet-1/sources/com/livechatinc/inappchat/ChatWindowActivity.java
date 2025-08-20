package com.livechatinc.inappchat;

import android.app.FragmentTransaction;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import java.util.HashSet;
/* loaded from: classes5.dex */
public final class ChatWindowActivity extends FragmentActivity {
    private static final HashSet<String> DEFINED_KEYS;

    static {
        HashSet<String> hashSet = new HashSet<>();
        DEFINED_KEYS = hashSet;
        hashSet.add(ChatWindowConfiguration.KEY_LICENCE_NUMBER);
        hashSet.add(ChatWindowConfiguration.KEY_GROUP_ID);
        hashSet.add(ChatWindowConfiguration.KEY_VISITOR_NAME);
        hashSet.add(ChatWindowConfiguration.KEY_VISITOR_EMAIL);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        String str3;
        super.onCreate(bundle);
        getWindow().requestFeature(1);
        LinearLayout linearLayout = new LinearLayout(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(101);
        linearLayout.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        setContentView(linearLayout);
        HashMap hashMap = new HashMap();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String valueOf = String.valueOf(extras.get(ChatWindowConfiguration.KEY_LICENCE_NUMBER));
            str2 = String.valueOf(extras.get(ChatWindowConfiguration.KEY_GROUP_ID));
            str3 = extras.containsKey(ChatWindowConfiguration.KEY_VISITOR_NAME) ? String.valueOf(extras.get(ChatWindowConfiguration.KEY_VISITOR_NAME)) : null;
            r2 = extras.containsKey(ChatWindowConfiguration.KEY_VISITOR_EMAIL) ? String.valueOf(extras.get(ChatWindowConfiguration.KEY_VISITOR_EMAIL)) : null;
            for (String str4 : extras.keySet()) {
                if (!DEFINED_KEYS.contains(str4)) {
                    hashMap.put(str4, String.valueOf(extras.get(str4)));
                }
            }
            str = r2;
            r2 = valueOf;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        beginTransaction.replace(101, ChatWindowFragment.newInstance(r2, str2, str3, str, hashMap));
        beginTransaction.commit();
    }
}
