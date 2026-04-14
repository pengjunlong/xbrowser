package com.mmbox.widget.swiperefresh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.view.animation.Animation;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    public Animation.AnimationListener f473a;

    /* renamed from: b */
    public int f474b;

    /* renamed from: com.mmbox.widget.swiperefresh.CircleImageView$a */
    public class C0103a extends OvalShape {

        /* renamed from: a */
        public RadialGradient f475a;

        /* renamed from: b */
        public int f476b;

        /* renamed from: c */
        public Paint f477c = new Paint();

        /* renamed from: d */
        public int f478d;

        public C0103a(int i, int i2) {
            this.f476b = i;
            this.f478d = i2;
            int i3 = this.f478d;
            RadialGradient radialGradient = new RadialGradient(i3 / 2.0f, i3 / 2.0f, this.f476b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
            this.f475a = radialGradient;
            this.f477c.setShader(radialGradient);
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = CircleImageView.this.getWidth() / 2.0f;
            float height = CircleImageView.this.getHeight() / 2.0f;
            canvas.drawCircle(width, height, (this.f478d / 2.0f) + this.f476b, this.f477c);
            canvas.drawCircle(width, height, this.f478d / 2.0f, paint);
        }
    }

    public CircleImageView(Context context, int i, float f) {
        super(context);
        float f2 = getContext().getResources().getDisplayMetrics().density;
        this.f474b = (int) (3.5f * f2);
        ShapeDrawable m582b = m581a() ? m582b(f2) : m583c(f, f2);
        m582b.getPaint().setColor(i);
        if (Build.VERSION.SDK_INT < 16) {
            setBackgroundDrawable(m582b);
        } else {
            setBackground(m582b);
        }
    }

    /* renamed from: a */
    public final boolean m581a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    /* renamed from: b */
    public ShapeDrawable m582b(float f) {
        return new ShapeDrawable(new OvalShape());
    }

    /* renamed from: c */
    public ShapeDrawable m583c(float f, float f2) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new C0103a(this.f474b, (int) (f * f2 * 2.0f)));
        setLayerType(1, shapeDrawable.getPaint());
        shapeDrawable.getPaint().setShadowLayer(this.f474b, (int) (f2 * 0.0f), (int) (1.75f * f2), 503316480);
        int i = this.f474b;
        setPadding(i, i, i, i);
        return shapeDrawable;
    }

    /* renamed from: d */
    public void m584d(Animation.AnimationListener animationListener) {
        this.f473a = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f473a;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f473a;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (m581a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f474b * 2), getMeasuredHeight() + (this.f474b * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i);
        }
    }
}
