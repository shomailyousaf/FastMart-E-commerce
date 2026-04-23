package com.example.assignment2_23l_0502;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.SharedPreferences;
import android.widget.EditText;
import android.widget.Button;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

public class SignupFragment extends Fragment {

    EditText email_input, password_input, confirmPassword_input;
    Button signupButton;
    SharedPreferences sharedpref;
    SharedPreferences.Editor editor;






    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_signup, container, false);

        init();
        email_input = view.findViewById(R.id.et_signup_email);
        password_input = view.findViewById(R.id.et_signup_password);
        confirmPassword_input = view.findViewById(R.id.et_signup_confirm_password);
        signupButton = view.findViewById(R.id.button_signup);

        signupButton.setOnClickListener(v -> {

            String email = email_input.getText().toString();
            String password = password_input.getText().toString();
            String confirmPassword = confirmPassword_input.getText().toString();


            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(getContext(), "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(getContext(), "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }




            editor.putString("user.email", email);
            editor.putString("user.password", password);

            editor.apply();
            Toast.makeText(getContext(), "Signup successful", Toast.LENGTH_SHORT).show();



        });
        return view;
    }
    private void init()
    {
        sharedpref = requireActivity().getSharedPreferences("user.preferences", requireActivity().MODE_PRIVATE);

         editor = sharedpref.edit();
    }
}