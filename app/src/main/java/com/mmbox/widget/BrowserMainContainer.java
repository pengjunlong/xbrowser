package com.mmbox.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class BrowserMainContainer extends FrameLayout {

    /* renamed from: a */
    public boolean f429a;

    /* renamed from: b */
    public int f430b;

    public BrowserMainContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f429a = false;
        this.f430b = 1342177280;
    }

    /* renamed from: a */
    public void m556a(boolean z) {
        m557b(z, 1342177280);
    }

    /* renamed from: b */
    public void m557b(boolean z, int i) {
        this.f430b = i;
        this.f429a = z;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f429a) {
            canvas.drawColor(this.f430b);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View findViewById = findViewById(R.id.fast_scroll_bar_holder);
        if (findViewById != null) {
            findViewById.setVisibility(4);
        }
    }
}
