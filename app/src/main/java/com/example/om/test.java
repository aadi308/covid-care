package com.example.om;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static android.widget.Toast.makeText;

public class test extends AppCompatActivity {
    EditText user_name, user_contact, user_address, user_age;
    EditText problem;
    String gender="";
    String tempreature="";
    String selfquarantine="";
    String drycough="";
    String fatigue="";
    String sorethroat="";
    String shortness="";
    String pain="";
    String diahorrea="";
    String runny="";
    String nausea="";
    String returnfrom="";
    RadioButton male, female, others, normal, fever, high, yes, no;
    Button submit;

    FirebaseDatabase rootnode;
    DatabaseReference reference;




    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        user_name = findViewById(R.id.name);
        user_contact = findViewById(R.id.contact);
        user_address = findViewById(R.id.address);
        user_age= findViewById(R.id.age);
        problem = findViewById(R.id.problem);
        male = findViewById(R.id.male);
        female = findViewById(R.id.female);
        others = findViewById(R.id.others);
        normal = findViewById(R.id.normal);
        others = findViewById(R.id.others);
        fever = findViewById(R.id.fever);
        high = findViewById(R.id.high);
        yes = findViewById(R.id.yes1);
        no = findViewById(R.id.no1);
        yes = findViewById(R.id.yes2);
        no = findViewById(R.id.no2);
        yes = findViewById(R.id.yes3);
        no = findViewById(R.id.no3);
        yes = findViewById(R.id.yes4);
        no = findViewById(R.id.no4);
        yes = findViewById(R.id.yes5);
        no = findViewById(R.id.no5);
        yes = findViewById(R.id.yes6);
        no = findViewById(R.id.no6);
        yes = findViewById(R.id.yes7);
        no = findViewById(R.id.no7);
        yes = findViewById(R.id.yes8);
        no = findViewById(R.id.no8);
        yes = findViewById(R.id.yes9);
        no = findViewById(R.id.no9);
        submit = findViewById(R.id.submit);

      submit.setOnClickListener(new View.OnClickListener() {
          @SuppressLint("SetTextI18n")
          @Override
          public void onClick(View v) {
              rootnode = FirebaseDatabase.getInstance();
              reference = rootnode.getReference("user");

              String name = user_name.getText().toString();
              String contact = user_contact.getText().toString();
              String address = user_address.getText().toString();
              String age = user_age.getText().toString();
              String pro = problem.getText().toString();
              String regex = "\\d{10}";
              //Creating a pattern object
              Pattern pattern = Pattern.compile(regex);
              //Creating a Matcher object
              Matcher matcher = pattern.matcher(contact);
              //Verifying whether given phone number is valid
              if(matcher.matches()) {
                 user_contact.setText("Valid number");
              } else {
                  user_contact.setError("Given phone number is not valid");
              }

              if (TextUtils.isEmpty(contact)){
                  user_contact.setError("contact is required");
                  return;
              }
              if (TextUtils.isEmpty(name)){
                  user_name.setError("Full name is required");
                  return;
              }
              if (TextUtils.isEmpty(address)){
                  user_address.setError("address is required");
                  return;
              }

              if (male.isChecked()){
                  gender ="male";
              }
              if (female.isChecked()) {
                  gender = "female";
              }
              if (others.isChecked()){
                  gender = "others";
              }
              if (yes.isChecked()){
                  tempreature ="yes";
              }
              if (no.isChecked()){
                  tempreature = "no";
              }
              if (yes.isChecked()){
                  selfquarantine ="yes";
              }
              if (no.isChecked()){
                  selfquarantine="no";
              }
              if (yes.isChecked()){
                  drycough ="yes";
              }
              if (no.isChecked()){
                  drycough ="no";
              }
              if (yes.isChecked()){
                  fatigue ="yes";
              }
              if (no.isChecked()){
                  fatigue ="no";
              }
              if (yes.isChecked()){
                  sorethroat ="yes";
              }
              if (no.isChecked()){
                  sorethroat ="no";
              }
              if (yes.isChecked()){
                  shortness ="yes";
              }
              if (no.isChecked()){
                  shortness ="no";
              }
              if (yes.isChecked()){
                  pain ="yes";
              }
              if (no.isChecked()){
                  pain ="no";
              }
              if (yes.isChecked()){
                  diahorrea ="yes";
              }
              if (no.isChecked()){
                  diahorrea ="no";
              }
              if (yes.isChecked()){
                  runny ="yes";
              }
              if (no.isChecked()){
                  runny ="no";
              }
              if (yes.isChecked()){
                  nausea ="yes";
              }
              if (no.isChecked()){
                  nausea ="no";
              }
              if (yes.isChecked()){
                  returnfrom ="yes";
              }
              if (no.isChecked()) {
                  returnfrom = "no";
              }


              UserHelperClass helperClass = new UserHelperClass(
                     name,
                      contact,
                      address,
                      age,
                      pro,
                      gender,
                      tempreature,
                      selfquarantine,
                      drycough,
                      fatigue,
                      sorethroat,
                      shortness,
                      pain,
                      diahorrea,
                      runny,
                      nausea,
                      returnfrom
              );

              reference.child(contact).setValue(helperClass).addOnCompleteListener(new OnCompleteListener<Void>() {
                  @Override
                  public void onComplete(@NonNull Task<Void> task) {
                      makeText(test.this, "Thanks for submitting,call in 9811460557 in emergency" , Toast.LENGTH_LONG).show();
                      startActivity(new Intent(getApplicationContext(),test.class));
                  }
              });


          }
      });


    }


}