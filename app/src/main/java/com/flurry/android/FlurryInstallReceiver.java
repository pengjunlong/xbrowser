package com.flurry.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.m4;
import p000.v4;
import p000.v5;

/* loaded from: classes.dex */
public final class FlurryInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        v4.m3280c(4, "FlurryInstallReceiver", "Received an Install notification of " + intent.getAction());
        String string = intent.getExtras().getString("referrer");
        v4.m3280c(4, "FlurryInstallReceiver", "Received an Install referrer of ".concat(String.valueOf(string)));
        if (string == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            v4.m3280c(5, "FlurryInstallReceiver", "referrer is null");
            return;
        }
        if (!string.contains("=")) {
            v4.m3280c(4, "FlurryInstallReceiver", "referrer is before decoding: ".concat(String.valueOf(string)));
            string = v5.m3302j(string);
            v4.m3280c(4, "FlurryInstallReceiver", "referrer is: ".concat(String.valueOf(string)));
        }
        new m4(context).m2225b(string);
    }
}
