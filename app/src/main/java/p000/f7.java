package p000;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.security.DigestOutputStream;

/* loaded from: classes.dex */
public final class f7 {
    /* renamed from: a */
    public static byte[] m1165a(ka kaVar) {
        DataOutputStream dataOutputStream;
        byte[] bArr = null;
        try {
            u9 u9Var = new u9();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DigestOutputStream digestOutputStream = new DigestOutputStream(byteArrayOutputStream, u9Var);
            dataOutputStream = new DataOutputStream(digestOutputStream);
            try {
                v4.m3280c(3, "FrameSerializer", "Adding frame " + kaVar.mo55a() + " payload " + kaVar.mo1455c());
                dataOutputStream.writeByte(kaVar.mo1459g());
                int i = kaVar.mo55a().f1732a;
                byte[] bArr2 = {(byte) (i >> 16), (byte) (i >> 8), (byte) (i >> 0), 0};
                for (int i2 = 0; i2 < 3; i2++) {
                    dataOutputStream.write(bArr2[i2]);
                }
                dataOutputStream.writeLong(kaVar.mo1457e());
                dataOutputStream.writeLong(kaVar.mo1456d());
                byte[] bytes = kaVar.mo1455c().getBytes("UTF-8");
                dataOutputStream.writeInt(bytes.length);
                dataOutputStream.write(bytes);
                if (kaVar.mo1458f()) {
                    digestOutputStream.on(false);
                    dataOutputStream.writeInt(u9Var.m3177a());
                }
                dataOutputStream.close();
                bArr = byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                th = th;
                try {
                    v4.m3281d(3, "FrameSerializer", "Error when generating report", th);
                    return bArr;
                } finally {
                    v5.m3298f(dataOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream = null;
        }
        return bArr;
    }
}
