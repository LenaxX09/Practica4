package mx.edu.tesoem.isc.tsdmh252_csaap1p4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText primernumero, segundonumero;

    Button btnsuma, btnresta, btnmul, btndiv,btncuadrado, btnpotencia,btnraiz;

    TextView textresultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        primernumero = findViewById(R.id.primernumero);
        segundonumero = findViewById(R.id.segundonumero);
        btnsuma = findViewById(R.id.btnsuma);
        btnresta = findViewById(R.id.btnresta);
        btnmul = findViewById(R.id.btnmul);
        btndiv = findViewById(R.id.btndiv);
        btncuadrado = findViewById(R.id.btncuadrado);
        btnpotencia = findViewById(R.id.btnpotencia);
        btnraiz = findViewById(R.id.btnraiz);



    }

    public void onclicksumar(View v){

        int num1,num2;
        num1 = Integer.parseInt(primernumero.getText().toString());
        num2 = Integer.parseInt(segundonumero.getText().toString());
        String cadena = " es: "+ String.valueOf(num1+num2);
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n1", primernumero.getText().toString());
        intent.putExtra("n2", segundonumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "suma");
        intent.putExtra("signo", " + ");
        startActivity(intent);
    }

    public void onclickrestar(View v){
        int num1,num2;
        num1 = Integer.parseInt(primernumero.getText().toString());
        num2 = Integer.parseInt(segundonumero.getText().toString());
        String cadena = " es: "+ String.valueOf(num1-num2);
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n1", primernumero.getText().toString());
        intent.putExtra("n2", segundonumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "resta");
        intent.putExtra("signo", " - ");
        startActivity(intent);
    }


    public void onclickmul(View v){
        int num1,num2;
        num1 = Integer.parseInt(primernumero.getText().toString());
        num2 = Integer.parseInt(segundonumero.getText().toString());
        String cadena = " es: "+ String.valueOf(num1*num2);
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n1", primernumero.getText().toString());
        intent.putExtra("n2", segundonumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "multiplicación");
        intent.putExtra("signo", " * ");
        startActivity(intent);
    }

    public void onclickdiv(View v){
        int num1,num2;
        num1 = Integer.parseInt(primernumero.getText().toString());
        num2 = Integer.parseInt(segundonumero.getText().toString());
        String cadena = " es: "+ String.valueOf(num1/num2);
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n1", primernumero.getText().toString());
        intent.putExtra("n2", segundonumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "división");
        intent.putExtra("signo", "/");
        startActivity(intent);
    }

    public void onclickcuadrado(View v){
        int num1;
        num1 = Integer.parseInt(primernumero.getText().toString());
        String cadena = " es: "+ String.valueOf(num1*num1);
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n1", primernumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "potencia al cuadrado");
        intent.putExtra("signo", "^2");
        startActivity(intent);
    }

    public void onclickpotencia(View v){
        int num1,num2;
        num1 = Integer.parseInt(primernumero.getText().toString());
        num2 = Integer.parseInt(segundonumero.getText().toString());
        String cadena = " es: "+ String.valueOf(Math.pow(num1,num2));
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n1", primernumero.getText().toString());
        intent.putExtra("n2", segundonumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "potencia a la n");
        intent.putExtra("signo", "^");
        startActivity(intent);
    }

    public void onclickraiz(View v){
        int num2;
        num2 = Integer.parseInt(segundonumero.getText().toString());
        String cadena = " es: "+ String.valueOf(Math.sqrt(num2));
        Intent intent = new Intent(this, ResultadosActivity.class);
        intent.putExtra("n2", segundonumero.getText().toString());
        intent.putExtra("nombre", cadena);
        intent.putExtra("operacion", "raiz cuadrada");
        intent.putExtra("signo", "√");
        startActivity(intent);
    }

}