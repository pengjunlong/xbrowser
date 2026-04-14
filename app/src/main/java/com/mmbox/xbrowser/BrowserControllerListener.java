package com.mmbox.xbrowser;

import android.graphics.Bitmap;
import p000.ld;

/* loaded from: classes.dex */
public interface BrowserControllerListener {
    /* renamed from: a */
    void mo737a(ld ldVar, String str, boolean z);

    /* renamed from: b */
    void mo717b(ld ldVar, String str, Bitmap bitmap);

    /* renamed from: c */
    void mo718c(ld ldVar);

    /* renamed from: f */
    void mo719f(ld ldVar, int i, boolean z);

    /* renamed from: h */
    void mo720h(ld ldVar, String str, boolean z);

    /* renamed from: i */
    boolean mo721i(ld ldVar, String str);

    /* renamed from: j */
    void mo722j(ld ldVar, String str);

    /* renamed from: k */
    void mo738k(ld ldVar, int i, String str, String str2);

    /* renamed from: n */
    void mo739n(ld ldVar, Bitmap bitmap, boolean z);

    /* renamed from: o */
    void mo723o();

    void onDownloadStart(String str, String str2, String str3, String str4, long j);
}
