package com.mmbox.widget.viewpagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.xbrowser.play.R;
import p000.de;
import p000.hd;
import p000.m1;
import p000.x1;

/* loaded from: classes.dex */
public class LinePageIndicator extends View implements hd {

    /* renamed from: a */
    public final Paint f517a;

    /* renamed from: b */
    public final Paint f518b;

    /* renamed from: c */
    public ViewPager f519c;

    /* renamed from: d */
    public ViewPager.InterfaceC0037g f520d;

    /* renamed from: e */
    public int f521e;

    /* renamed from: f */
    public boolean f522f;

    /* renamed from: g */
    public float f523g;

    /* renamed from: h */
    public float f524h;

    /* renamed from: i */
    public int f525i;

    /* renamed from: j */
    public float f526j;

    /* renamed from: k */
    public int f527k;

    /* renamed from: l */
    public boolean f528l;

    /* renamed from: com.mmbox.widget.viewpagerindicator.LinePageIndicator$b */
    public static class C0113b extends View.BaseSavedState {
        public static final Parcelable.Creator<C0113b> CREATOR = new a();

        /* renamed from: a */
        public int f529a;

        /* renamed from: com.mmbox.widget.viewpagerindicator.LinePageIndicator$b$a */
        public class a implements Parcelable.Creator<C0113b> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0113b createFromParcel(Parcel parcel) {
                return new C0113b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0113b[] newArray(int i) {
                return new C0113b[i];
            }
        }

        public C0113b(Parcel parcel) {
            super(parcel);
            this.f529a = parcel.readInt();
        }

        public C0113b(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f529a);
        }
    }

    public LinePageIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.vpiLinePageIndicatorStyle);
    }

    public LinePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f517a = new Paint(1);
        this.f518b = new Paint(1);
        this.f526j = -1.0f;
        this.f527k = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(R.color.default_line_indicator_selected_color);
        int color2 = resources.getColor(R.color.default_line_indicator_unselected_color);
        float dimension = resources.getDimension(R.dimen.default_line_indicator_line_width);
        float dimension2 = resources.getDimension(R.dimen.default_line_indicator_gap_width);
        float dimension3 = resources.getDimension(R.dimen.default_line_indicator_stroke_width);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, de.LinePageIndicator, i, 0);
        this.f522f = obtainStyledAttributes.getBoolean(1, true);
        this.f523g = obtainStyledAttributes.getDimension(3, dimension);
        this.f524h = obtainStyledAttributes.getDimension(2, dimension2);
        setStrokeWidth(obtainStyledAttributes.getDimension(5, dimension3));
        this.f517a.setColor(obtainStyledAttributes.getColor(6, color2));
        this.f518b.setColor(obtainStyledAttributes.getColor(4, color));
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f525i = x1.m3485a(ViewConfiguration.get(context));
    }

    @Override // p000.hd
    /* renamed from: a */
    public void mo616a() {
        invalidate();
    }

    @Override // android.support.v4.view.ViewPager.InterfaceC0037g
    /* renamed from: b */
    public void mo245b(int i) {
        this.f521e = i;
        invalidate();
        ViewPager.InterfaceC0037g interfaceC0037g = this.f520d;
        if (interfaceC0037g != null) {
            interfaceC0037g.mo245b(i);
        }
    }

    @Override // android.support.v4.view.ViewPager.InterfaceC0037g
    /* renamed from: c */
    public void mo246c(int i, float f, int i2) {
        ViewPager.InterfaceC0037g interfaceC0037g = this.f520d;
        if (interfaceC0037g != null) {
            interfaceC0037g.mo246c(i, f, i2);
        }
    }

    @Override // android.support.v4.view.ViewPager.InterfaceC0037g
    /* renamed from: d */
    public void mo247d(int i) {
        ViewPager.InterfaceC0037g interfaceC0037g = this.f520d;
        if (interfaceC0037g != null) {
            interfaceC0037g.mo247d(i);
        }
    }

    /* renamed from: e */
    public final int m617e(int i) {
        float min;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            min = size;
        } else {
            float strokeWidth = this.f518b.getStrokeWidth() + getPaddingTop() + getPaddingBottom();
            min = mode == Integer.MIN_VALUE ? Math.min(strokeWidth, size) : strokeWidth;
        }
        return (int) Math.ceil(min);
    }

    /* renamed from: f */
    public final int m618f(int i) {
        float f;
        ViewPager viewPager;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824 || (viewPager = this.f519c) == null) {
            f = size;
        } else {
            f = getPaddingLeft() + getPaddingRight() + (viewPager.getAdapter().mo2463d() * this.f523g) + ((r1 - 1) * this.f524h);
            if (mode == Integer.MIN_VALUE) {
                f = Math.min(f, size);
            }
        }
        return (int) Math.ceil(f);
    }

    public float getGapWidth() {
        return this.f524h;
    }

    public float getLineWidth() {
        return this.f523g;
    }

    public int getSelectedColor() {
        return this.f518b.getColor();
    }

    public float getStrokeWidth() {
        return this.f518b.getStrokeWidth();
    }

    public int getUnselectedColor() {
        return this.f517a.getColor();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int mo2463d;
        super.onDraw(canvas);
        ViewPager viewPager = this.f519c;
        if (viewPager == null || (mo2463d = viewPager.getAdapter().mo2463d()) == 0) {
            return;
        }
        if (this.f521e >= mo2463d) {
            setCurrentItem(mo2463d - 1);
            return;
        }
        float f = this.f523g;
        float f2 = this.f524h;
        float f3 = f + f2;
        float f4 = (mo2463d * f3) - f2;
        float paddingTop = getPaddingTop();
        float paddingLeft = getPaddingLeft();
        float paddingRight = getPaddingRight();
        float height = paddingTop + (((getHeight() - paddingTop) - getPaddingBottom()) / 2.0f);
        if (this.f522f) {
            paddingLeft += (((getWidth() - paddingLeft) - paddingRight) / 2.0f) - (f4 / 2.0f);
        }
        int i = 0;
        while (i < mo2463d) {
            float f5 = paddingLeft + (i * f3);
            canvas.drawLine(f5, height, f5 + this.f523g, height, i == this.f521e ? this.f518b : this.f517a);
            i++;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m618f(i), m617e(i2));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C0113b c0113b = (C0113b) parcelable;
        super.onRestoreInstanceState(c0113b.getSuperState());
        this.f521e = c0113b.f529a;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0113b c0113b = new C0113b(super.onSaveInstanceState());
        c0113b.f529a = this.f521e;
        return c0113b;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x;
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        ViewPager viewPager = this.f519c;
        if (viewPager == null || viewPager.getAdapter().mo2463d() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float m2217e = m1.m2217e(motionEvent, m1.m2213a(motionEvent, this.f527k));
                    float f = m2217e - this.f526j;
                    if (!this.f528l && Math.abs(f) > this.f525i) {
                        this.f528l = true;
                    }
                    if (this.f528l) {
                        this.f526j = m2217e;
                        if (this.f519c.m198B() || this.f519c.m219g()) {
                            this.f519c.m233u(f);
                        }
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int m2214b = m1.m2214b(motionEvent);
                        this.f526j = m1.m2217e(motionEvent, m2214b);
                        this.f527k = m1.m2216d(motionEvent, m2214b);
                    } else if (action == 6) {
                        int m2214b2 = m1.m2214b(motionEvent);
                        if (m1.m2216d(motionEvent, m2214b2) == this.f527k) {
                            this.f527k = m1.m2216d(motionEvent, m2214b2 == 0 ? 1 : 0);
                        }
                        x = m1.m2217e(motionEvent, m1.m2213a(motionEvent, this.f527k));
                    }
                }
                return true;
            }
            if (!this.f528l) {
                int mo2463d = this.f519c.getAdapter().mo2463d();
                float width = getWidth();
                float f2 = width / 2.0f;
                float f3 = width / 6.0f;
                if (this.f521e > 0 && motionEvent.getX() < f2 - f3) {
                    if (action != 3) {
                        this.f519c.setCurrentItem(this.f521e - 1);
                    }
                    return true;
                }
                if (this.f521e < mo2463d - 1 && motionEvent.getX() > f2 + f3) {
                    if (action != 3) {
                        this.f519c.setCurrentItem(this.f521e + 1);
                    }
                    return true;
                }
            }
            this.f528l = false;
            this.f527k = -1;
            if (this.f519c.m198B()) {
                this.f519c.m231s();
            }
            return true;
        }
        this.f527k = m1.m2216d(motionEvent, 0);
        x = motionEvent.getX();
        this.f526j = x;
        return true;
    }

    public void setCentered(boolean z) {
        this.f522f = z;
        invalidate();
    }

    public void setCurrentItem(int i) {
        ViewPager viewPager = this.f519c;
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        viewPager.setCurrentItem(i);
        this.f521e = i;
        invalidate();
    }

    public void setGapWidth(float f) {
        this.f524h = f;
        invalidate();
    }

    public void setLineWidth(float f) {
        this.f523g = f;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC0037g interfaceC0037g) {
        this.f520d = interfaceC0037g;
    }

    public void setSelectedColor(int i) {
        this.f518b.setColor(i);
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.f518b.setStrokeWidth(f);
        this.f517a.setStrokeWidth(f);
        invalidate();
    }

    public void setUnselectedColor(int i) {
        this.f517a.setColor(i);
        invalidate();
    }

    @Override // p000.hd
    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.f519c;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f519c = viewPager;
        viewPager.setOnPageChangeListener(this);
        invalidate();
    }
}
