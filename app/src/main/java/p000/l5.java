package p000;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public final class l5<ObjectType> extends k5<ObjectType> {
    public l5(n5<ObjectType> n5Var) {
        super(n5Var);
    }

    @Override // p000.k5, p000.n5
    /* renamed from: a */
    public final void mo1443a(OutputStream outputStream, ObjectType objecttype) {
        GZIPOutputStream gZIPOutputStream;
        if (outputStream != null) {
            GZIPOutputStream gZIPOutputStream2 = null;
            try {
                gZIPOutputStream = new GZIPOutputStream(outputStream);
            } catch (Throwable th) {
                th = th;
            }
            try {
                super.mo1443a(gZIPOutputStream, objecttype);
                v5.m3298f(gZIPOutputStream);
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream2 = gZIPOutputStream;
                v5.m3298f(gZIPOutputStream2);
                throw th;
            }
        }
    }

    @Override // p000.k5, p000.n5
    /* renamed from: b */
    public final ObjectType mo1444b(InputStream inputStream) {
        GZIPInputStream gZIPInputStream = null;
        if (inputStream == null) {
            return null;
        }
        try {
            GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
            try {
                ObjectType objecttype = (ObjectType) super.mo1444b(gZIPInputStream2);
                v5.m3298f(gZIPInputStream2);
                return objecttype;
            } catch (Throwable th) {
                th = th;
                gZIPInputStream = gZIPInputStream2;
                v5.m3298f(gZIPInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
