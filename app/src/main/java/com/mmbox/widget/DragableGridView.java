package com.mmbox.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.GridView;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DragableGridView extends GridView implements View.OnTouchListener {

    /* renamed from: a */
    public int f431a;

    /* renamed from: b */
    public int f432b;

    /* renamed from: c */
    public int f433c;

    /* renamed from: d */
    public ImageView f434d;

    /* renamed from: e */
    public View f435e;

    /* renamed from: f */
    public int f436f;

    /* renamed from: g */
    public int f437g;

    /* renamed from: h */
    public WindowManager f438h;

    /* renamed from: i */
    public WindowManager.LayoutParams f439i;

    /* renamed from: j */
    public boolean f440j;

    /* renamed from: k */
    public int f441k;

    /* renamed from: l */
    public int f442l;

    /* renamed from: m */
    public int f443m;

    /* renamed from: n */
    public ArrayList<Integer> f444n;

    /* renamed from: o */
    public ArrayList<Rect> f445o;

    /* renamed from: p */
    public InterfaceC0099c f446p;

    /* renamed from: com.mmbox.widget.DragableGridView$a */
    public class RunnableC0097a implements Runnable {
        public RunnableC0097a(DragableGridView dragableGridView) {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* renamed from: com.mmbox.widget.DragableGridView$b */
    public class RunnableC0098b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f447a;

        /* renamed from: b */
        public final /* synthetic */ View f448b;

        public RunnableC0098b(int i, View view) {
            this.f447a = i;
            this.f448b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            DragableGridView.this.m568k(this.f447a);
            DragableGridView.this.f446p.mo574i(DragableGridView.this.f444n);
            this.f448b.setVisibility(0);
            DragableGridView.this.f440j = false;
        }
    }

    /* renamed from: com.mmbox.widget.DragableGridView$c */
    public interface InterfaceC0099c {
        /* renamed from: i */
        void mo574i(ArrayList<Integer> arrayList);

        /* renamed from: q */
        void mo575q(int i, int i2);

        /* renamed from: v */
        void mo576v(View view);

        /* renamed from: z */
        void mo577z(float f, float f2);
    }

    public DragableGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f431a = 10;
        this.f432b = -1;
        this.f433c = -1;
        this.f440j = false;
        this.f441k = 0;
        this.f444n = new ArrayList<>();
        this.f445o = new ArrayList<>();
        this.f446p = null;
        this.f438h = (WindowManager) getContext().getSystemService("window");
        setOnTouchListener(this);
        setChildrenDrawingOrderEnabled(true);
        this.f441k = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* renamed from: a */
    public int m559a(int i, int i2) {
        for (int i3 = 0; i3 < this.f445o.size(); i3++) {
            if (this.f445o.get(i3).contains(i, i2)) {
                return i3;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public void m560c(int i) {
        int i2;
        int i3 = 0;
        while (i3 < getChildCount()) {
            View childAt = getChildAt(i3);
            int i4 = this.f433c;
            if (i3 != i4) {
                if (i4 >= i || i3 < i4 + 1 || i3 > i) {
                    int i5 = this.f433c;
                    i2 = (i >= i5 || i3 < i || i3 >= i5) ? i3 : i3 + 1;
                } else {
                    i2 = i3 - 1;
                }
                int intValue = this.f444n.get(i3).intValue() != -1 ? this.f444n.get(i3).intValue() : i3;
                if (intValue != i2) {
                    Rect rect = this.f445o.get(intValue);
                    Rect rect2 = this.f445o.get(i2);
                    m573p(childAt, new Point(rect.left, rect.top), new Point(rect2.left, rect2.top));
                    this.f444n.set(i3, Integer.valueOf(i2));
                }
            }
            i3++;
        }
    }

    /* renamed from: d */
    public final void m561d(int i) {
        while (true) {
            i++;
            if (i >= getChildCount()) {
                return;
            }
            View childAt = getChildAt(i);
            Rect rect = this.f445o.get(i);
            Rect rect2 = this.f445o.get(i - 1);
            m573p(childAt, new Point(rect.left, rect.top), new Point(rect2.left, rect2.top));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f442l = (int) motionEvent.getX();
            this.f443m = (int) motionEvent.getY();
        } else if (action != 2) {
            Log.i("drag", "click up");
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e */
    public void m562e(int i) {
        int i2 = this.f431a;
        this.f431a = i;
        InterfaceC0099c interfaceC0099c = this.f446p;
        if (interfaceC0099c == null || i2 == i) {
            return;
        }
        interfaceC0099c.mo575q(i2, i);
    }

    /* renamed from: f */
    public final ImageView m563f() {
        View childAt = getChildAt(this.f433c);
        if (childAt == null) {
            Log.d("drag-vew", ">>>> invalid drag view index");
            return null;
        }
        ImageView imageView = new ImageView(getContext());
        int left = childAt.getLeft() + (childAt.getWidth() / 2);
        int top = childAt.getTop() + (childAt.getHeight() / 2);
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f439i = layoutParams;
        layoutParams.gravity = 51;
        layoutParams.width = childAt.getWidth();
        this.f439i.height = childAt.getHeight();
        WindowManager.LayoutParams layoutParams2 = this.f439i;
        layoutParams2.x = (iArr[0] + left) - (layoutParams2.width / 2);
        layoutParams2.y = (iArr[1] + top) - (layoutParams2.height / 2);
        layoutParams2.alpha = 0.8f;
        layoutParams2.flags = 408;
        layoutParams2.format = -3;
        layoutParams2.windowAnimations = 0;
        childAt.destroyDrawingCache();
        childAt.setDrawingCacheEnabled(true);
        Bitmap createBitmap = Bitmap.createBitmap(childAt.getDrawingCache(true));
        childAt.setVisibility(4);
        this.f435e = childAt;
        imageView.setImageBitmap(createBitmap);
        this.f438h.addView(imageView, this.f439i);
        return imageView;
    }

    /* renamed from: g */
    public final void m564g() {
        Log.i("drag-view", "do endDrag" + this.f433c);
        View view = this.f435e;
        if (view != null) {
            view.setVisibility(0);
            InterfaceC0099c interfaceC0099c = this.f446p;
            if (interfaceC0099c != null) {
                interfaceC0099c.mo576v(this.f435e);
            }
        }
        ImageView imageView = this.f434d;
        if (imageView != null) {
            imageView.destroyDrawingCache();
            this.f438h.removeView(this.f434d);
            this.f434d = null;
            this.f435e = null;
        }
        m562e(11);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f433c;
        return i3 == -1 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    public int getState() {
        return this.f431a;
    }

    /* renamed from: h */
    public void m565h() {
        m567j();
        int m559a = m559a(this.f442l, this.f443m);
        if (m559a != -1) {
            m562e(11);
            this.f433c = m559a;
            if (m559a != -1) {
                this.f433c = m559a;
                post(new RunnableC0097a(this));
            }
        }
    }

    /* renamed from: i */
    public final int m566i(View view) {
        for (int i = 0; i < getChildCount(); i++) {
            if (view == getChildAt(i)) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public void m567j() {
        this.f445o.clear();
        this.f444n.clear();
        for (int i = 0; i < getChildCount(); i++) {
            Rect rect = new Rect();
            getChildAt(i).getHitRect(rect);
            this.f445o.add(rect);
            this.f444n.add(-1);
        }
    }

    /* renamed from: k */
    public void m568k(int i) {
        for (int i2 = i; i2 < getChildCount(); i2++) {
            if (i2 > i && i2 > 0 && i2 < this.f445o.size()) {
                View childAt = getChildAt(i2);
                childAt.clearAnimation();
                Rect rect = this.f445o.get(i2);
                childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    /* renamed from: l */
    public void m569l() {
        int i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            childAt.clearAnimation();
            int i3 = this.f433c;
            int i4 = this.f432b;
            if (i3 >= i4 || i2 <= i3 || i2 > i4) {
                int i5 = this.f433c;
                int i6 = this.f432b;
                if (i5 > i6 && i2 < i5 && i2 >= i6) {
                    i = i2 + 1;
                } else if (i2 == this.f433c) {
                    i = this.f432b;
                } else {
                    Rect rect = new Rect();
                    childAt.getHitRect(rect);
                    this.f445o.set(i2, rect);
                }
            } else {
                i = i2 - 1;
            }
            Rect rect2 = this.f445o.get(i);
            childAt.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            Rect rect3 = new Rect();
            childAt.getHitRect(rect3);
            this.f445o.set(i2, rect3);
        }
    }

    /* renamed from: m */
    public final void m570m(float f, float f2) {
        if (this.f434d != null) {
            getLocationInWindow(new int[2]);
            this.f439i.x = new Float(((r1[0] + f) - this.f436f) - (this.f439i.width / 2)).intValue();
            this.f439i.y = new Float(((r1[1] + f2) - this.f437g) - (this.f439i.height / 2)).intValue();
            this.f438h.updateViewLayout(this.f434d, this.f439i);
            InterfaceC0099c interfaceC0099c = this.f446p;
            if (interfaceC0099c != null) {
                WindowManager.LayoutParams layoutParams = this.f439i;
                interfaceC0099c.mo577z(layoutParams.x, layoutParams.y);
            }
        }
    }

    /* renamed from: n */
    public void m571n(View view) {
        this.f431a = 14;
        if (this.f440j) {
            return;
        }
        this.f440j = true;
        m567j();
        int m566i = m566i(view);
        if (m566i != -1) {
            view.setVisibility(8);
            this.f444n.set(m566i, -2);
            m561d(m566i);
            if (this.f446p != null) {
                postDelayed(new RunnableC0098b(m566i, view), 500L);
            }
        }
    }

    /* renamed from: o */
    public final void m572o() {
        m567j();
        if (this.f434d == null) {
            this.f434d = m563f();
        } else {
            View childAt = getChildAt(this.f433c);
            if (childAt != null) {
                childAt.setVisibility(4);
            }
        }
        this.f431a = 12;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList<Integer> arrayList;
        int i;
        View childAt;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        Log.i("drag-view", "Current state " + this.f431a);
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.f431a != 11) {
                return false;
            }
            m559a(x, y);
            return false;
        }
        if (action != 1) {
            if (action == 2) {
                Log.i("drag-view", "x: " + x + "y:" + y + "start pos:" + this.f433c + "tmpPos:" + m559a(x, y) + "drag index:" + this.f433c);
                int i2 = this.f433c;
                if (i2 == -1 || (childAt = getChildAt(i2)) == null) {
                    return false;
                }
                int i3 = this.f431a;
                if (i3 == 11) {
                    m572o();
                    this.f436f = (x - childAt.getLeft()) - (childAt.getWidth() / 2);
                    this.f437g = (y - childAt.getTop()) - (childAt.getHeight() / 2);
                } else if (i3 == 12) {
                    if (childAt.getVisibility() == 0) {
                        childAt.setVisibility(4);
                    }
                    m570m(x, y);
                }
                int m559a = m559a(x, y);
                Log.i("drag", "current drag:" + this.f433c + "target:" + m559a);
                if (this.f432b == m559a || m559a == -1) {
                    return false;
                }
                m560c(m559a);
                this.f432b = m559a;
                return false;
            }
            if (action != 3) {
                return false;
            }
        }
        int i4 = this.f433c;
        if (i4 != -1) {
            int i5 = this.f432b;
            if (i5 != -1) {
                if (i4 < i5) {
                    arrayList = this.f444n;
                    i = i5 - 1;
                } else {
                    arrayList = this.f444n;
                    i = i5 + 1;
                }
                arrayList.set(i5, Integer.valueOf(i));
                this.f444n.set(this.f433c, Integer.valueOf(this.f432b));
                m569l();
                InterfaceC0099c interfaceC0099c = this.f446p;
                if (interfaceC0099c != null) {
                    interfaceC0099c.mo574i(this.f444n);
                }
            }
            m564g();
        } else if (Math.abs(this.f443m - y) < this.f441k) {
            m562e(10);
        }
        this.f432b = -1;
        this.f433c = -1;
        return false;
    }

    /* renamed from: p */
    public final void m573p(View view, Point point, Point point2) {
        Point point3 = new Point(point.x - view.getLeft(), point.y - view.getTop());
        Point point4 = new Point(point2.x - view.getLeft(), point2.y - view.getTop());
        TranslateAnimation translateAnimation = new TranslateAnimation(0, point3.x, 0, point4.x, 0, point3.y, 0, point4.y);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setFillAfter(true);
        view.clearAnimation();
        view.startAnimation(translateAnimation);
    }

    public void setGridViewSateListener(InterfaceC0099c interfaceC0099c) {
        this.f446p = interfaceC0099c;
    }
}
