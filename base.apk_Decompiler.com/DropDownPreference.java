package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import com.stoopidideas.attendex.R;

public class DropDownPreference extends ListPreference {

    /* renamed from: A  reason: collision with root package name */
    public final ArrayAdapter f8280A;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.dropdownPreferenceStyle);
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, 17367049);
        this.f8280A = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = this.f8281y;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    public final void b() {
        ArrayAdapter arrayAdapter = this.f8280A;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }
}
