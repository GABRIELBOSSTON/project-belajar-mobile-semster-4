package com.example.projectab3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {

    TextView textDetail;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        textDetail = view.findViewById(R.id.textDetail);

        Bundle bundle = getArguments();
        if (bundle != null) {
            String product = bundle.getString("PRODUCT_NAME");
            String quantity = bundle.getString("QUANTITY");
            String detailText = "Detail Pembelian:\nProduk: " + product + "\nJumlah: " + quantity;
            textDetail.setText(detailText);
        } else {
            textDetail.setText("Tidak ada data!");
        }

        return view;
    }
}