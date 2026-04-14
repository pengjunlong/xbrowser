package p000;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* renamed from: q */
/* loaded from: classes.dex */
public final class C0539q implements Parcelable {
    public static final Parcelable.Creator<C0539q> CREATOR = new a();

    /* renamed from: a */
    public final String f2680a;

    /* renamed from: b */
    public final int f2681b;

    /* renamed from: c */
    public final boolean f2682c;

    /* renamed from: d */
    public final int f2683d;

    /* renamed from: e */
    public final int f2684e;

    /* renamed from: f */
    public final String f2685f;

    /* renamed from: g */
    public final boolean f2686g;

    /* renamed from: h */
    public final boolean f2687h;

    /* renamed from: i */
    public final Bundle f2688i;

    /* renamed from: j */
    public Bundle f2689j;

    /* renamed from: k */
    public ComponentCallbacksC0395j f2690k;

    /* renamed from: q$a */
    public static class a implements Parcelable.Creator<C0539q> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0539q createFromParcel(Parcel parcel) {
            return new C0539q(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0539q[] newArray(int i) {
            return new C0539q[i];
        }
    }

    public C0539q(Parcel parcel) {
        this.f2680a = parcel.readString();
        this.f2681b = parcel.readInt();
        this.f2682c = parcel.readInt() != 0;
        this.f2683d = parcel.readInt();
        this.f2684e = parcel.readInt();
        this.f2685f = parcel.readString();
        this.f2686g = parcel.readInt() != 0;
        this.f2687h = parcel.readInt() != 0;
        this.f2688i = parcel.readBundle();
        this.f2689j = parcel.readBundle();
    }

    public C0539q(ComponentCallbacksC0395j componentCallbacksC0395j) {
        this.f2680a = componentCallbacksC0395j.getClass().getName();
        this.f2681b = componentCallbacksC0395j.f1850f;
        this.f2682c = componentCallbacksC0395j.f1859o;
        this.f2683d = componentCallbacksC0395j.f1867w;
        this.f2684e = componentCallbacksC0395j.f1868x;
        this.f2685f = componentCallbacksC0395j.f1869y;
        this.f2686g = componentCallbacksC0395j.f1821B;
        this.f2687h = componentCallbacksC0395j.f1820A;
        this.f2688i = componentCallbacksC0395j.f1852h;
    }

    /* renamed from: a */
    public ComponentCallbacksC0395j m2758a(AbstractC0450m abstractC0450m, ComponentCallbacksC0395j componentCallbacksC0395j) {
        ComponentCallbacksC0395j componentCallbacksC0395j2 = this.f2690k;
        if (componentCallbacksC0395j2 != null) {
            return componentCallbacksC0395j2;
        }
        Context m2202h = abstractC0450m.m2202h();
        Bundle bundle = this.f2688i;
        if (bundle != null) {
            bundle.setClassLoader(m2202h.getClassLoader());
        }
        this.f2690k = ComponentCallbacksC0395j.m1732q(m2202h, this.f2680a, this.f2688i);
        Bundle bundle2 = this.f2689j;
        if (bundle2 != null) {
            bundle2.setClassLoader(m2202h.getClassLoader());
            this.f2690k.f1848d = this.f2689j;
        }
        this.f2690k.q0(this.f2681b, componentCallbacksC0395j);
        ComponentCallbacksC0395j componentCallbacksC0395j3 = this.f2690k;
        componentCallbacksC0395j3.f1859o = this.f2682c;
        componentCallbacksC0395j3.f1861q = true;
        componentCallbacksC0395j3.f1867w = this.f2683d;
        componentCallbacksC0395j3.f1868x = this.f2684e;
        componentCallbacksC0395j3.f1869y = this.f2685f;
        componentCallbacksC0395j3.f1821B = this.f2686g;
        componentCallbacksC0395j3.f1820A = this.f2687h;
        componentCallbacksC0395j3.f1863s = abstractC0450m.f2195d;
        if (C0491o.f2429x) {
            Log.v("FragmentManager", "Instantiated fragment " + this.f2690k);
        }
        return this.f2690k;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2680a);
        parcel.writeInt(this.f2681b);
        parcel.writeInt(this.f2682c ? 1 : 0);
        parcel.writeInt(this.f2683d);
        parcel.writeInt(this.f2684e);
        parcel.writeString(this.f2685f);
        parcel.writeInt(this.f2686g ? 1 : 0);
        parcel.writeInt(this.f2687h ? 1 : 0);
        parcel.writeBundle(this.f2688i);
        parcel.writeBundle(this.f2689j);
    }
}
