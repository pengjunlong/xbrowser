package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import p000.RunnableC0296f;

/* renamed from: g */
/* loaded from: classes.dex */
public final class C0319g implements Parcelable {
    public static final Parcelable.Creator<C0319g> CREATOR = new a();

    /* renamed from: a */
    public final int[] f1410a;

    /* renamed from: b */
    public final int f1411b;

    /* renamed from: c */
    public final int f1412c;

    /* renamed from: d */
    public final String f1413d;

    /* renamed from: e */
    public final int f1414e;

    /* renamed from: f */
    public final int f1415f;

    /* renamed from: g */
    public final CharSequence f1416g;

    /* renamed from: h */
    public final int f1417h;

    /* renamed from: i */
    public final CharSequence f1418i;

    /* renamed from: j */
    public final ArrayList<String> f1419j;

    /* renamed from: k */
    public final ArrayList<String> f1420k;

    /* renamed from: g$a */
    public static class a implements Parcelable.Creator<C0319g> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0319g createFromParcel(Parcel parcel) {
            return new C0319g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0319g[] newArray(int i) {
            return new C0319g[i];
        }
    }

    public C0319g(Parcel parcel) {
        this.f1410a = parcel.createIntArray();
        this.f1411b = parcel.readInt();
        this.f1412c = parcel.readInt();
        this.f1413d = parcel.readString();
        this.f1414e = parcel.readInt();
        this.f1415f = parcel.readInt();
        this.f1416g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1417h = parcel.readInt();
        this.f1418i = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f1419j = parcel.createStringArrayList();
        this.f1420k = parcel.createStringArrayList();
    }

    public C0319g(RunnableC0296f runnableC0296f) {
        int i = 0;
        for (RunnableC0296f.d dVar = runnableC0296f.f1218b; dVar != null; dVar = dVar.f1251a) {
            ArrayList<ComponentCallbacksC0395j> arrayList = dVar.f1259i;
            if (arrayList != null) {
                i += arrayList.size();
            }
        }
        this.f1410a = new int[(runnableC0296f.f1220d * 7) + i];
        if (!runnableC0296f.f1227k) {
            throw new IllegalStateException("Not on back stack");
        }
        int i2 = 0;
        for (RunnableC0296f.d dVar2 = runnableC0296f.f1218b; dVar2 != null; dVar2 = dVar2.f1251a) {
            int[] iArr = this.f1410a;
            int i3 = i2 + 1;
            iArr[i2] = dVar2.f1253c;
            int i4 = i3 + 1;
            ComponentCallbacksC0395j componentCallbacksC0395j = dVar2.f1254d;
            iArr[i3] = componentCallbacksC0395j != null ? componentCallbacksC0395j.f1850f : -1;
            int[] iArr2 = this.f1410a;
            int i5 = i4 + 1;
            iArr2[i4] = dVar2.f1255e;
            int i6 = i5 + 1;
            iArr2[i5] = dVar2.f1256f;
            int i7 = i6 + 1;
            iArr2[i6] = dVar2.f1257g;
            int i8 = i7 + 1;
            iArr2[i7] = dVar2.f1258h;
            ArrayList<ComponentCallbacksC0395j> arrayList2 = dVar2.f1259i;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i9 = i8 + 1;
                this.f1410a[i8] = size;
                int i10 = 0;
                while (i10 < size) {
                    this.f1410a[i9] = dVar2.f1259i.get(i10).f1850f;
                    i10++;
                    i9++;
                }
                i2 = i9;
            } else {
                iArr2[i8] = 0;
                i2 = i8 + 1;
            }
        }
        this.f1411b = runnableC0296f.f1225i;
        this.f1412c = runnableC0296f.f1226j;
        this.f1413d = runnableC0296f.f1228l;
        this.f1414e = runnableC0296f.f1230n;
        this.f1415f = runnableC0296f.f1231o;
        this.f1416g = runnableC0296f.f1232p;
        this.f1417h = runnableC0296f.f1233q;
        this.f1418i = runnableC0296f.f1234r;
        this.f1419j = runnableC0296f.f1235s;
        this.f1420k = runnableC0296f.f1236t;
    }

    /* renamed from: a */
    public RunnableC0296f m1238a(C0491o c0491o) {
        RunnableC0296f runnableC0296f = new RunnableC0296f(c0491o);
        int i = 0;
        int i2 = 0;
        while (i < this.f1410a.length) {
            RunnableC0296f.d dVar = new RunnableC0296f.d();
            int i3 = i + 1;
            dVar.f1253c = this.f1410a[i];
            if (C0491o.f2429x) {
                Log.v("FragmentManager", "Instantiate " + runnableC0296f + " op #" + i2 + " base fragment #" + this.f1410a[i3]);
            }
            int i4 = i3 + 1;
            int i5 = this.f1410a[i3];
            dVar.f1254d = i5 >= 0 ? c0491o.f2435d.get(i5) : null;
            int[] iArr = this.f1410a;
            int i6 = i4 + 1;
            dVar.f1255e = iArr[i4];
            int i7 = i6 + 1;
            dVar.f1256f = iArr[i6];
            int i8 = i7 + 1;
            dVar.f1257g = iArr[i7];
            int i9 = i8 + 1;
            dVar.f1258h = iArr[i8];
            int i10 = i9 + 1;
            int i11 = iArr[i9];
            if (i11 > 0) {
                dVar.f1259i = new ArrayList<>(i11);
                int i12 = 0;
                while (i12 < i11) {
                    if (C0491o.f2429x) {
                        Log.v("FragmentManager", "Instantiate " + runnableC0296f + " set remove fragment #" + this.f1410a[i10]);
                    }
                    dVar.f1259i.add(c0491o.f2435d.get(this.f1410a[i10]));
                    i12++;
                    i10++;
                }
            }
            i = i10;
            runnableC0296f.m1126e(dVar);
            i2++;
        }
        runnableC0296f.f1225i = this.f1411b;
        runnableC0296f.f1226j = this.f1412c;
        runnableC0296f.f1228l = this.f1413d;
        runnableC0296f.f1230n = this.f1414e;
        runnableC0296f.f1227k = true;
        runnableC0296f.f1231o = this.f1415f;
        runnableC0296f.f1232p = this.f1416g;
        runnableC0296f.f1233q = this.f1417h;
        runnableC0296f.f1234r = this.f1418i;
        runnableC0296f.f1235s = this.f1419j;
        runnableC0296f.f1236t = this.f1420k;
        runnableC0296f.m1128g(1);
        return runnableC0296f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1410a);
        parcel.writeInt(this.f1411b);
        parcel.writeInt(this.f1412c);
        parcel.writeString(this.f1413d);
        parcel.writeInt(this.f1414e);
        parcel.writeInt(this.f1415f);
        TextUtils.writeToParcel(this.f1416g, parcel, 0);
        parcel.writeInt(this.f1417h);
        TextUtils.writeToParcel(this.f1418i, parcel, 0);
        parcel.writeStringList(this.f1419j);
        parcel.writeStringList(this.f1420k);
    }
}
