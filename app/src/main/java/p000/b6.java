package p000;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.PriorityQueue;
import p000.a6;

/* loaded from: classes.dex */
public final class b6 extends c6 implements la {

    /* renamed from: i */
    public PriorityQueue<String> f199i;

    /* renamed from: j */
    public g4 f200j;

    /* renamed from: k */
    public g4 f201k;

    /* renamed from: b6$a */
    public class C0048a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ List f202c;

        public C0048a(List list) {
            this.f202c = list;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            b6.this.f199i.addAll(this.f202c);
            b6.this.m302u();
        }
    }

    /* renamed from: b6$b */
    public class C0049b implements f4 {
        public C0049b(b6 b6Var) {
        }

        @Override // p000.f4
        /* renamed from: a */
        public final void mo303a() {
            b6.m296s(true);
        }

        @Override // p000.f4
        /* renamed from: d */
        public final void mo304d() {
            b6.m296s(false);
        }
    }

    public b6() {
        super("FrameLogDataSender", a6.m48a(a6.EnumC0007b.CORE));
        this.f199i = null;
        this.f199i = new PriorityQueue<>(4, new k6());
        this.f200j = new l4();
        this.f201k = new k4();
    }

    /* renamed from: s */
    public static /* synthetic */ void m296s(boolean z) {
        e6.m1041a().m1042b(new w9(new x9(z)));
    }

    /* renamed from: t */
    public static byte[] m297t(File file) {
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        byte[] bArr2 = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                int read = fileInputStream.read(bArr, 0, length);
                if (read < length) {
                    int i = length - read;
                    while (i > 0) {
                        int read2 = fileInputStream.read(bArr2, 0, i);
                        System.arraycopy(bArr2, 0, bArr, length - i, read2);
                        i -= read2;
                    }
                }
            } catch (IOException e) {
                v4.m3280c(6, "FrameLogDataSender", "Error reading file. ".concat(String.valueOf(e)));
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    @Override // p000.la
    /* renamed from: a */
    public final void mo299a() {
        this.f200j.m1254a();
        this.f201k.m1254a();
    }

    /* renamed from: g */
    public final synchronized void m300g(String str) {
        v4.m3289l("FrameLogDataSender", "File upload status: ".concat(String.valueOf(str)));
        v4.m3280c(2, "FrameLogDataSender", "Deleting file " + str + " deleted " + i6.m1604b(str));
        m302u();
    }

    @Override // p000.la
    /* renamed from: i */
    public final void mo301i(List<String> list) {
        if (list.size() == 0) {
            v4.m3280c(6, "FrameLogDataSender", "File List is null or empty");
            return;
        }
        v4.m3289l("FrameLogDataSender", "Number of files being added:" + list.toString());
        mo395l(new C0048a(list));
    }

    /* renamed from: u */
    public final void m302u() {
        v4.m3289l("FrameLogDataSender", " Starting processNextFile " + this.f199i.size());
        if (this.f199i.peek() == null) {
            v4.m3289l("FrameLogDataSender", "No file present to process.");
            return;
        }
        String poll = this.f199i.poll();
        if (!i6.m1606d(poll)) {
            v4.m3280c(6, "FrameLogDataSender", "Something wrong with the file. File does not exist.");
            return;
        }
        v4.m3289l("FrameLogDataSender", "Starting to upload file: ".concat(String.valueOf(poll)));
        byte[] bArr = new byte[0];
        try {
            bArr = m297t(new File(poll));
        } catch (IOException e) {
            v4.m3280c(6, "FrameLogDataSender", "Error in getting bytes form the file: " + e.getMessage());
        }
        String m291b = b4.m289a().m291b();
        StringBuilder sb = new StringBuilder();
        e4.m1038a();
        sb.append(311);
        this.f200j.m1257v(bArr, m291b, sb.toString());
        this.f200j.m1256u(new C0049b(this));
        m300g(poll);
        v4.m3289l("FrameLogDataSender", "File appended for upload: ".concat(String.valueOf(poll)));
    }
}
