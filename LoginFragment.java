package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.content.Intent;
public class LoginFragment extends Fragment {

    EditText email_input, password_input;
    Button loginButton;

    SharedPreferences sharedpref;
    SharedPreferences.Editor editor;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        View view = inflater.inflate(R.layout.fragment_login, container, false);

        init();

        email_input = view.findViewById(R.id.et_login_email);
        password_input = view.findViewById(R.id.et_login_password);
        loginButton = view.findViewById(R.id.button_login);

        loginButton.setOnClickListener(v -> {

            String email = email_input.getText().toString();
            String password = password_input.getText().toString();


            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireActivity(), "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }


            String savedEmail = sharedpref.getString("user.email", "");
            String savedPassword = sharedpref.getString("user.password", "");


            if (email.equals(savedEmail) && password.equals(savedPassword)) {


                editor.putBoolean("user.logged_in", true);
                editor.apply();

                Toast.makeText(requireActivity(), "Login Successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(requireActivity(), MainActivity.class);
                startActivity(intent);
                requireActivity().finish();

            } else {

                Toast.makeText(requireActivity(), "Invalid credentials", Toast.LENGTH_SHORT).show();

            }

        });

        return view;
    }

    private void init()
    {
        sharedpref = requireActivity().getSharedPreferences("user.preferences", requireActivity().MODE_PRIVATE);
        editor = sharedpref.edit();
    }
}