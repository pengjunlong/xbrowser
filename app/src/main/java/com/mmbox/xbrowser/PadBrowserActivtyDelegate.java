package com.mmbox.xbrowser;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.xbrowser.play.R;
import p000.ld;

/* loaded from: classes.dex */
public class PadBrowserActivtyDelegate extends BrowserActivityDelegate {
    public PadBrowserActivtyDelegate(BrowserActivity browserActivity) {
        super(browserActivity);
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    /* renamed from: E */
    public void mo695E(Bundle bundle) {
        m698H(R.layout.main_frame);
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: a */
    public void mo737a(ld ldVar, String str, boolean z) {
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate
    public void a0() {
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate, com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: b */
    public void mo717b(ld ldVar, String str, Bitmap bitmap) {
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate, com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: f */
    public void mo719f(ld ldVar, int i, boolean z) {
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate, com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: h */
    public void mo720h(ld ldVar, String str, boolean z) {
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate, com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: i */
    public boolean mo721i(ld ldVar, String str) {
        return false;
    }

    @Override // com.mmbox.xbrowser.BrowserActivityDelegate, com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: j */
    public void mo722j(ld ldVar, String str) {
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: k */
    public void mo738k(ld ldVar, int i, String str, String str2) {
    }

    @Override // com.mmbox.xbrowser.BrowserControllerListener
    /* renamed from: n */
    public void mo739n(ld ldVar, Bitmap bitmap, boolean z) {
    }
}
