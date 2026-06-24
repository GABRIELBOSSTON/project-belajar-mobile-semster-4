package com.example.projectab3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.fragment.app.Fragment;

public class InputFragment extends Fragment {

    EditText editProduct, editQuantity;
    Button btnCheckout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_input, container, false);

        editProduct = view.findViewById(R.id.editProduct);
        editQuantity = view.findViewById(R.id.editQuantity);
        btnCheckout = view.findViewById(R.id.btnCheckout);

        btnCheckout.setOnClickListener(v -> {
            String product = editProduct.getText().toString();
            String quantity = editQuantity.getText().toString();
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showDetail(product, quantity);
            }
        });

        return view;
    }
}