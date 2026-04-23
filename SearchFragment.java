package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;

import java.util.ArrayList;

import android.widget.TextView;
import android.view.View;
public class SearchFragment extends Fragment {

    EditText searchInput;
    TextView clearAll;
    ListView historyList;
    ImageView backBtn;

    ArrayList<String> history;
    SearchHistoryAdapter Sadapter;

    SharedPreferences sp;
    SharedPreferences.Editor editor;

    String SearchHashKey = "search.history";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_search, container, false);

        init(view);


        loadHistory();

        searchInput.setOnEditorActionListener((v, actionId, event) -> {

            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH
                    || (event != null && event.getKeyCode() == android.view.KeyEvent.KEYCODE_ENTER)) {

                String query = searchInput.getText().toString().trim();

                if (!query.isEmpty()) {
                    saveToHistory(query);
                    searchProduct(query);
                }

                return true;
            }
            return false;
        });

        clearAll.setOnClickListener(v -> {
            editor.remove(SearchHashKey);
            editor.apply();

            history.clear();
            Sadapter.notifyDataSetChanged();
        });

        backBtn.setOnClickListener(v -> hideKeyboard());

        return view;
    }

    void init(View view) {

        searchInput = view.findViewById(R.id.search_input);
        clearAll = view.findViewById(R.id.clear_all);
        historyList = view.findViewById(R.id.history_list);
        backBtn = view.findViewById(R.id.back_btn);

        sp = requireActivity().getSharedPreferences("app.preferences", Context.MODE_PRIVATE);
        editor = sp.edit();

        history = new ArrayList<>();
        Sadapter = new SearchHistoryAdapter(requireContext(), history, sp, SearchHashKey);
        historyList.setAdapter(Sadapter);
    }

    void saveToHistory(String query) {

//remove duplicate
        history.remove(query);

        history.add(0, query);

        Sadapter.notifyDataSetChanged();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < history.size(); i++) {
            sb.append(history.get(i));
            if (i != history.size() - 1) {
                sb.append(",");
            }
        }

        editor.putString(SearchHashKey, sb.toString()).apply();
    }

    void loadHistory() {

        history.clear();

        String data = sp.getString(SearchHashKey, "");

        if (!data.isEmpty()) {
            String[] arr = data.split(",");
            for (String s : arr) {
                if (!s.isEmpty()) history.add(s);
            }
        }

        Sadapter.notifyDataSetChanged();
    }

    void searchProduct(String query) {

        String[] products = {"Shoes", "Watch", "Bag", "Headphones", "Phone"};

        boolean found = false;

        for (String product : products) {
            if (product.toLowerCase().contains(query.toLowerCase())) {
                found = true;
                break;
            }
        }

        new AlertDialog.Builder(requireContext())
                .setMessage(found ? "Product Found." : "Product Not Found.")
                .setPositiveButton("OK", null)
                .show();
        searchInput.setText("");
    }

    void hideKeyboard() {

        View view = requireActivity().getCurrentFocus();

        if (view != null) {
            InputMethodManager imm =
                    (InputMethodManager) requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}