package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class bd extends Drawable {

    /* renamed from: a */
    public Paint f217a;

    /* renamed from: b */
    public Bitmap f218b;

    /* renamed from: c */
    public float f219c;

    public bd(Bitmap bitmap, float f) {
        this.f218b = bitmap;
        Bitmap bitmap2 = this.f218b;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
        Paint paint = new Paint();
        this.f217a = paint;
        paint.setAntiAlias(true);
        this.f217a.setShader(bitmapShader);
        this.f219c = f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = new RectF(0.0f, 0.0f, this.f218b.getWidth(), this.f218b.getHeight());
        float f = this.f219c;
        canvas.drawRoundRect(rectF, f, f, this.f217a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f218b.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f218b.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f217a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f217a.setColorFilter(colorFilter);
    }
}
