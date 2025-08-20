package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class CodeEditTextBinding implements ViewBinding {
    public final EditText codeEditText;
    private final EditText rootView;

    private CodeEditTextBinding(EditText rootView, EditText codeEditText) {
        this.rootView = rootView;
        this.codeEditText = codeEditText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public EditText getRoot() {
        return this.rootView;
    }

    public static CodeEditTextBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CodeEditTextBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.code_edit_text, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static CodeEditTextBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        EditText editText = (EditText) rootView;
        return new CodeEditTextBinding(editText, editText);
    }
}
