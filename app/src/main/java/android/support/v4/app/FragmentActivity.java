package android.support.v4.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractActivityC0369i;
import p000.AbstractC0450m;
import p000.AbstractC0629u;
import p000.C0042b;
import p000.C0219d;
import p000.C0278e;
import p000.C0434l;
import p000.ComponentCallbacksC0395j;
import p000.z0;

/* loaded from: classes.dex */
public class FragmentActivity extends AbstractActivityC0369i implements C0042b.b, C0219d.a {

    /* renamed from: a */
    public final Handler f93a = new HandlerC0024a();

    /* renamed from: b */
    public final C0434l f94b = C0434l.m1996b(new C0025b());

    /* renamed from: c */
    public boolean f95c;

    /* renamed from: d */
    public boolean f96d;

    /* renamed from: e */
    public boolean f97e;

    /* renamed from: f */
    public boolean f98f;

    /* renamed from: g */
    public boolean f99g;

    /* renamed from: h */
    public boolean f100h;

    /* renamed from: i */
    public boolean f101i;

    /* renamed from: android.support.v4.app.FragmentActivity$a */
    public class HandlerC0024a extends Handler {
        public HandlerC0024a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                FragmentActivity fragmentActivity = FragmentActivity.this;
                if (fragmentActivity.f97e) {
                    fragmentActivity.m157c(false);
                    return;
                }
                return;
            }
            if (i != 2) {
                super.handleMessage(message);
            } else {
                FragmentActivity.this.m162h();
                FragmentActivity.this.f94b.m2024v();
            }
        }
    }

    /* renamed from: android.support.v4.app.FragmentActivity$b */
    public class C0025b extends AbstractC0450m<FragmentActivity> {
        public C0025b() {
            super(FragmentActivity.this);
        }

        @Override // p000.AbstractC0410k
        /* renamed from: a */
        public View mo166a(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // p000.AbstractC0410k
        /* renamed from: b */
        public boolean mo167b() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p000.AbstractC0450m
        /* renamed from: m */
        public void mo168m(ComponentCallbacksC0395j componentCallbacksC0395j) {
            FragmentActivity.this.m159e(componentCallbacksC0395j);
        }

        @Override // p000.AbstractC0450m
        /* renamed from: n */
        public void mo169n(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // p000.AbstractC0450m
        /* renamed from: o */
        public LayoutInflater mo170o() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // p000.AbstractC0450m
        /* renamed from: p */
        public int mo171p() {
            Window window = FragmentActivity.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        @Override // p000.AbstractC0450m
        /* renamed from: q */
        public boolean mo172q() {
            return FragmentActivity.this.getWindow() != null;
        }

        @Override // p000.AbstractC0450m
        /* renamed from: r */
        public boolean mo173r(ComponentCallbacksC0395j componentCallbacksC0395j) {
            return !FragmentActivity.this.isFinishing();
        }

        @Override // p000.AbstractC0450m
        /* renamed from: s */
        public void mo174s() {
            FragmentActivity.this.m165k();
        }
    }

    /* renamed from: android.support.v4.app.FragmentActivity$c */
    public static final class C0026c {

        /* renamed from: a */
        public List<ComponentCallbacksC0395j> f104a;

        /* renamed from: b */
        public z0<String, AbstractC0629u> f105b;
    }

    /* renamed from: l */
    public static String m154l(View view) {
        String str;
        char c;
        StringBuilder sb = new StringBuilder(128);
        sb.append(view.getClass().getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(view)));
        sb.append(' ');
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility == 4) {
                c = 'I';
            } else if (visibility != 8) {
                sb.append('.');
            } else {
                c = 'G';
            }
            sb.append(c);
        } else {
            sb.append('V');
        }
        sb.append(view.isFocusable() ? 'F' : '.');
        sb.append(view.isEnabled() ? 'E' : '.');
        sb.append(view.willNotDraw() ? '.' : 'D');
        sb.append(view.isHorizontalScrollBarEnabled() ? 'H' : '.');
        sb.append(view.isVerticalScrollBarEnabled() ? 'V' : '.');
        sb.append(view.isClickable() ? 'C' : '.');
        sb.append(view.isLongClickable() ? 'L' : '.');
        sb.append(' ');
        sb.append(view.isFocused() ? 'F' : '.');
        sb.append(view.isSelected() ? 'S' : '.');
        sb.append(view.isPressed() ? 'P' : '.');
        sb.append(' ');
        sb.append(view.getLeft());
        sb.append(',');
        sb.append(view.getTop());
        sb.append('-');
        sb.append(view.getRight());
        sb.append(',');
        sb.append(view.getBottom());
        int id = view.getId();
        if (id != -1) {
            sb.append(" #");
            sb.append(Integer.toHexString(id));
            Resources resources = view.getResources();
            if (id != 0 && resources != null) {
                int i = (-16777216) & id;
                if (i == 16777216) {
                    str = "android";
                } else if (i != 2130706432) {
                    try {
                        str = resources.getResourcePackageName(id);
                    } catch (Resources.NotFoundException unused) {
                    }
                } else {
                    str = "app";
                }
                String resourceTypeName = resources.getResourceTypeName(id);
                String resourceEntryName = resources.getResourceEntryName(id);
                sb.append(" ");
                sb.append(str);
                sb.append(":");
                sb.append(resourceTypeName);
                sb.append("/");
                sb.append(resourceEntryName);
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // p000.C0219d.a
    /* renamed from: a */
    public final void mo155a(int i) {
        if (this.f101i) {
            this.f101i = false;
        } else if ((i & (-256)) != 0) {
            throw new IllegalArgumentException("Can only use lower 8 bits for requestCode");
        }
    }

    @Override // p000.AbstractActivityC0349h
    /* renamed from: b */
    public final View mo156b(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f94b.m1997A(view, str, context, attributeSet);
    }

    /* renamed from: c */
    public void m157c(boolean z) {
        if (this.f98f) {
            return;
        }
        this.f98f = true;
        this.f99g = z;
        this.f93a.removeMessages(1);
        m161g();
    }

    /* renamed from: d */
    public final void m158d(String str, PrintWriter printWriter, View view) {
        ViewGroup viewGroup;
        int childCount;
        printWriter.print(str);
        if (view == null) {
            printWriter.println("null");
            return;
        }
        printWriter.println(m154l(view));
        if ((view instanceof ViewGroup) && (childCount = (viewGroup = (ViewGroup) view).getChildCount()) > 0) {
            String str2 = str + "  ";
            for (int i = 0; i < childCount; i++) {
                m158d(str2, printWriter, viewGroup.getChildAt(i));
            }
        }
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.f95c);
        printWriter.print("mResumed=");
        printWriter.print(this.f96d);
        printWriter.print(" mStopped=");
        printWriter.print(this.f97e);
        printWriter.print(" mReallyStopped=");
        printWriter.println(this.f98f);
        this.f94b.m2023u(str2, fileDescriptor, printWriter, strArr);
        this.f94b.m2027y().mo2275a(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.println("View Hierarchy:");
        m158d(str + "  ", printWriter, getWindow().getDecorView());
    }

    /* renamed from: e */
    public void m159e(ComponentCallbacksC0395j componentCallbacksC0395j) {
    }

    /* renamed from: f */
    public boolean m160f(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    /* renamed from: g */
    public void m161g() {
        this.f94b.m2022t(this.f99g);
        this.f94b.m2016n();
    }

    /* renamed from: h */
    public void m162h() {
        this.f94b.m2017o();
    }

    /* renamed from: i */
    public Object m163i() {
        return null;
    }

    /* renamed from: j */
    public void m164j() {
        C0042b.m252b(this);
    }

    /* renamed from: k */
    public void m165k() {
        if (Build.VERSION.SDK_INT >= 11) {
            C0278e.m1017a(this);
        } else {
            this.f100h = true;
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f94b.m2028z();
        int i3 = i >> 16;
        if (i3 == 0) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        int i4 = i3 - 1;
        int m2026x = this.f94b.m2026x();
        if (m2026x == 0 || i4 < 0 || i4 >= m2026x) {
            Log.w("FragmentActivity", "Activity result fragment index out of range: 0x" + Integer.toHexString(i));
            return;
        }
        ComponentCallbacksC0395j componentCallbacksC0395j = this.f94b.m2025w(new ArrayList(m2026x)).get(i4);
        if (componentCallbacksC0395j != null) {
            componentCallbacksC0395j.m1780x(i & 65535, i2, intent);
            return;
        }
        Log.w("FragmentActivity", "Activity result no fragment exists for index: 0x" + Integer.toHexString(i));
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f94b.m2027y().mo2276b()) {
            return;
        }
        m164j();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f94b.m2006d(configuration);
    }

    @Override // p000.AbstractActivityC0349h, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f94b.m2004a(null);
        super.onCreate(bundle);
        C0026c c0026c = (C0026c) getLastNonConfigurationInstance();
        if (c0026c != null) {
            this.f94b.m2000D(c0026c.f105b);
        }
        if (bundle != null) {
            this.f94b.m1999C(bundle.getParcelable("android:support:fragments"), c0026c != null ? c0026c.f104a : null);
        }
        this.f94b.m2008f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i, menu) | this.f94b.m2009g(menu, getMenuInflater());
        if (Build.VERSION.SDK_INT >= 11) {
            return onCreatePanelMenu;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m157c(false);
        this.f94b.m2010h();
        this.f94b.m2020r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 5 || i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f94b.m2011i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.f94b.m2012j(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.f94b.m2007e(menuItem);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f94b.m2028z();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.f94b.m2013k(menu);
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f96d = false;
        if (this.f93a.hasMessages(2)) {
            this.f93a.removeMessages(2);
            m162h();
        }
        this.f94b.m2014l();
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f93a.removeMessages(2);
        m162h();
        this.f94b.m2024v();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0 || menu == null) {
            return super.onPreparePanel(i, view, menu);
        }
        if (this.f100h) {
            this.f100h = false;
            menu.clear();
            onCreatePanelMenu(i, menu);
        }
        return m160f(view, menu) | this.f94b.m2015m(menu);
    }

    @Override // android.app.Activity, p000.C0042b.b
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2 = (i >> 8) & 255;
        if (i2 != 0) {
            int i3 = i2 - 1;
            int m2026x = this.f94b.m2026x();
            if (m2026x == 0 || i3 < 0 || i3 >= m2026x) {
                Log.w("FragmentActivity", "Activity result fragment index out of range: 0x" + Integer.toHexString(i));
                return;
            }
            ComponentCallbacksC0395j componentCallbacksC0395j = this.f94b.m2025w(new ArrayList(m2026x)).get(i3);
            if (componentCallbacksC0395j != null) {
                componentCallbacksC0395j.m1750Q(i & 255, strArr, iArr);
                return;
            }
            Log.w("FragmentActivity", "Activity result no fragment exists for index: 0x" + Integer.toHexString(i));
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f93a.sendEmptyMessage(2);
        this.f96d = true;
        this.f94b.m2024v();
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        if (this.f97e) {
            m157c(true);
        }
        Object m163i = m163i();
        List<ComponentCallbacksC0395j> m2002F = this.f94b.m2002F();
        z0<String, AbstractC0629u> m2001E = this.f94b.m2001E();
        if (m2002F == null && m2001E == null && m163i == null) {
            return null;
        }
        C0026c c0026c = new C0026c();
        c0026c.f104a = m2002F;
        c0026c.f105b = m2001E;
        return c0026c;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Parcelable m2003G = this.f94b.m2003G();
        if (m2003G != null) {
            bundle.putParcelable("android:support:fragments", m2003G);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f97e = false;
        this.f98f = false;
        this.f93a.removeMessages(1);
        if (!this.f95c) {
            this.f95c = true;
            this.f94b.m2005c();
        }
        this.f94b.m2028z();
        this.f94b.m2024v();
        this.f94b.m2021s();
        this.f94b.m2018p();
        this.f94b.m1998B();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f94b.m2028z();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f97e = true;
        this.f93a.sendEmptyMessage(1);
        this.f94b.m2019q();
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        if (i != -1 && ((-65536) & i) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
        super.startActivityForResult(intent, i);
    }
}
