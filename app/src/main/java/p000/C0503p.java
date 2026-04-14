package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: p */
/* loaded from: classes.dex */
public final class C0503p implements Parcelable {
    public static final Parcelable.Creator<C0503p> CREATOR = new a();

    /* renamed from: a */
    public C0539q[] f2521a;

    /* renamed from: b */
    public int[] f2522b;

    /* renamed from: c */
    public C0319g[] f2523c;

    /* renamed from: p$a */
    public static class a implements Parcelable.Creator<C0503p> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0503p createFromParcel(Parcel parcel) {
            return new C0503p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0503p[] newArray(int i) {
            return new C0503p[i];
        }
    }

    public C0503p() {
    }

    public C0503p(Parcel parcel) {
        this.f2521a = (C0539q[]) parcel.createTypedArray(C0539q.CREATOR);
        this.f2522b = parcel.createIntArray();
        this.f2523c = (C0319g[]) parcel.createTypedArray(C0319g.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.f2521a, i);
        parcel.writeIntArray(this.f2522b);
        parcel.writeTypedArray(this.f2523c, i);
    }
}
