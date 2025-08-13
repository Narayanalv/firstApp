package com.example.test;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class main extends Activity {

    //    companion object {
//        private const val TAG = "MainActivity";
//    }
//    kotlin syntax
    private static final String TAG = "MainActivity";
    private static final String POOR = "Poor";
    private static final String GOOD = "Good";
    private static final String RED = "#FF0000FF";
    private static final String GREEN = "";
    private static final String ZERO = "0";
    private static final Integer INI_AMT = 15;

    private EditText etBaseAmt;
    //for kotlin private lateinit int etBaseAmt:EditText
    private SeekBar seekbarTip;
    private TextView tipPercentAmt;
    private TextView tipAmount;
    private TextView totalAmount;
    private TextView indicatorColor;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.out_activity);
        etBaseAmt = findViewById(R.id.amtValue);
        seekbarTip = findViewById(R.id.perIndicator);
        tipPercentAmt = findViewById(R.id.tipPer);
        tipAmount = findViewById(R.id.tipAmtValue);
        totalAmount = findViewById(R.id.totalAmtValue);
        indicatorColor = findViewById(R.id.indicator);
//        kotlin syntax
//        seekbarTip.setOnSeekBarChangeListener(Object:SeekBar.OnSeekBarChangeListener{
//            @Override
//            protected void onProgressChanged(SeekBar:SeekBar,progress:Int,fromUser:Boolean){
//                Log.i("Progress","Progress:"+progress);)
//            }
//        });
        tipPercentAmt.setText(INI_AMT + "%");
        seekbarTip.setProgress(INI_AMT);
        indicatorColor.setText(GOOD);
        tipAmount.setText(ZERO);
        totalAmount.setText(ZERO);

        seekbarTip.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Log.i(TAG, "onCreate called" + progress);
                tipPercentAmt.setText(progress + "%");
                String color = RED;
                String indicatorText = POOR;
                if (progress > 5) {
//                    color = "#08FF00FF";
                    indicatorText = GOOD;
                }
                Log.i("DEBUG", "tipPer = " + progress + ", text = " + indicatorText);
                indicatorColor.setText(indicatorText);
                Log.i("DEBUG", "color = " + indicatorColor.getText());
                indicatorColor.setTextColor(Color.parseColor(color));
                compute();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Optional: You can leave this empty
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Optional: You can leave this empty
            }
        });

        etBaseAmt.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
                compute();

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });
    }

    public void compute() {
        try {
            int billAmt=0;
            if(!etBaseAmt.getText().toString().isEmpty()) {
                billAmt = Integer.parseInt(etBaseAmt.getText().toString());
            }
            int tipPer = seekbarTip.getProgress();
            int totalAmt = billAmt;
            int tipAmt;
            if (billAmt > 0 && tipPer > 0) {
                tipAmt = billAmt * tipPer / 100;
                totalAmt = billAmt + tipAmt;
            } else if (billAmt > 0 && tipPer == 0) {
                tipAmt = 0;
//                totalAmt = billAmt;
            } else if (billAmt <= 0 && tipPer > 0) {
                totalAmt = tipAmt = 0;
            } else {
                totalAmt = 0;
                tipAmt = 0;
            }
            tipAmount.setText(String.valueOf(tipAmt));
            totalAmount.setText(String.valueOf(totalAmt));
        } catch (Exception e) {
            Log.i(TAG, e.toString());
        }
    }
}
