package p000;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public interface ld extends mb {
    /* renamed from: C */
    void mo800C(int i);

    /* renamed from: F */
    void mo802F(String str);

    @Override // p000.mb
    /* renamed from: b */
    String mo810b();

    /* renamed from: c */
    boolean mo811c(MotionEvent motionEvent);

    /* renamed from: g */
    void mo813g();

    /* renamed from: h */
    boolean mo814h();

    /* renamed from: l */
    int mo817l();

    /* renamed from: m */
    void mo842m();

    /* renamed from: o */
    boolean mo819o(String str);

    void onConfigurationChanged(Configuration configuration);

    boolean onKeyDown(int i, KeyEvent keyEvent);

    /* renamed from: s */
    void mo821s();

    /* renamed from: t */
    void mo822t(Drawable drawable);

    /* renamed from: y */
    Drawable mo826y(int i);
}
