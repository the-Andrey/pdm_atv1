package com.example.atv_1_pedidos;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioGroupCarnes;
    private RadioGroup radioGroupPaes;
    private RadioGroup radioGroupQueijos;
    private RadioGroup radioGroupAcompanhamentos;
    private RadioGroup radioGroupBebidas;
    private EditText editTextObservacoes;
    private Button btnFinalizar;
    private CheckBox checkBoxAlface;
    private CheckBox checkBoxTomate;
    private CheckBox checkBoxPicles;
    private CheckBox checkBoxCebolaRoxa;
    private CheckBox checkBoxSemSalada;
    private CheckBox checkBoxBarbecue;
    private CheckBox checkBoxChipotle;
    private CheckBox checkBoxMostarda;
    private CheckBox checkBoxMaionese;


    private float valorTotal = 0;

    @SuppressLint("MissingInflatedId")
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

        radioGroupCarnes = findViewById(R.id.radioGroupCarnes);
        radioGroupPaes = findViewById(R.id.radioGroupPaes);
        radioGroupQueijos = findViewById(R.id.radioGroupQueijo);
        radioGroupAcompanhamentos = findViewById(R.id.radioGroupAcompanhamento);
        radioGroupBebidas = findViewById(R.id.radioGroupBebidas);
        editTextObservacoes = findViewById(R.id.editTextObservacoes);
        checkBoxAlface = findViewById(R.id.checkBoxAlface);
        checkBoxTomate = findViewById(R.id.checkBoxTomate);
        checkBoxPicles = findViewById(R.id.checkBoxPicles);
        checkBoxCebolaRoxa = findViewById(R.id.checkBoxCebolaRoxa);
        checkBoxSemSalada = findViewById(R.id.checkBoxSemSalada);
        checkBoxBarbecue = findViewById(R.id.checkBoxBarbecue);
        checkBoxChipotle = findViewById(R.id.checkBoxChipotle);
        checkBoxMostarda = findViewById(R.id.checkBoxMostarda);
        checkBoxMaionese = findViewById(R.id.checkBoxMaionese);

        radioGroupCarnes.setOnCheckedChangeListener((group, checkedId) -> calculaTotal());
        radioGroupPaes.setOnCheckedChangeListener((group, checkedId) -> calculaTotal());
        radioGroupQueijos.setOnCheckedChangeListener((group, checkedId) -> calculaTotal());
        radioGroupAcompanhamentos.setOnCheckedChangeListener((group, checkedId) -> calculaTotal());
        radioGroupBebidas.setOnCheckedChangeListener((group, checkedId) -> calculaTotal());

        btnFinalizar = findViewById(R.id.btnFinalizar);

        btnFinalizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculaTotal();

                String observacoes = editTextObservacoes.getText().toString();

                String mensagem = "O valor total do pedido: R$ " + valorTotal;
                if(!observacoes.isEmpty()) {
                    mensagem += "\n\nObservações: " + observacoes;
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Pedido Finalizado");
                builder.setMessage(mensagem);
                builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());

                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });

        List<CheckBox> checkBoxesSalada = Arrays.asList(checkBoxAlface, checkBoxTomate, checkBoxPicles, checkBoxCebolaRoxa, checkBoxSemSalada);

        int maxSalada = 3;

        for( CheckBox cbs : checkBoxesSalada){
            cbs.setOnCheckedChangeListener((buttonView, isChecked) -> {
                long vegetaisSelecionados = checkBoxesSalada.stream().filter(CheckBox::isChecked).count();

                if(vegetaisSelecionados > maxSalada){
                    buttonView.setChecked(false);
                    Toast.makeText(this, "Maximo de " + maxSalada + " vegetais", Toast.LENGTH_SHORT).show();
                }
            });
        }

        List<CheckBox> checkBoxesMolhos = Arrays.asList(checkBoxBarbecue, checkBoxMaionese, checkBoxChipotle, checkBoxMostarda);

        int maxMolhos = 2;

        for( CheckBox cbm : checkBoxesMolhos){
            cbm.setOnCheckedChangeListener((buttonView, isChecked) -> {
                long selecionados = checkBoxesMolhos.stream().filter(CheckBox::isChecked).count();

                if(selecionados > maxMolhos){
                    buttonView.setChecked(false);
                    Toast.makeText(this, "Maximo de " + maxMolhos + " molhos", Toast.LENGTH_SHORT).show();
                }
            });
        }

    }

    private void calculaTotal(){
        float soma = 0;

        // Carne
        if (radioGroupCarnes.getCheckedRadioButtonId() != -1) {
            RadioButton rbCarnes = findViewById(radioGroupCarnes.getCheckedRadioButtonId());
            soma += Float.parseFloat(rbCarnes.getTag().toString());
        }

        // Paes
        if (radioGroupPaes.getCheckedRadioButtonId() != -1){
            RadioButton rbPaes = findViewById(radioGroupPaes.getCheckedRadioButtonId());
            soma += Float.parseFloat(rbPaes.getTag().toString());
        }

        // Queijos
        if (radioGroupQueijos.getCheckedRadioButtonId() != -1) {
            RadioButton rbQueijos = findViewById(radioGroupQueijos.getCheckedRadioButtonId());
            soma += Float.parseFloat(rbQueijos.getTag().toString());
        }

        // Acompanhamento
        if (radioGroupAcompanhamentos.getCheckedRadioButtonId() != -1) {
            RadioButton rbAcompanhamentos = findViewById(radioGroupAcompanhamentos.getCheckedRadioButtonId());
            soma += Float.parseFloat(rbAcompanhamentos.getTag().toString());
        }

        // Bebidas
        if (radioGroupBebidas.getCheckedRadioButtonId() != -1) {
            RadioButton rbBebidas = findViewById(radioGroupBebidas.getCheckedRadioButtonId());
            soma += Float.parseFloat(rbBebidas.getTag().toString());
        }

        // Saladas

        if(checkBoxAlface.isChecked())
            soma += Float.parseFloat(checkBoxAlface.getTag().toString());

        if(checkBoxTomate.isChecked())
            soma += Float.parseFloat(checkBoxTomate.getTag().toString());

        if(checkBoxPicles.isChecked())
            soma += Float.parseFloat(checkBoxPicles.getTag().toString());

        if(checkBoxCebolaRoxa.isChecked())
            soma += Float.parseFloat(checkBoxCebolaRoxa.getTag().toString());

        if(checkBoxSemSalada.isChecked())
            soma += Float.parseFloat(checkBoxSemSalada.getTag().toString());

        // Molhos


        if(checkBoxBarbecue.isChecked())
            soma += Float.parseFloat(checkBoxBarbecue.getTag().toString());

        if(checkBoxChipotle.isChecked())
            soma += Float.parseFloat(checkBoxChipotle.getTag().toString());

        if(checkBoxMaionese.isChecked())
            soma += Float.parseFloat(checkBoxMaionese.getTag().toString());

        if(checkBoxMostarda.isChecked())
            soma += Float.parseFloat(checkBoxMostarda.getTag().toString());

        valorTotal = soma;
    }
}