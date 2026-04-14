package com.mmbox.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageButton;

/* loaded from: classes.dex */
public class IndicatorImageButton extends ImageButton {

    /* renamed from: a */
    public Paint f453a;

    /* renamed from: b */
    public float f454b;

    /* renamed from: c */
    public float f455c;

    /* renamed from: d */
    public String f456d;

    public IndicatorImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f453a = paint;
        this.f456d = "1";
        paint.setFlags(1);
        this.f453a.setTextAlign(Paint.Align.LEFT);
        int applyDimension = (int) TypedValue.applyDimension(1, 9.0f, getResources().getDisplayMetrics());
        this.f454b = TypedValue.applyDimension(1, 0.0f, getResources().getDisplayMetrics());
        int i = Build.VERSION.SDK_INT;
        this.f455c = TypedValue.applyDimension(1, -15.0f, getResources().getDisplayMetrics());
        this.f453a.setTextSize(applyDimension);
    }

    public Paint getPaint() {
        return this.f453a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (TextUtils.isEmpty(this.f456d)) {
            return;
        }
        Rect bounds = getDrawable().getBounds();
        Paint.FontMetricsInt fontMetricsInt = this.f453a.getFontMetricsInt();
        canvas.drawText(this.f456d, ((getMeasuredWidth() - this.f453a.measureText(this.f456d)) / 2.0f) - this.f454b, ((((bounds.bottom + bounds.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2) - this.f455c, this.f453a);
    }

    public void setIndicatorText(String str) {
        this.f456d = str;
        invalidate();
    }
}
