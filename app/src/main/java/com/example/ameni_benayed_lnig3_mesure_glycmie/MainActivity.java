package com.example.ameni_benayed_lnig3_mesure_glycmie;



import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private Button btnconsulter;
    private TextView msg;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        btnconsulter=findViewById(R.id.btnconsulter);
        msg=findViewById(R.id.msg);
        btnconsulter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                msg.setText("félicitation");

            }
        });


        }}





//    public void calculer(View view) {
//        Toast.makeText(this, "🎉 Félicitations !", Toast.LENGTH_LONG).show();
//    }

