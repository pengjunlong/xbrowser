package p000;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class qi {

    /* renamed from: c */
    public static qi f2756c;

    /* renamed from: a */
    public ArrayList<C0557a> f2757a = new ArrayList<>();

    /* renamed from: b */
    public HashMap<Long, ki> f2758b = new HashMap<>();

    /* renamed from: qi$a */
    public class C0557a {

        /* renamed from: a */
        public int f2759a;

        /* renamed from: b */
        public Class<?> f2760b;

        public C0557a(qi qiVar, int i, Class<?> cls) {
            this.f2759a = i;
            this.f2760b = cls;
        }
    }

    /* renamed from: d */
    public static qi m2813d() {
        if (f2756c == null) {
            f2756c = new qi();
        }
        return f2756c;
    }

    /* renamed from: a */
    public void m2814a() {
        try {
            Cursor query = uh.s0().getReadableDatabase().query("event_queue", th.f3097l, null, null, null, null, null, null);
            if (query != null) {
                if (query.moveToFirst()) {
                    do {
                        long j = query.getLong(query.getColumnIndex("tran_id"));
                        int i = query.getInt(query.getColumnIndex("event_id"));
                        String string = query.getString(query.getColumnIndex("event_params"));
                        m2815b(j);
                        if (i != 0) {
                            m2820h(j, i, string, null);
                        }
                    } while (query.moveToNext());
                }
                query.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m2815b(long j) {
        this.f2758b.remove(Long.valueOf(j));
        try {
            uh.s0().getWritableDatabase().execSQL("DELETE FROM event_queue WHERE tran_id=" + j);
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m2816c(ki kiVar) {
        this.f2758b.put(Long.valueOf(kiVar.m1929c()), kiVar);
        uh.s0().getWritableDatabase().execSQL("INSERT INTO event_queue(tran_id,event_id,event_params,status ) VALUES (" + kiVar.f2028a + ", " + kiVar.f2029b + ",'" + kiVar.f2030c + "',0)");
    }

    /* renamed from: e */
    public void m2817e(int i) {
        m2818f(i, null);
    }

    /* renamed from: f */
    public void m2818f(int i, String str) {
        m2820h(System.currentTimeMillis(), i, str, null);
    }

    /* renamed from: g */
    public void m2819g(int i, String str, Object obj) {
        m2820h(System.currentTimeMillis(), i, str, obj);
    }

    /* renamed from: h */
    public void m2820h(long j, int i, String str, Object obj) {
        Iterator<C0557a> it = this.f2757a.iterator();
        while (it.hasNext()) {
            C0557a next = it.next();
            if (next.f2759a == i) {
                try {
                    ki kiVar = (ki) next.f2760b.newInstance();
                    kiVar.m1931e(j);
                    if (!kiVar.m1930d(i, str, obj)) {
                        m2816c(kiVar);
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (InstantiationException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: i */
    public void m2821i(int i, Class<?> cls) {
        this.f2757a.add(new C0557a(this, i, cls));
    }
}
