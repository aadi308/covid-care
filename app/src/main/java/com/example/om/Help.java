package com.example.om;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Help extends AppCompatActivity {
    EditText user_suspected, user_age, user_contact, user_address, suspected_contact, user_place;

    Button submit;

    FirebaseDatabase rootnode;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        user_suspected = findViewById(R.id.suspected);
        user_age = findViewById(R.id.age);
        user_contact = findViewById(R.id.contact);
        user_address = findViewById(R.id.address);
        suspected_contact = findViewById(R.id.suscontact);
        user_place = findViewById(R.id.place);
        submit = findViewById(R.id.submit);

        submit.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                rootnode = FirebaseDatabase.getInstance();
                reference = rootnode.getReference("user");

                String suspected = user_suspected.getText().toString();
                String age = user_age.getText().toString();
                String contact = user_contact.getText().toString();
                String address = user_address.getText().toString();
                String sus_contact = suspected_contact.getText().toString();
                String place = user_place.getText().toString();

                String regex = "\\d{10}";
                //Creating a pattern object
                Pattern pattern = Pattern.compile(regex);
                //Creating a Matcher object
                Matcher matcher = pattern.matcher(contact);
                //Verifying whether given phone number is valid
                if(matcher.matches()) {
                    user_contact.setText(contact);
                }
                else{
                    user_contact.setError("Given phone number is not valid");
                }
                if(matcher.matches()) {
                    suspected_contact.setText("Valid number");
                }
                else {
                    suspected_contact.setError("Given phone number is not valid");
                }


                if (TextUtils.isEmpty(contact)){
                    user_contact.setError("contact is required");
                    return;
                }
                if (TextUtils.isEmpty(suspected)){
                    user_suspected.setError("Full Name is required");
                    return;
                }
                if (TextUtils.isEmpty(address)){
                    user_address.setError("contact is required");
                    return;
                }

                final SuspectHelp help = new SuspectHelp(
                        suspected,
                        age,
                        contact,
                        address,
                        sus_contact,
                        place
                        );
                    reference.child(suspected).setValue(help).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            Toast.makeText(Help.this, "submitted", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(getApplicationContext(),Help.class));
                        }
                    });





            }
        });
    }
}