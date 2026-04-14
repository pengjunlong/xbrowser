package p000;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class j5 implements n5<byte[]> {
    @Override // p000.n5
    /* renamed from: a */
    public final /* synthetic */ void mo1443a(OutputStream outputStream, byte[] bArr) {
        byte[] bArr2 = bArr;
        if (outputStream == null || bArr2 == null) {
            return;
        }
        outputStream.write(bArr2, 0, bArr2.length);
    }

    @Override // p000.n5
    /* renamed from: b */
    public final /* synthetic */ byte[] mo1444b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        v5.m3293a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
