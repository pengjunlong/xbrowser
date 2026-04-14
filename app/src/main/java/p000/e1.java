package p000;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public class e1 {

    /* renamed from: a */
    public final InterfaceC0279a f1119a;

    /* renamed from: e1$a */
    public interface InterfaceC0279a {
        /* renamed from: c */
        boolean mo1020c(MotionEvent motionEvent);
    }

    /* renamed from: e1$b */
    public static class C0280b implements InterfaceC0279a {

        /* renamed from: v */
        public static final int f1120v = ViewConfiguration.getLongPressTimeout();

        /* renamed from: w */
        public static final int f1121w = ViewConfiguration.getTapTimeout();

        /* renamed from: x */
        public static final int f1122x = ViewConfiguration.getDoubleTapTimeout();

        /* renamed from: a */
        public int f1123a;

        /* renamed from: b */
        public int f1124b;

        /* renamed from: c */
        public int f1125c;

        /* renamed from: d */
        public int f1126d;

        /* renamed from: e */
        public final Handler f1127e;

        /* renamed from: f */
        public final GestureDetector.OnGestureListener f1128f;

        /* renamed from: g */
        public GestureDetector.OnDoubleTapListener f1129g;

        /* renamed from: h */
        public boolean f1130h;

        /* renamed from: i */
        public boolean f1131i;

        /* renamed from: j */
        public boolean f1132j;

        /* renamed from: k */
        public boolean f1133k;

        /* renamed from: l */
        public boolean f1134l;

        /* renamed from: m */
        public MotionEvent f1135m;

        /* renamed from: n */
        public MotionEvent f1136n;

        /* renamed from: o */
        public boolean f1137o;

        /* renamed from: p */
        public float f1138p;

        /* renamed from: q */
        public float f1139q;

        /* renamed from: r */
        public float f1140r;

        /* renamed from: s */
        public float f1141s;

        /* renamed from: t */
        public boolean f1142t;

        /* renamed from: u */
        public VelocityTracker f1143u;

        /* renamed from: e1$b$a */
        public class a extends Handler {
            public a() {
            }

            public a(Handler handler) {
                super(handler.getLooper());
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    C0280b.this.f1128f.onShowPress(C0280b.this.f1135m);
                    return;
                }
                if (i == 2) {
                    C0280b.this.m1029j();
                    return;
                }
                if (i != 3) {
                    throw new RuntimeException("Unknown message " + message);
                }
                if (C0280b.this.f1129g != null) {
                    if (C0280b.this.f1130h) {
                        C0280b.this.f1131i = true;
                    } else {
                        C0280b.this.f1129g.onSingleTapConfirmed(C0280b.this.f1135m);
                    }
                }
            }
        }

        public C0280b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            if (handler != null) {
                this.f1127e = new a(handler);
            } else {
                this.f1127e = new a();
            }
            this.f1128f = onGestureListener;
            if (onGestureListener instanceof GestureDetector.OnDoubleTapListener) {
                m1032m((GestureDetector.OnDoubleTapListener) onGestureListener);
            }
            m1030k(context);
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x021f  */
        @Override // p000.e1.InterfaceC0279a
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo1020c(MotionEvent motionEvent) {
            boolean z;
            MotionEvent motionEvent2;
            MotionEvent motionEvent3;
            boolean onFling;
            GestureDetector.OnDoubleTapListener onDoubleTapListener;
            int action = motionEvent.getAction();
            if (this.f1143u == null) {
                this.f1143u = VelocityTracker.obtain();
            }
            this.f1143u.addMovement(motionEvent);
            int i = action & 255;
            boolean z2 = i == 6;
            int m2214b = z2 ? m1.m2214b(motionEvent) : -1;
            int m2215c = m1.m2215c(motionEvent);
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i2 = 0; i2 < m2215c; i2++) {
                if (m2214b != i2) {
                    f += m1.m2217e(motionEvent, i2);
                    f2 += m1.m2218f(motionEvent, i2);
                }
            }
            float f3 = z2 ? m2215c - 1 : m2215c;
            float f4 = f / f3;
            float f5 = f2 / f3;
            if (i == 0) {
                if (this.f1129g != null) {
                    boolean hasMessages = this.f1127e.hasMessages(3);
                    if (hasMessages) {
                        this.f1127e.removeMessages(3);
                    }
                    MotionEvent motionEvent4 = this.f1135m;
                    if (motionEvent4 != null && (motionEvent3 = this.f1136n) != null && hasMessages && m1031l(motionEvent4, motionEvent3, motionEvent)) {
                        this.f1137o = true;
                        z = this.f1129g.onDoubleTap(this.f1135m) | false | this.f1129g.onDoubleTapEvent(motionEvent);
                        this.f1138p = f4;
                        this.f1140r = f4;
                        this.f1139q = f5;
                        this.f1141s = f5;
                        motionEvent2 = this.f1135m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f1135m = MotionEvent.obtain(motionEvent);
                        this.f1133k = true;
                        this.f1134l = true;
                        this.f1130h = true;
                        this.f1132j = false;
                        this.f1131i = false;
                        if (this.f1142t) {
                            this.f1127e.removeMessages(2);
                            this.f1127e.sendEmptyMessageAtTime(2, this.f1135m.getDownTime() + f1121w + f1120v);
                        }
                        this.f1127e.sendEmptyMessageAtTime(1, this.f1135m.getDownTime() + f1121w);
                        return z | this.f1128f.onDown(motionEvent);
                    }
                    this.f1127e.sendEmptyMessageDelayed(3, f1122x);
                }
                z = false;
                this.f1138p = f4;
                this.f1140r = f4;
                this.f1139q = f5;
                this.f1141s = f5;
                motionEvent2 = this.f1135m;
                if (motionEvent2 != null) {
                }
                this.f1135m = MotionEvent.obtain(motionEvent);
                this.f1133k = true;
                this.f1134l = true;
                this.f1130h = true;
                this.f1132j = false;
                this.f1131i = false;
                if (this.f1142t) {
                }
                this.f1127e.sendEmptyMessageAtTime(1, this.f1135m.getDownTime() + f1121w);
                return z | this.f1128f.onDown(motionEvent);
            }
            if (i == 1) {
                this.f1130h = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                if (this.f1137o) {
                    onFling = this.f1129g.onDoubleTapEvent(motionEvent) | false;
                } else {
                    if (this.f1132j) {
                        this.f1127e.removeMessages(3);
                        this.f1132j = false;
                    } else if (this.f1133k) {
                        boolean onSingleTapUp = this.f1128f.onSingleTapUp(motionEvent);
                        if (this.f1131i && (onDoubleTapListener = this.f1129g) != null) {
                            onDoubleTapListener.onSingleTapConfirmed(motionEvent);
                        }
                        onFling = onSingleTapUp;
                    } else {
                        VelocityTracker velocityTracker = this.f1143u;
                        int m2216d = m1.m2216d(motionEvent, 0);
                        velocityTracker.computeCurrentVelocity(1000, this.f1126d);
                        float m2763b = q1.m2763b(velocityTracker, m2216d);
                        float m2762a = q1.m2762a(velocityTracker, m2216d);
                        if (Math.abs(m2763b) > this.f1125c || Math.abs(m2762a) > this.f1125c) {
                            onFling = this.f1128f.onFling(this.f1135m, motionEvent, m2762a, m2763b);
                        }
                    }
                    onFling = false;
                }
                MotionEvent motionEvent5 = this.f1136n;
                if (motionEvent5 != null) {
                    motionEvent5.recycle();
                }
                this.f1136n = obtain;
                VelocityTracker velocityTracker2 = this.f1143u;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f1143u = null;
                }
                this.f1137o = false;
                this.f1131i = false;
                this.f1127e.removeMessages(1);
                this.f1127e.removeMessages(2);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        m1027h();
                        return false;
                    }
                    if (i == 5) {
                        this.f1138p = f4;
                        this.f1140r = f4;
                        this.f1139q = f5;
                        this.f1141s = f5;
                        m1028i();
                        return false;
                    }
                    if (i != 6) {
                        return false;
                    }
                    this.f1138p = f4;
                    this.f1140r = f4;
                    this.f1139q = f5;
                    this.f1141s = f5;
                    this.f1143u.computeCurrentVelocity(1000, this.f1126d);
                    int m2214b2 = m1.m2214b(motionEvent);
                    int m2216d2 = m1.m2216d(motionEvent, m2214b2);
                    float m2762a2 = q1.m2762a(this.f1143u, m2216d2);
                    float m2763b2 = q1.m2763b(this.f1143u, m2216d2);
                    for (int i3 = 0; i3 < m2215c; i3++) {
                        if (i3 != m2214b2) {
                            int m2216d3 = m1.m2216d(motionEvent, i3);
                            if ((q1.m2762a(this.f1143u, m2216d3) * m2762a2) + (q1.m2763b(this.f1143u, m2216d3) * m2763b2) < 0.0f) {
                                this.f1143u.clear();
                                return false;
                            }
                        }
                    }
                    return false;
                }
                if (this.f1132j) {
                    return false;
                }
                float f6 = this.f1138p - f4;
                float f7 = this.f1139q - f5;
                if (this.f1137o) {
                    return false | this.f1129g.onDoubleTapEvent(motionEvent);
                }
                if (!this.f1133k) {
                    if (Math.abs(f6) < 1.0f && Math.abs(f7) < 1.0f) {
                        return false;
                    }
                    boolean onScroll = this.f1128f.onScroll(this.f1135m, motionEvent, f6, f7);
                    this.f1138p = f4;
                    this.f1139q = f5;
                    return onScroll;
                }
                int i4 = (int) (f4 - this.f1140r);
                int i5 = (int) (f5 - this.f1141s);
                int i6 = (i4 * i4) + (i5 * i5);
                if (i6 > this.f1123a) {
                    onFling = this.f1128f.onScroll(this.f1135m, motionEvent, f6, f7);
                    this.f1138p = f4;
                    this.f1139q = f5;
                    this.f1133k = false;
                    this.f1127e.removeMessages(3);
                    this.f1127e.removeMessages(1);
                    this.f1127e.removeMessages(2);
                } else {
                    onFling = false;
                }
                if (i6 > this.f1123a) {
                    this.f1134l = false;
                }
            }
            return onFling;
        }

        /* renamed from: h */
        public final void m1027h() {
            this.f1127e.removeMessages(1);
            this.f1127e.removeMessages(2);
            this.f1127e.removeMessages(3);
            this.f1143u.recycle();
            this.f1143u = null;
            this.f1137o = false;
            this.f1130h = false;
            this.f1133k = false;
            this.f1134l = false;
            this.f1131i = false;
            if (this.f1132j) {
                this.f1132j = false;
            }
        }

        /* renamed from: i */
        public final void m1028i() {
            this.f1127e.removeMessages(1);
            this.f1127e.removeMessages(2);
            this.f1127e.removeMessages(3);
            this.f1137o = false;
            this.f1133k = false;
            this.f1134l = false;
            this.f1131i = false;
            if (this.f1132j) {
                this.f1132j = false;
            }
        }

        /* renamed from: j */
        public final void m1029j() {
            this.f1127e.removeMessages(3);
            this.f1131i = false;
            this.f1132j = true;
            this.f1128f.onLongPress(this.f1135m);
        }

        /* renamed from: k */
        public final void m1030k(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            }
            if (this.f1128f == null) {
                throw new IllegalArgumentException("OnGestureListener must not be null");
            }
            this.f1142t = true;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
            int scaledDoubleTapSlop = viewConfiguration.getScaledDoubleTapSlop();
            this.f1125c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f1126d = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f1123a = scaledTouchSlop * scaledTouchSlop;
            this.f1124b = scaledDoubleTapSlop * scaledDoubleTapSlop;
        }

        /* renamed from: l */
        public final boolean m1031l(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3) {
            if (!this.f1134l || motionEvent3.getEventTime() - motionEvent2.getEventTime() > f1122x) {
                return false;
            }
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            return (x * x) + (y * y) < this.f1124b;
        }

        /* renamed from: m */
        public void m1032m(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
            this.f1129g = onDoubleTapListener;
        }
    }

    /* renamed from: e1$c */
    public static class C0281c implements InterfaceC0279a {

        /* renamed from: a */
        public final GestureDetector f1145a;

        public C0281c(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f1145a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // p000.e1.InterfaceC0279a
        /* renamed from: c */
        public boolean mo1020c(MotionEvent motionEvent) {
            return this.f1145a.onTouchEvent(motionEvent);
        }
    }

    public e1(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public e1(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f1119a = Build.VERSION.SDK_INT > 17 ? new C0281c(context, onGestureListener, handler) : new C0280b(context, onGestureListener, handler);
    }

    /* renamed from: a */
    public boolean m1019a(MotionEvent motionEvent) {
        return this.f1119a.mo1020c(motionEvent);
    }
}
