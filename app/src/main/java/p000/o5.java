package p000;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class o5 implements n5<String> {
    @Override // p000.n5
    /* renamed from: a */
    public final /* synthetic */ void mo1443a(OutputStream outputStream, String str) {
        String str2 = str;
        if (outputStream == null || str2 == null) {
            return;
        }
        byte[] bytes = str2.getBytes("utf-8");
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // p000.n5
    /* renamed from: b */
    public final /* synthetic */ String mo1444b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        v5.m3293a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toString();
    }
}
