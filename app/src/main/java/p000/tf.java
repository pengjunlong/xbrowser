package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import java.io.File;

/* loaded from: classes.dex */
public class tf extends ye implements View.OnClickListener {

    /* renamed from: a */
    public BrowserActivity f3079a;

    /* renamed from: b */
    public String f3080b;

    /* renamed from: tf$a */
    public class ViewOnClickListenerC0624a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f3081a;

        /* renamed from: b */
        public final /* synthetic */ String f3082b;

        /* renamed from: c */
        public final /* synthetic */ File f3083c;

        public ViewOnClickListenerC0624a(EditText editText, String str, File file) {
            this.f3081a = editText;
            this.f3082b = str;
            this.f3083c = file;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String trim = this.f3081a.getText().toString().trim();
            String str = this.f3082b + "/" + trim;
            boolean isDirectory = this.f3083c.isDirectory();
            int m2786m = qc.m2786m(trim);
            String str2 = oc.m2539p(this.f3083c.lastModified()) + "   " + oc.m2535l(this.f3083c.length());
            if (!tf.this.f3080b.equals(str)) {
                if (qc.m2785l(str)) {
                    Toast.makeText(tf.this.f3079a, "File existed ", 0).show();
                } else {
                    qc.m2788o(tf.this.f3080b, str);
                    tf.this.f3079a.m666Z("native_call_update_file_node(\"" + tf.this.f3080b + "\"," + (isDirectory ? 1 : 0) + "," + m2786m + ",\"" + trim + "\",\"" + str2 + "\")");
                }
            }
            tf.this.dismiss();
        }
    }

    /* renamed from: tf$b */
    public class ViewOnClickListenerC0625b implements View.OnClickListener {
        public ViewOnClickListenerC0625b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            tf.this.dismiss();
        }
    }

    public tf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3079a = null;
        this.f3080b = null;
        this.f3079a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_single_text_field);
        EditText editText = (EditText) findViewById(R.id.edit_text);
        String str = this.f3080b;
        String substring = str.substring(0, str.lastIndexOf("/"));
        Button button = (Button) findViewById(R.id.btn_ok);
        File file = new File(this.f3080b);
        editText.setText(file.getName());
        button.setOnClickListener(new ViewOnClickListenerC0624a(editText, substring, file));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0625b());
    }

    /* renamed from: b */
    public void m3132b(String str) {
        this.f3080b = str;
        show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
