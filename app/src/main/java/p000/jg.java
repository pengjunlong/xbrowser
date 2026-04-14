package p000;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public abstract class jg extends ye {

    /* renamed from: a */
    public String f1903a;

    /* renamed from: b */
    public int f1904b;

    /* renamed from: jg$a */
    public class ViewOnClickListenerC0404a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f1905a;

        public ViewOnClickListenerC0404a(EditText editText) {
            this.f1905a = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            jg.this.mo798b(this.f1905a.getText().toString());
            jg.this.dismiss();
        }
    }

    /* renamed from: jg$b */
    public class ViewOnClickListenerC0405b implements View.OnClickListener {
        public ViewOnClickListenerC0405b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            jg.this.dismiss();
        }
    }

    public jg(BrowserActivity browserActivity, int i) {
        super(browserActivity);
        this.f1903a = null;
        this.f1904b = i;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_single_text_field);
        EditText editText = (EditText) findViewById(R.id.edit_text);
        Button button = (Button) findViewById(R.id.btn_ok);
        editText.setText(this.f1903a);
        int i = this.f1904b;
        if (i != 0) {
            editText.setHint(i);
        }
        button.setOnClickListener(new ViewOnClickListenerC0404a(editText));
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new ViewOnClickListenerC0405b());
    }

    /* renamed from: b */
    public abstract void mo798b(String str);
}
