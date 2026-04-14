package p000;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import java.io.FileOutputStream;

/* loaded from: classes.dex */
public class ic {

    /* renamed from: c */
    public static ic f1733c;

    /* renamed from: a */
    public Activity f1734a = null;

    /* renamed from: b */
    public float f1735b;

    /* renamed from: d */
    public static ic m1611d() {
        if (f1733c == null) {
            f1733c = new ic();
        }
        return f1733c;
    }

    /* renamed from: a */
    public void m1612a(View view, String str) {
        view.setDrawingCacheEnabled(true);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                drawingCache.compress(Bitmap.CompressFormat.PNG, 50, fileOutputStream);
                fileOutputStream.close();
                drawingCache.recycle();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        view.setDrawingCacheEnabled(false);
    }

    /* renamed from: b */
    public Bitmap m1613b(String str, float f, float f2, float f3, int i, int i2, float f4, int i3) {
        float f5 = this.f1735b;
        int i4 = (int) (f2 * f5);
        int i5 = (int) (f3 * f5);
        Paint paint = new Paint();
        Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i6 = (int) (f4 * this.f1735b);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(i);
        if (i3 == 1) {
            RectF rectF = new RectF(new Rect(i6, i6, i4 - i6, i5 - i6));
            float m1614c = m1614c();
            canvas.drawRoundRect(rectF, m1614c, m1614c, paint);
        } else {
            float f6 = i4 / 2;
            canvas.drawCircle(f6, i5 / 2, f6, paint);
        }
        Rect rect = new Rect();
        paint.setTextSize(f * this.f1735b);
        paint.setColor(i2);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.getTextBounds(str, 0, str.length(), rect);
        paint.measureText(str);
        canvas.drawText(str, (i4 - ((int) paint.measureText(str))) / 2, (i5 + rect.height()) / 2, paint);
        return createBitmap;
    }

    /* renamed from: c */
    public int m1614c() {
        return (int) (this.f1735b * 5.0f);
    }

    /* renamed from: e */
    public void m1615e(Activity activity) {
        this.f1734a = activity;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.f1735b = displayMetrics.density;
    }

    /* renamed from: f */
    public Bitmap m1616f(String str) {
        return m1617g(str, 1.0f);
    }

    /* renamed from: g */
    public Bitmap m1617g(String str, float f) {
        if (!qc.m2785l(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f1734a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        double d = options.outWidth;
        double d2 = i;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d / d2;
        double d4 = options.outHeight;
        double d5 = i2;
        Double.isNaN(d4);
        Double.isNaN(d5);
        int i3 = (d3 > (d4 / d5) ? 1 : (d3 == (d4 / d5) ? 0 : -1));
        options.inScaled = true;
        options.inTargetDensity = 160;
        options.inDensity = (int) (f * 160.0f);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    /* renamed from: h */
    public Drawable m1618h(String str, float f, int i) {
        Bitmap m1617g = m1617g(str, f);
        if (m1617g != null) {
            return i == 0 ? new yc(m1617g) : i == 1 ? new bd(m1617g, this.f1735b * 5.0f) : new BitmapDrawable(m1617g);
        }
        return null;
    }

    /* renamed from: i */
    public Drawable m1619i(String str, int i) {
        return m1618h(str, 1.0f, i);
    }
}
