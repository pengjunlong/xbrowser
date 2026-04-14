package p000;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000.a6;

/* loaded from: classes.dex */
public final class pa extends c6 implements oa {

    /* renamed from: i */
    public qa f2560i;

    /* renamed from: j */
    public la f2561j;

    /* renamed from: pa$a */
    public class C0518a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ oa f2562c;

        public C0518a(oa oaVar) {
            this.f2562c = oaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            pa.this.f2560i = new qa(i6.m1605c(), this.f2562c);
            pa.this.f2560i.startWatching();
        }
    }

    /* renamed from: pa$b */
    public class C0519b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ List f2564c;

        public C0519b(List list) {
            this.f2564c = list;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            v4.m3280c(2, "VNodeFileProcessor", "Number of files already pending: in VNodeListener " + this.f2564c.size());
            ArrayList arrayList = new ArrayList();
            for (File file : this.f2564c) {
                if (file.exists()) {
                    arrayList.add(file.getAbsolutePath());
                }
            }
            if (pa.this.f2561j != null) {
                pa.this.f2561j.mo301i(arrayList);
            }
        }
    }

    public pa(la laVar) {
        super("VNodeFileProcessor", a6.m48a(a6.EnumC0007b.DATA_PROCESSOR));
        this.f2560i = null;
        this.f2561j = laVar;
    }

    @Override // p000.oa
    /* renamed from: g */
    public final void mo2486g(String str) {
        File file = new File(i6.m1605c() + File.separator + str);
        if (file.exists()) {
            m2616i(Arrays.asList(file));
        }
    }

    /* renamed from: i */
    public final void m2616i(List<File> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        mo395l(new C0519b(list));
    }
}
