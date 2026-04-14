package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class gd extends Drawable implements Animatable {

    /* renamed from: m */
    public static final Interpolator f1471m = new LinearInterpolator();

    /* renamed from: n */
    public static final Interpolator f1472n = new f2();

    /* renamed from: c */
    public final C0334d f1475c;

    /* renamed from: d */
    public float f1476d;

    /* renamed from: e */
    public Resources f1477e;

    /* renamed from: f */
    public View f1478f;

    /* renamed from: g */
    public Animation f1479g;

    /* renamed from: h */
    public float f1480h;

    /* renamed from: i */
    public double f1481i;

    /* renamed from: j */
    public double f1482j;

    /* renamed from: k */
    public boolean f1483k;

    /* renamed from: a */
    public final int[] f1473a = {-16777216};

    /* renamed from: b */
    public final ArrayList<Animation> f1474b = new ArrayList<>();

    /* renamed from: l */
    public final Drawable.Callback f1484l = new C0333c();

    /* renamed from: gd$a */
    public class C0331a extends Animation {

        /* renamed from: a */
        public final /* synthetic */ C0334d f1485a;

        public C0331a(C0334d c0334d) {
            this.f1485a = c0334d;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            if (gd.this.f1483k) {
                gd.this.m1282i(f, this.f1485a);
                return;
            }
            float m1284k = gd.this.m1284k(this.f1485a);
            float m1311j = this.f1485a.m1311j();
            float m1313l = this.f1485a.m1313l();
            float m1312k = this.f1485a.m1312k();
            gd.this.m1294v(f, this.f1485a);
            if (f <= 0.5f) {
                this.f1485a.m1299D(m1313l + ((0.8f - m1284k) * gd.f1472n.getInterpolation(f / 0.5f)));
            }
            if (f > 0.5f) {
                this.f1485a.m1327z(m1311j + ((0.8f - m1284k) * gd.f1472n.getInterpolation((f - 0.5f) / 0.5f)));
            }
            this.f1485a.m1297B(m1312k + (0.25f * f));
            gd.this.m1289q((f * 216.0f) + ((gd.this.f1480h / 5.0f) * 1080.0f));
        }
    }

    /* renamed from: gd$b */
    public class AnimationAnimationListenerC0332b implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ C0334d f1487a;

        public AnimationAnimationListenerC0332b(C0334d c0334d) {
            this.f1487a = c0334d;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            this.f1487a.m1301F();
            this.f1487a.m1315n();
            C0334d c0334d = this.f1487a;
            c0334d.m1299D(c0334d.m1306e());
            if (!gd.this.f1483k) {
                gd gdVar = gd.this;
                gdVar.f1480h = (gdVar.f1480h + 1.0f) % 5.0f;
            } else {
                gd.this.f1483k = false;
                animation.setDuration(1332L);
                this.f1487a.m1298C(false);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            gd.this.f1480h = 0.0f;
        }
    }

    /* renamed from: gd$c */
    public class C0333c implements Drawable.Callback {
        public C0333c() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            gd.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            gd.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            gd.this.unscheduleSelf(runnable);
        }
    }

    /* renamed from: gd$d */
    public static class C0334d {

        /* renamed from: d */
        public final Drawable.Callback f1493d;

        /* renamed from: j */
        public int[] f1499j;

        /* renamed from: k */
        public int f1500k;

        /* renamed from: l */
        public float f1501l;

        /* renamed from: m */
        public float f1502m;

        /* renamed from: n */
        public float f1503n;

        /* renamed from: o */
        public boolean f1504o;

        /* renamed from: p */
        public Path f1505p;

        /* renamed from: q */
        public float f1506q;

        /* renamed from: r */
        public double f1507r;

        /* renamed from: s */
        public int f1508s;

        /* renamed from: t */
        public int f1509t;

        /* renamed from: u */
        public int f1510u;

        /* renamed from: w */
        public int f1512w;

        /* renamed from: x */
        public int f1513x;

        /* renamed from: a */
        public final RectF f1490a = new RectF();

        /* renamed from: b */
        public final Paint f1491b = new Paint();

        /* renamed from: c */
        public final Paint f1492c = new Paint();

        /* renamed from: e */
        public float f1494e = 0.0f;

        /* renamed from: f */
        public float f1495f = 0.0f;

        /* renamed from: g */
        public float f1496g = 0.0f;

        /* renamed from: h */
        public float f1497h = 5.0f;

        /* renamed from: i */
        public float f1498i = 2.5f;

        /* renamed from: v */
        public final Paint f1511v = new Paint();

        public C0334d(Drawable.Callback callback) {
            this.f1493d = callback;
            this.f1491b.setStrokeCap(Paint.Cap.SQUARE);
            this.f1491b.setAntiAlias(true);
            this.f1491b.setStyle(Paint.Style.STROKE);
            this.f1492c.setStyle(Paint.Style.FILL);
            this.f1492c.setAntiAlias(true);
        }

        /* renamed from: A */
        public void m1296A(int i, int i2) {
            double ceil;
            float min = Math.min(i, i2);
            double d = this.f1507r;
            if (d <= 0.0d || min < 0.0f) {
                ceil = Math.ceil(this.f1497h / 2.0f);
            } else {
                double d2 = min / 2.0f;
                Double.isNaN(d2);
                ceil = d2 - d;
            }
            this.f1498i = (float) ceil;
        }

        /* renamed from: B */
        public void m1297B(float f) {
            this.f1496g = f;
            m1316o();
        }

        /* renamed from: C */
        public void m1298C(boolean z) {
            if (this.f1504o != z) {
                this.f1504o = z;
                m1316o();
            }
        }

        /* renamed from: D */
        public void m1299D(float f) {
            this.f1494e = f;
            m1316o();
        }

        /* renamed from: E */
        public void m1300E(float f) {
            this.f1497h = f;
            this.f1491b.setStrokeWidth(f);
            m1316o();
        }

        /* renamed from: F */
        public void m1301F() {
            this.f1501l = this.f1494e;
            this.f1502m = this.f1495f;
            this.f1503n = this.f1496g;
        }

        /* renamed from: a */
        public void m1302a(Canvas canvas, Rect rect) {
            RectF rectF = this.f1490a;
            rectF.set(rect);
            float f = this.f1498i;
            rectF.inset(f, f);
            float f2 = this.f1494e;
            float f3 = this.f1496g;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f1495f + f3) * 360.0f) - f4;
            this.f1491b.setColor(this.f1513x);
            canvas.drawArc(rectF, f4, f5, false, this.f1491b);
            m1303b(canvas, f4, f5, rect);
            if (this.f1510u < 255) {
                this.f1511v.setColor(this.f1512w);
                this.f1511v.setAlpha(255 - this.f1510u);
                canvas.drawCircle(rect.exactCenterX(), rect.exactCenterY(), rect.width() / 2.0f, this.f1511v);
            }
        }

        /* renamed from: b */
        public final void m1303b(Canvas canvas, float f, float f2, Rect rect) {
            if (this.f1504o) {
                Path path = this.f1505p;
                if (path == null) {
                    Path path2 = new Path();
                    this.f1505p = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.f1498i) / 2.0f) * this.f1506q;
                double cos = this.f1507r * Math.cos(0.0d);
                double exactCenterX = rect.exactCenterX();
                Double.isNaN(exactCenterX);
                float f4 = (float) (cos + exactCenterX);
                double sin = this.f1507r * Math.sin(0.0d);
                double exactCenterY = rect.exactCenterY();
                Double.isNaN(exactCenterY);
                float f5 = (float) (sin + exactCenterY);
                this.f1505p.moveTo(0.0f, 0.0f);
                this.f1505p.lineTo(this.f1508s * this.f1506q, 0.0f);
                Path path3 = this.f1505p;
                float f6 = this.f1508s;
                float f7 = this.f1506q;
                path3.lineTo((f6 * f7) / 2.0f, this.f1509t * f7);
                this.f1505p.offset(f4 - f3, f5);
                this.f1505p.close();
                this.f1492c.setColor(this.f1513x);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.f1505p, this.f1492c);
            }
        }

        /* renamed from: c */
        public int m1304c() {
            return this.f1510u;
        }

        /* renamed from: d */
        public double m1305d() {
            return this.f1507r;
        }

        /* renamed from: e */
        public float m1306e() {
            return this.f1495f;
        }

        /* renamed from: f */
        public int m1307f() {
            return this.f1499j[m1308g()];
        }

        /* renamed from: g */
        public final int m1308g() {
            return (this.f1500k + 1) % this.f1499j.length;
        }

        /* renamed from: h */
        public float m1309h() {
            return this.f1494e;
        }

        /* renamed from: i */
        public int m1310i() {
            return this.f1499j[this.f1500k];
        }

        /* renamed from: j */
        public float m1311j() {
            return this.f1502m;
        }

        /* renamed from: k */
        public float m1312k() {
            return this.f1503n;
        }

        /* renamed from: l */
        public float m1313l() {
            return this.f1501l;
        }

        /* renamed from: m */
        public float m1314m() {
            return this.f1497h;
        }

        /* renamed from: n */
        public void m1315n() {
            m1325x(m1308g());
        }

        /* renamed from: o */
        public final void m1316o() {
            this.f1493d.invalidateDrawable(null);
        }

        /* renamed from: p */
        public void m1317p() {
            this.f1501l = 0.0f;
            this.f1502m = 0.0f;
            this.f1503n = 0.0f;
            m1299D(0.0f);
            m1327z(0.0f);
            m1297B(0.0f);
        }

        /* renamed from: q */
        public void m1318q(int i) {
            if (this.f1510u != i) {
                this.f1510u = i;
                m1316o();
            }
        }

        /* renamed from: r */
        public void m1319r(float f, float f2) {
            this.f1508s = (int) f;
            this.f1509t = (int) f2;
        }

        /* renamed from: s */
        public void m1320s(float f) {
            if (f != this.f1506q) {
                this.f1506q = f;
                m1316o();
            }
        }

        /* renamed from: t */
        public void m1321t(int i) {
            this.f1512w = i;
        }

        /* renamed from: u */
        public void m1322u(double d) {
            this.f1507r = d;
        }

        /* renamed from: v */
        public void m1323v(int i) {
            this.f1513x = i;
        }

        /* renamed from: w */
        public void m1324w(ColorFilter colorFilter) {
            this.f1491b.setColorFilter(colorFilter);
            m1316o();
        }

        /* renamed from: x */
        public void m1325x(int i) {
            this.f1500k = i;
            this.f1513x = this.f1499j[i];
        }

        /* renamed from: y */
        public void m1326y(int[] iArr) {
            this.f1499j = iArr;
            m1325x(0);
        }

        /* renamed from: z */
        public void m1327z(float f) {
            this.f1495f = f;
            m1316o();
        }
    }

    public gd(Context context, View view) {
        this.f1478f = view;
        this.f1477e = context.getResources();
        C0334d c0334d = new C0334d(this.f1484l);
        this.f1475c = c0334d;
        c0334d.m1326y(this.f1473a);
        m1295w(1);
        m1292t();
    }

    /* renamed from: l */
    public static boolean m1281l(View view) {
        return Build.VERSION.SDK_INT >= 17 && view.getLayoutDirection() == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean m1281l = m1281l(this.f1478f);
        Rect bounds = getBounds();
        int save = canvas.save();
        if (m1281l) {
            canvas.scale(-1.0f, 1.0f, bounds.exactCenterX(), bounds.exactCenterY());
        }
        canvas.rotate(this.f1476d, bounds.exactCenterX(), bounds.exactCenterY());
        this.f1475c.m1302a(canvas, bounds);
        if (m1281l) {
            canvas.scale(-1.0f, 1.0f, bounds.exactCenterX(), bounds.exactCenterY());
        }
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1475c.m1304c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f1482j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.f1481i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: i */
    public final void m1282i(float f, C0334d c0334d) {
        m1294v(f, c0334d);
        float floor = (float) (Math.floor(c0334d.m1312k() / 0.8f) + 1.0d);
        c0334d.m1299D(c0334d.m1313l() + (((c0334d.m1311j() - m1284k(c0334d)) - c0334d.m1313l()) * f));
        c0334d.m1327z(c0334d.m1311j());
        c0334d.m1297B(c0334d.m1312k() + ((floor - c0334d.m1312k()) * f));
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        ArrayList<Animation> arrayList = this.f1474b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animation animation = arrayList.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public final int m1283j(float f, int i, int i2) {
        int intValue = Integer.valueOf(i).intValue();
        int i3 = (intValue >> 24) & 255;
        int i4 = (intValue >> 16) & 255;
        int i5 = (intValue >> 8) & 255;
        int i6 = intValue & 255;
        int intValue2 = Integer.valueOf(i2).intValue();
        return ((i3 + ((int) ((((intValue2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((intValue2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((intValue2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((intValue2 & 255) - i6))));
    }

    /* renamed from: k */
    public final float m1284k(C0334d c0334d) {
        double m1314m = c0334d.m1314m();
        double m1305d = c0334d.m1305d() * 6.283185307179586d;
        Double.isNaN(m1314m);
        return (float) Math.toRadians(m1314m / m1305d);
    }

    /* renamed from: m */
    public void m1285m(float f) {
        this.f1475c.m1320s(f);
    }

    /* renamed from: n */
    public void m1286n(int i) {
        this.f1475c.m1321t(i);
    }

    /* renamed from: o */
    public void m1287o(int... iArr) {
        this.f1475c.m1326y(iArr);
        this.f1475c.m1325x(0);
    }

    /* renamed from: p */
    public void m1288p(float f) {
        this.f1475c.m1297B(f);
    }

    /* renamed from: q */
    public void m1289q(float f) {
        this.f1476d = f;
        invalidateSelf();
    }

    /* renamed from: r */
    public final void m1290r(double d, double d2, double d3, double d4, float f, float f2) {
        C0334d c0334d = this.f1475c;
        float f3 = this.f1477e.getDisplayMetrics().density;
        double d5 = f3;
        Double.isNaN(d5);
        this.f1481i = d * d5;
        Double.isNaN(d5);
        this.f1482j = d2 * d5;
        c0334d.m1300E(((float) d4) * f3);
        Double.isNaN(d5);
        c0334d.m1322u(d3 * d5);
        c0334d.m1325x(0);
        c0334d.m1319r(f * f3, f2 * f3);
        c0334d.m1296A((int) this.f1481i, (int) this.f1482j);
    }

    /* renamed from: s */
    public void m1291s(float f, float f2) {
        this.f1475c.m1299D(f);
        this.f1475c.m1327z(f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f1475c.m1318q(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1475c.m1324w(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animation animation;
        long j;
        this.f1479g.reset();
        this.f1475c.m1301F();
        if (this.f1475c.m1306e() != this.f1475c.m1309h()) {
            this.f1483k = true;
            animation = this.f1479g;
            j = 666;
        } else {
            this.f1475c.m1325x(0);
            this.f1475c.m1317p();
            animation = this.f1479g;
            j = 1332;
        }
        animation.setDuration(j);
        this.f1478f.startAnimation(this.f1479g);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f1478f.clearAnimation();
        m1289q(0.0f);
        this.f1475c.m1298C(false);
        this.f1475c.m1325x(0);
        this.f1475c.m1317p();
    }

    /* renamed from: t */
    public final void m1292t() {
        C0334d c0334d = this.f1475c;
        C0331a c0331a = new C0331a(c0334d);
        c0331a.setRepeatCount(-1);
        c0331a.setRepeatMode(1);
        c0331a.setInterpolator(f1471m);
        c0331a.setAnimationListener(new AnimationAnimationListenerC0332b(c0334d));
        this.f1479g = c0331a;
    }

    /* renamed from: u */
    public void m1293u(boolean z) {
        this.f1475c.m1298C(z);
    }

    /* renamed from: v */
    public final void m1294v(float f, C0334d c0334d) {
        if (f > 0.75f) {
            c0334d.m1323v(m1283j((f - 0.75f) / 0.25f, c0334d.m1310i(), c0334d.m1307f()));
        }
    }

    /* renamed from: w */
    public void m1295w(int i) {
        if (i == 0) {
            m1290r(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            m1290r(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }
}
