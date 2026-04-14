package com.mmbox.widget.messagebox;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class MessageBoxBase extends FrameLayout {

    /* renamed from: a */
    public long f457a;

    /* renamed from: b */
    public float f458b;

    /* renamed from: c */
    public float f459c;

    /* renamed from: d */
    public boolean f460d;

    /* renamed from: e */
    public int f461e;

    /* renamed from: f */
    public VelocityTracker f462f;

    /* renamed from: g */
    public View f463g;

    /* renamed from: h */
    public boolean f464h;

    /* renamed from: i */
    public int f465i;

    /* renamed from: j */
    public int f466j;

    /* renamed from: k */
    public int f467k;

    /* renamed from: l */
    public int f468l;

    /* renamed from: m */
    public int f469m;

    /* renamed from: n */
    public boolean f470n;

    /* renamed from: o */
    public InterfaceC0102b f471o;

    /* renamed from: com.mmbox.widget.messagebox.MessageBoxBase$a */
    public class C0101a extends AnimatorListenerAdapter {
        public C0101a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC0102b interfaceC0102b = MessageBoxBase.this.f471o;
            if (interfaceC0102b != null) {
                interfaceC0102b.mo474b();
            }
            MessageBoxBase.this.m578a();
        }
    }

    /* renamed from: com.mmbox.widget.messagebox.MessageBoxBase$b */
    public interface InterfaceC0102b {
        /* renamed from: a */
        void mo473a();

        /* renamed from: b */
        void mo474b();

        void onDismiss();
    }

    public MessageBoxBase(Context context) {
        super(context);
        this.f465i = 1;
        this.f470n = false;
        setId(4672);
        this.f457a = context.getResources().getInteger(R.integer.config_shortAnimTime);
    }

    /* renamed from: a */
    public void m578a() {
        FrameLayout frameLayout = (FrameLayout) getTag();
        if (frameLayout != null) {
            frameLayout.removeView(this);
        }
        InterfaceC0102b interfaceC0102b = this.f471o;
        if (interfaceC0102b != null) {
            interfaceC0102b.onDismiss();
        }
        this.f470n = false;
    }

    /* renamed from: b */
    public boolean m579b() {
        return this.f470n;
    }

    /* renamed from: c */
    public void m580c(FrameLayout frameLayout) {
        Context context;
        int i;
        frameLayout.removeView(this);
        setTag(frameLayout);
        if (this.f469m == 3) {
            context = getContext();
            i = com.xbrowser.play.R.anim.faid_in;
        } else {
            context = getContext();
            i = com.xbrowser.play.R.anim.message_bar_show_anim;
        }
        setAnimation(AnimationUtils.loadAnimation(context, i));
        frameLayout.addView(this);
        this.f470n = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r10.f460d != false) goto L20;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        View view;
        if (this.f465i < 2) {
            this.f465i = getWidth();
        }
        this.f463g = this;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.f464h) {
                return false;
            }
            if (this.f463g != null) {
                this.f458b = motionEvent.getRawX();
                this.f459c = motionEvent.getRawY();
                VelocityTracker obtain = VelocityTracker.obtain();
                this.f462f = obtain;
                obtain.addMovement(motionEvent);
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.f462f;
                if (velocityTracker != null && !this.f464h) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - this.f458b;
                    float rawY = motionEvent.getRawY() - this.f459c;
                    if (Math.abs(rawX) > this.f468l && Math.abs(rawY) < Math.abs(rawX) / 2.0f) {
                        this.f460d = true;
                        this.f461e = rawX > 0.0f ? this.f468l : -this.f468l;
                        MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                        obtain2.setAction((motionEvent.getActionIndex() << 8) | 3);
                        obtain2.recycle();
                    }
                    if (this.f460d) {
                        this.f463g.setTranslationX(rawX - this.f461e);
                        this.f463g.setAlpha(Math.max(0.0f, Math.min(1.0f, 1.0f - ((Math.abs(rawX) * 2.0f) / this.f465i))));
                        return true;
                    }
                }
            } else if (actionMasked == 3 && this.f462f != null) {
                view = this.f463g;
                if (view != null) {
                }
                this.f462f.recycle();
                this.f462f = null;
                this.f458b = 0.0f;
                this.f459c = 0.0f;
                this.f463g = null;
                this.f460d = false;
            }
            return true;
        }
        if (this.f462f != null) {
            float rawX2 = motionEvent.getRawX() - this.f458b;
            this.f462f.addMovement(motionEvent);
            this.f462f.computeCurrentVelocity(1000);
            float xVelocity = this.f462f.getXVelocity();
            float abs = Math.abs(xVelocity);
            float abs2 = Math.abs(this.f462f.getYVelocity());
            if (Math.abs(rawX2) <= this.f465i / 4 || !this.f460d) {
                if (this.f466j > abs || abs > this.f467k || abs2 >= abs || !this.f460d) {
                    z = false;
                } else {
                    z = ((xVelocity > 0.0f ? 1 : (xVelocity == 0.0f ? 0 : -1)) < 0) == ((rawX2 > 0.0f ? 1 : (rawX2 == 0.0f ? 0 : -1)) < 0);
                    if (this.f462f.getXVelocity() > 0.0f) {
                        z2 = true;
                    }
                }
                z2 = false;
            } else {
                z2 = rawX2 > 0.0f;
                z = true;
            }
            if (z) {
                this.f463g.animate().translationX(z2 ? this.f465i : -this.f465i).alpha(0.0f).setDuration(this.f457a).setListener(new C0101a());
                this.f462f.recycle();
                this.f462f = null;
                this.f458b = 0.0f;
                this.f459c = 0.0f;
                this.f463g = null;
                this.f460d = false;
            } else {
                view = this.f463g;
                view.animate().translationX(0.0f).alpha(1.0f).setDuration(this.f457a).setListener(null);
                this.f462f.recycle();
                this.f462f = null;
                this.f458b = 0.0f;
                this.f459c = 0.0f;
                this.f463g = null;
                this.f460d = false;
            }
        }
        return true;
    }

    public void setOnActionListener(InterfaceC0102b interfaceC0102b) {
        this.f471o = interfaceC0102b;
    }
}
