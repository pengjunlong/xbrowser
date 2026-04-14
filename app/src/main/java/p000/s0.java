package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class s0<T> implements Parcelable.ClassLoaderCreator<T> {

    /* renamed from: a */
    public final r0<T> f2892a;

    public s0(r0<T> r0Var) {
        this.f2892a = r0Var;
    }

    @Override // android.os.Parcelable.Creator
    public T createFromParcel(Parcel parcel) {
        return this.f2892a.createFromParcel(parcel, null);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public T createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return this.f2892a.createFromParcel(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public T[] newArray(int i) {
        return this.f2892a.newArray(i);
    }
}
