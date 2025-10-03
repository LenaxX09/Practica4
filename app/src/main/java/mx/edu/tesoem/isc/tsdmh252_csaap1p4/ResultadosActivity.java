package mx.edu.tesoem.isc.tsdmh252_csaap1p4;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultadosActivity extends AppCompatActivity {

    TextView lblp2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultados);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lblp2 = findViewById(R.id.lblp2);

        Bundle resultados = getIntent().getExtras();

        lblp2.setText("El resultado de la "+ resultados.getString("operacion")+ resultados.getString("n1")+ resultados.getString("signo")+ resultados.getString("n2")+ resultados.getString("nombre"));



    }
}