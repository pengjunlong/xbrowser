package p000;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class q0 {

    /* renamed from: q0$a */
    public static class C0540a<T> implements Parcelable.Creator<T> {

        /* renamed from: a */
        public final r0<T> f2691a;

        public C0540a(r0<T> r0Var) {
            this.f2691a = r0Var;
        }

        @Override // android.os.Parcelable.Creator
        public T createFromParcel(Parcel parcel) {
            return this.f2691a.createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public T[] newArray(int i) {
            return this.f2691a.newArray(i);
        }
    }

    /* renamed from: a */
    public static <T> Parcelable.Creator<T> m2761a(r0<T> r0Var) {
        return Build.VERSION.SDK_INT >= 13 ? t0.m3049a(r0Var) : new C0540a(r0Var);
    }
}
