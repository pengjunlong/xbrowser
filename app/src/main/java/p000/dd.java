package p000;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.mmbox.widget.messagebox.MessageBoxBase;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class dd {

    /* renamed from: c */
    public static dd f971c;

    /* renamed from: a */
    public FrameLayout f972a = null;

    /* renamed from: b */
    public MessageBoxBase f973b = null;

    /* renamed from: dd$a */
    public class RunnableC0234a implements Runnable {
        public RunnableC0234a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.this.m966a();
        }
    }

    /* renamed from: dd$b */
    public class RunnableC0235b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ MessageBoxBase.InterfaceC0102b f975a;

        public RunnableC0235b(MessageBoxBase.InterfaceC0102b interfaceC0102b) {
            this.f975a = interfaceC0102b;
        }

        @Override // java.lang.Runnable
        public void run() {
            dd.this.m966a();
            this.f975a.mo474b();
        }
    }

    /* renamed from: dd$c */
    public class AnimationAnimationListenerC0236c implements Animation.AnimationListener {

        /* renamed from: dd$c$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MessageBoxBase messageBoxBase = dd.this.f973b;
                if (messageBoxBase != null) {
                    messageBoxBase.m578a();
                    dd.this.f973b = null;
                }
            }
        }

        public AnimationAnimationListenerC0236c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            new Handler().post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: b */
    public static dd m965b() {
        if (f971c == null) {
            f971c = new dd();
        }
        return f971c;
    }

    /* renamed from: a */
    public void m966a() {
        MessageBoxBase messageBoxBase = this.f973b;
        if (messageBoxBase != null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(messageBoxBase.getContext(), R.anim.message_bar_dissmiss_anim);
            MessageBoxBase messageBoxBase2 = this.f973b;
            if (messageBoxBase2.f469m == 3) {
                loadAnimation = AnimationUtils.loadAnimation(messageBoxBase2.getContext(), R.anim.faid_out);
            }
            this.f973b.startAnimation(loadAnimation);
            loadAnimation.setAnimationListener(new AnimationAnimationListenerC0236c());
        }
    }

    /* renamed from: c */
    public boolean m967c() {
        MessageBoxBase messageBoxBase = this.f973b;
        if (messageBoxBase != null) {
            return messageBoxBase.m579b();
        }
        return false;
    }

    /* renamed from: d */
    public void m968d(FrameLayout frameLayout, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, MessageBoxBase.InterfaceC0102b interfaceC0102b, boolean z) {
        m969e(frameLayout, drawable, charSequence, charSequence2, charSequence3, interfaceC0102b, z, false);
    }

    /* renamed from: e */
    public void m969e(FrameLayout frameLayout, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, MessageBoxBase.InterfaceC0102b interfaceC0102b, boolean z, boolean z2) {
        FrameLayout frameLayout2;
        MessageBoxBase messageBoxBase;
        if (z && (frameLayout2 = this.f972a) != null && (messageBoxBase = this.f973b) != null) {
            frameLayout2.removeView(messageBoxBase);
        } else if (m967c()) {
            return;
        }
        this.f972a = frameLayout;
        int i = charSequence3 != null ? 2 : 1;
        if (charSequence.length() > 15) {
            i = 4;
        }
        ed edVar = new ed(this.f972a.getContext(), i);
        this.f973b = edVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 85;
        edVar.setLayoutParams(layoutParams);
        edVar.setOnActionListener(interfaceC0102b);
        edVar.m1061d(frameLayout, drawable, charSequence, charSequence2, charSequence3, z2);
    }

    /* renamed from: f */
    public void m970f(FrameLayout frameLayout, CharSequence charSequence, MessageBoxBase.InterfaceC0102b interfaceC0102b, boolean z) {
        m971g(frameLayout, charSequence, interfaceC0102b, false, z);
    }

    /* renamed from: g */
    public void m971g(FrameLayout frameLayout, CharSequence charSequence, MessageBoxBase.InterfaceC0102b interfaceC0102b, boolean z, boolean z2) {
        if (z) {
            new Handler().postDelayed(new RunnableC0234a(), 5000L);
        }
        m968d(frameLayout, null, charSequence, null, null, interfaceC0102b, z2);
    }

    /* renamed from: h */
    public void m972h(FrameLayout frameLayout, CharSequence charSequence, CharSequence charSequence2, MessageBoxBase.InterfaceC0102b interfaceC0102b) {
        if (m967c()) {
            return;
        }
        FrameLayout frameLayout2 = this.f972a;
        if (frameLayout2 != null) {
            frameLayout2.removeView(this.f973b);
        }
        this.f972a = frameLayout;
        ed edVar = new ed(frameLayout.getContext(), 3);
        this.f973b = edVar;
        int dimension = (int) this.f972a.getContext().getResources().getDimension(R.dimen.messagebox_bottom_margin);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 85;
        layoutParams.bottomMargin = dimension;
        edVar.setLayoutParams(layoutParams);
        edVar.setOnActionListener(interfaceC0102b);
        edVar.m1061d(frameLayout, null, charSequence, charSequence2, null, false);
        BrowserActivity.M0().r0().postDelayed(new RunnableC0235b(interfaceC0102b), 3000L);
    }

    /* renamed from: i */
    public void m973i(FrameLayout frameLayout, CharSequence charSequence, CharSequence charSequence2, MessageBoxBase.InterfaceC0102b interfaceC0102b, boolean z) {
        m968d(frameLayout, null, charSequence, charSequence2, null, interfaceC0102b, z);
    }
}
