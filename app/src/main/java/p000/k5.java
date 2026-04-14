package p000;

import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class k5<ObjectType> implements n5<ObjectType> {

    /* renamed from: a */
    public final n5<ObjectType> f1951a;

    public k5(n5<ObjectType> n5Var) {
        this.f1951a = n5Var;
    }

    @Override // p000.n5
    /* renamed from: a */
    public void mo1443a(OutputStream outputStream, ObjectType objecttype) {
        n5<ObjectType> n5Var = this.f1951a;
        if (n5Var == null || outputStream == null || objecttype == null) {
            return;
        }
        n5Var.mo1443a(outputStream, objecttype);
    }

    @Override // p000.n5
    /* renamed from: b */
    public ObjectType mo1444b(InputStream inputStream) {
        n5<ObjectType> n5Var = this.f1951a;
        if (n5Var == null || inputStream == null) {
            return null;
        }
        return n5Var.mo1444b(inputStream);
    }
}
