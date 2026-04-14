package p000;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class yc extends Drawable {

    /* renamed from: a */
    public Paint f3664a;

    /* renamed from: b */
    public int f3665b;

    /* renamed from: c */
    public Bitmap f3666c;

    public yc(Bitmap bitmap) {
        this.f3666c = bitmap;
        Bitmap bitmap2 = this.f3666c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
        Paint paint = new Paint();
        this.f3664a = paint;
        paint.setAntiAlias(true);
        this.f3664a.setShader(bitmapShader);
        this.f3665b = Math.min(this.f3666c.getWidth(), this.f3666c.getHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i = this.f3665b;
        canvas.drawCircle(i / 2, i / 2, i / 2, this.f3664a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f3665b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f3665b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f3664a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3664a.setColorFilter(colorFilter);
    }
}
