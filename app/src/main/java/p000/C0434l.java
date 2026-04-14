package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: l */
/* loaded from: classes.dex */
public class C0434l {

    /* renamed from: a */
    public final AbstractC0450m<?> f2083a;

    public C0434l(AbstractC0450m<?> abstractC0450m) {
        this.f2083a = abstractC0450m;
    }

    /* renamed from: b */
    public static final C0434l m1996b(AbstractC0450m<?> abstractC0450m) {
        return new C0434l(abstractC0450m);
    }

    /* renamed from: A */
    public View m1997A(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f2083a.f2195d.onCreateView(view, str, context, attributeSet);
    }

    /* renamed from: B */
    public void m1998B() {
        this.f2083a.m2207t();
    }

    /* renamed from: C */
    public void m1999C(Parcelable parcelable, List<ComponentCallbacksC0395j> list) {
        this.f2083a.f2195d.m2432W(parcelable, list);
    }

    /* renamed from: D */
    public void m2000D(z0<String, AbstractC0629u> z0Var) {
        this.f2083a.m2208u(z0Var);
    }

    /* renamed from: E */
    public z0<String, AbstractC0629u> m2001E() {
        return this.f2083a.m2209v();
    }

    /* renamed from: F */
    public List<ComponentCallbacksC0395j> m2002F() {
        return this.f2083a.f2195d.m2433X();
    }

    /* renamed from: G */
    public Parcelable m2003G() {
        return this.f2083a.f2195d.m2434Z();
    }

    /* renamed from: a */
    public void m2004a(ComponentCallbacksC0395j componentCallbacksC0395j) {
        AbstractC0450m<?> abstractC0450m = this.f2083a;
        abstractC0450m.f2195d.m2437e(abstractC0450m, abstractC0450m, componentCallbacksC0395j);
    }

    /* renamed from: c */
    public void m2005c() {
        this.f2083a.f2195d.m2441i();
    }

    /* renamed from: d */
    public void m2006d(Configuration configuration) {
        this.f2083a.f2195d.m2442j(configuration);
    }

    /* renamed from: e */
    public boolean m2007e(MenuItem menuItem) {
        return this.f2083a.f2195d.m2443k(menuItem);
    }

    /* renamed from: f */
    public void m2008f() {
        this.f2083a.f2195d.m2444l();
    }

    /* renamed from: g */
    public boolean m2009g(Menu menu, MenuInflater menuInflater) {
        return this.f2083a.f2195d.m2445m(menu, menuInflater);
    }

    /* renamed from: h */
    public void m2010h() {
        this.f2083a.f2195d.m2446n();
    }

    /* renamed from: i */
    public void m2011i() {
        this.f2083a.f2195d.m2448p();
    }

    /* renamed from: j */
    public boolean m2012j(MenuItem menuItem) {
        return this.f2083a.f2195d.m2449q(menuItem);
    }

    /* renamed from: k */
    public void m2013k(Menu menu) {
        this.f2083a.f2195d.m2450r(menu);
    }

    /* renamed from: l */
    public void m2014l() {
        this.f2083a.f2195d.m2451s();
    }

    /* renamed from: m */
    public boolean m2015m(Menu menu) {
        return this.f2083a.f2195d.m2452t(menu);
    }

    /* renamed from: n */
    public void m2016n() {
        this.f2083a.f2195d.m2453u();
    }

    /* renamed from: o */
    public void m2017o() {
        this.f2083a.f2195d.m2454v();
    }

    /* renamed from: p */
    public void m2018p() {
        this.f2083a.f2195d.m2455w();
    }

    /* renamed from: q */
    public void m2019q() {
        this.f2083a.f2195d.m2456x();
    }

    /* renamed from: r */
    public void m2020r() {
        this.f2083a.m2197c();
    }

    /* renamed from: s */
    public void m2021s() {
        this.f2083a.m2198d();
    }

    /* renamed from: t */
    public void m2022t(boolean z) {
        this.f2083a.m2199e(z);
    }

    /* renamed from: u */
    public void m2023u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f2083a.m2200f(str, fileDescriptor, printWriter, strArr);
    }

    /* renamed from: v */
    public boolean m2024v() {
        return this.f2083a.f2195d.m2457y();
    }

    /* renamed from: w */
    public List<ComponentCallbacksC0395j> m2025w(List<ComponentCallbacksC0395j> list) {
        if (this.f2083a.f2195d.f2435d == null) {
            return null;
        }
        if (list == null) {
            list = new ArrayList<>(m2026x());
        }
        list.addAll(this.f2083a.f2195d.f2435d);
        return list;
    }

    /* renamed from: x */
    public int m2026x() {
        ArrayList<ComponentCallbacksC0395j> arrayList = this.f2083a.f2195d.f2435d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* renamed from: y */
    public AbstractC0474n m2027y() {
        return this.f2083a.m2203i();
    }

    /* renamed from: z */
    public void m2028z() {
        this.f2083a.f2195d.m2426Q();
    }
}
