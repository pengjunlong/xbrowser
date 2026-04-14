package p000;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import p000.j4;

/* loaded from: classes.dex */
public final class i4 {

    /* renamed from: c */
    public static final Integer f1674c = 50;

    /* renamed from: a */
    public String f1675a;

    /* renamed from: b */
    public LinkedHashMap<String, List<String>> f1676b;

    /* renamed from: i4$a */
    public class C0371a implements q5<List<j4>> {
        public C0371a(i4 i4Var) {
        }

        @Override // p000.q5
        /* renamed from: a */
        public final n5<List<j4>> mo1442a(int i) {
            return new m5(new j4.C0399a());
        }
    }

    /* renamed from: i4$b */
    public class C0372b implements q5<List<j4>> {
        public C0372b(i4 i4Var) {
        }

        @Override // p000.q5
        /* renamed from: a */
        public final n5<List<j4>> mo1442a(int i) {
            return new m5(new j4.C0399a());
        }
    }

    /* renamed from: i4$c */
    public class C0373c implements q5<List<j4>> {
        public C0373c(i4 i4Var) {
        }

        @Override // p000.q5
        /* renamed from: a */
        public final n5<List<j4>> mo1442a(int i) {
            return new m5(new j4.C0399a());
        }
    }

    /* renamed from: i4$d */
    public class C0374d implements q5<List<j4>> {
        public C0374d(i4 i4Var) {
        }

        @Override // p000.q5
        /* renamed from: a */
        public final n5<List<j4>> mo1442a(int i) {
            return new m5(new j4.C0399a());
        }
    }

    /* renamed from: i4$e */
    public class C0375e implements q5<List<j4>> {
        public C0375e(i4 i4Var) {
        }

        @Override // p000.q5
        /* renamed from: a */
        public final n5<List<j4>> mo1442a(int i) {
            return new m5(new j4.C0399a());
        }
    }

    public i4(String str) {
        this.f1675a = str + "Main";
    }

    /* renamed from: g */
    public static void m1588g(String str) {
        v5.m3296d();
        v4.m3280c(5, "FlurryDataSenderIndex", "Deleting Index File for " + str + " file name:" + q3.m2766a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = q3.m2766a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        if (fileStreamPath.exists()) {
            v4.m3280c(5, "FlurryDataSenderIndex", "Found file for " + str + ". Deleted - " + fileStreamPath.delete());
        }
    }

    /* renamed from: h */
    public static String m1589h(String str) {
        return ".YFlurrySenderIndex.info.".concat(String.valueOf(str));
    }

    /* renamed from: k */
    public static byte[] m1590k(String str) {
        byte[] bArr;
        DataInputStream dataInputStream;
        v5.m3296d();
        v4.m3280c(5, "FlurryDataSenderIndex", "Reading block File for " + str + " file name:" + q3.m2766a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str))));
        File fileStreamPath = q3.m2766a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str)));
        DataInputStream dataInputStream2 = null;
        byte[] bArr2 = null;
        if (!fileStreamPath.exists()) {
            v4.m3280c(4, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
            return null;
        }
        v4.m3280c(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
        try {
            dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
        } catch (Throwable th) {
            th = th;
            bArr = null;
        }
        try {
            int readUnsignedShort = dataInputStream.readUnsignedShort();
            if (readUnsignedShort == 0) {
                v5.m3298f(dataInputStream);
                return null;
            }
            bArr2 = new byte[readUnsignedShort];
            dataInputStream.readFully(bArr2);
            dataInputStream.readUnsignedShort();
            v5.m3298f(dataInputStream);
            return bArr2;
        } catch (Throwable th2) {
            th = th2;
            byte[] bArr3 = bArr2;
            dataInputStream2 = dataInputStream;
            bArr = bArr3;
            try {
                v4.m3281d(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                v5.m3298f(dataInputStream2);
                return bArr;
            } catch (Throwable th3) {
                v5.m3298f(dataInputStream2);
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public final synchronized List<String> m1591a(String str) {
        ArrayList arrayList;
        DataInputStream dataInputStream;
        int readUnsignedShort;
        v5.m3296d();
        v4.m3280c(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + q3.m2766a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = q3.m2766a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        ArrayList arrayList2 = null;
        DataInputStream dataInputStream2 = null;
        if (fileStreamPath.exists()) {
            v4.m3280c(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    readUnsignedShort = dataInputStream.readUnsignedShort();
                } catch (Throwable th) {
                    th = th;
                    arrayList = null;
                }
            } catch (Throwable th2) {
                th = th2;
                arrayList = null;
            }
            if (readUnsignedShort == 0) {
                v5.m3298f(dataInputStream);
                return null;
            }
            arrayList = new ArrayList(readUnsignedShort);
            for (int i = 0; i < readUnsignedShort; i++) {
                try {
                    int readUnsignedShort2 = dataInputStream.readUnsignedShort();
                    v4.m3280c(4, "FlurryDataSenderIndex", "read iter " + i + " dataLength = " + readUnsignedShort2);
                    byte[] bArr = new byte[readUnsignedShort2];
                    dataInputStream.readFully(bArr);
                    arrayList.add(new String(bArr));
                } catch (Throwable th3) {
                    th = th3;
                    dataInputStream2 = dataInputStream;
                    try {
                        v4.m3281d(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                        arrayList2 = arrayList;
                        return arrayList2;
                    } finally {
                        v5.m3298f(dataInputStream2);
                    }
                }
            }
            dataInputStream.readUnsignedShort();
            v5.m3298f(dataInputStream);
            arrayList2 = arrayList;
        } else {
            v4.m3280c(5, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
        }
        return arrayList2;
    }

    /* renamed from: b */
    public final synchronized void m1592b() {
        LinkedList linkedList = new LinkedList(this.f1676b.keySet());
        new sa(q3.m2766a().getFileStreamPath(m1589h(this.f1675a)), ".YFlurrySenderIndex.info.", 1, new C0374d(this)).m2983c();
        if (!linkedList.isEmpty()) {
            m1594d(this.f1675a, linkedList, this.f1675a);
        }
    }

    /* renamed from: c */
    public final synchronized void m1593c(h4 h4Var, String str) {
        boolean z;
        v4.m3280c(4, "FlurryDataSenderIndex", "addBlockInfo".concat(String.valueOf(str)));
        String str2 = h4Var.f1582a;
        List<String> list = this.f1676b.get(str);
        if (list == null) {
            v4.m3280c(4, "FlurryDataSenderIndex", "New Data Key");
            list = new LinkedList<>();
            z = true;
        } else {
            z = false;
        }
        list.add(str2);
        if (list.size() > f1674c.intValue()) {
            h4.m1441b(list.get(0)).m2983c();
            list.remove(0);
        }
        this.f1676b.put(str, list);
        m1594d(str, list, ".YFlurrySenderIndex.info.");
        if (z) {
            m1592b();
        }
    }

    /* renamed from: d */
    public final synchronized void m1594d(String str, List<String> list, String str2) {
        v5.m3296d();
        v4.m3280c(5, "FlurryDataSenderIndex", "Saving Index File for " + str + " file name:" + q3.m2766a().getFileStreamPath(m1589h(str)));
        sa saVar = new sa(q3.m2766a().getFileStreamPath(m1589h(str)), str2, 1, new C0373c(this));
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new j4(it.next()));
        }
        saVar.m2982b(arrayList);
    }

    /* renamed from: e */
    public final boolean m1595e(String str, String str2) {
        boolean z;
        List<String> list = this.f1676b.get(str2);
        if (list != null) {
            h4.m1441b(str).m2983c();
            z = list.remove(str);
        } else {
            z = false;
        }
        if (list == null || list.isEmpty()) {
            m1599l(str2);
        } else {
            this.f1676b.put(str2, list);
            m1594d(str2, list, ".YFlurrySenderIndex.info.");
        }
        return z;
    }

    /* renamed from: f */
    public final void m1596f(String str) {
        List<String> m1591a = m1591a(str);
        if (m1591a == null) {
            v4.m3289l("FlurryDataSenderIndex", "No old file to replace");
            return;
        }
        for (String str2 : m1591a) {
            byte[] m1590k = m1590k(str2);
            if (m1590k == null) {
                v4.m3280c(6, "FlurryDataSenderIndex", "File does not exist");
            } else {
                v5.m3296d();
                v4.m3280c(5, "FlurryDataSenderIndex", "Saving Block File for " + str2 + " file name:" + q3.m2766a().getFileStreamPath(h4.m1440a(str2)));
                h4.m1441b(str2).m2982b(new h4(m1590k));
                v5.m3296d();
                v4.m3280c(5, "FlurryDataSenderIndex", "Deleting  block File for " + str2 + " file name:" + q3.m2766a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2))));
                File fileStreamPath = q3.m2766a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2)));
                if (fileStreamPath.exists()) {
                    v4.m3280c(5, "FlurryDataSenderIndex", "Found file for " + str2 + ". Deleted - " + fileStreamPath.delete());
                }
            }
        }
        m1594d(str, m1591a, ".YFlurrySenderIndex.info.");
        m1588g(str);
    }

    /* renamed from: i */
    public final synchronized List<String> m1597i(String str) {
        v5.m3296d();
        v4.m3280c(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + q3.m2766a().getFileStreamPath(m1589h(str)));
        List list = (List) new sa(q3.m2766a().getFileStreamPath(m1589h(str)), ".YFlurrySenderIndex.info.", 1, new C0372b(this)).m2981a();
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((j4) it.next()).f1884a);
        }
        return arrayList;
    }

    /* renamed from: j */
    public final List<String> m1598j(String str) {
        List<String> list = this.f1676b.get(str);
        return list == null ? Collections.emptyList() : new ArrayList(list);
    }

    /* renamed from: l */
    public final synchronized boolean m1599l(String str) {
        boolean m2983c;
        v5.m3296d();
        sa saVar = new sa(q3.m2766a().getFileStreamPath(m1589h(str)), ".YFlurrySenderIndex.info.", 1, new C0375e(this));
        List<String> m1598j = m1598j(str);
        if (m1598j != null && !m1598j.isEmpty()) {
            v4.m3280c(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: notSentBlocks = " + m1598j.size());
            for (String str2 : m1598j) {
                h4.m1441b(str2).m2983c();
                v4.m3280c(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: removed block = ".concat(String.valueOf(str2)));
            }
        }
        this.f1676b.remove(str);
        m2983c = saVar.m2983c();
        m1592b();
        return m2983c;
    }
}
