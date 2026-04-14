package p000;

import android.annotation.TargetApi;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.util.Log;
import java.io.File;

/* renamed from: a */
/* loaded from: classes.dex */
public class C0000a {

    /* renamed from: b */
    public static final String f0b = "a";

    /* renamed from: a */
    public final PrintAttributes f1a;

    /* renamed from: a$a */
    public class a extends PrintDocumentAdapter.LayoutResultCallback {

        /* renamed from: a */
        public final /* synthetic */ PrintDocumentAdapter f2a;

        /* renamed from: b */
        public final /* synthetic */ File f3b;

        /* renamed from: c */
        public final /* synthetic */ String f4c;

        /* renamed from: a$a$a, reason: collision with other inner class name */
        public class C0785a extends PrintDocumentAdapter.WriteResultCallback {
            public C0785a(a aVar) {
            }

            @Override // android.print.PrintDocumentAdapter.WriteResultCallback
            public void onWriteFinished(PageRange[] pageRangeArr) {
                super.onWriteFinished(pageRangeArr);
            }
        }

        public a(PrintDocumentAdapter printDocumentAdapter, File file, String str) {
            this.f2a = printDocumentAdapter;
            this.f3b = file;
            this.f4c = str;
        }

        @Override // android.print.PrintDocumentAdapter.LayoutResultCallback
        public void onLayoutFinished(PrintDocumentInfo printDocumentInfo, boolean z) {
            this.f2a.onWrite(new PageRange[]{PageRange.ALL_PAGES}, C0000a.this.m1b(this.f3b, this.f4c), new CancellationSignal(), new C0785a(this));
        }
    }

    public C0000a(PrintAttributes printAttributes) {
        this.f1a = printAttributes;
    }

    /* renamed from: b */
    public final ParcelFileDescriptor m1b(File file, String str) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        try {
            file2.createNewFile();
            return ParcelFileDescriptor.open(file2, 805306368);
        } catch (Exception e) {
            Log.e(f0b, "Failed to open ParcelFileDescriptor", e);
            return null;
        }
    }

    @TargetApi(19)
    /* renamed from: c */
    public void m2c(PrintDocumentAdapter printDocumentAdapter, File file, String str) {
        printDocumentAdapter.onLayout(null, this.f1a, null, new a(printDocumentAdapter, file, str), null);
    }
}
