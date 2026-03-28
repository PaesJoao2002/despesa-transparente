package com.eu.despesatransparente;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class SaneparActivity extends Activity {
	
	private LinearLayout linear2;
	private LinearLayout linear1;
	private LinearLayout linear7;
	private LinearLayout linear11;
	private LinearLayout linear19;
	private ImageView imageview2;
	private TextView textview4;
	private TextView textview5;
	private LinearLayout linear13;
	private LinearLayout linear16;
	private LinearLayout linear23;
	private Button button6;
	private LinearLayout linear15;
	private LinearLayout linear25;
	private LinearLayout linear26;
	private CheckBox checkbox1;
	private Button button5;
	private CheckBox checkbox2;
	private LinearLayout linear18;
	private LinearLayout linear22;
	private TextView textview7;
	private EditText c_leiant;
	private TextView textview11;
	private EditText c_leiatu;
	private LinearLayout linear24;
	private TextView textview12;
	private EditText cons;
	private LinearLayout linear20;
	private LinearLayout linear21;
	private TextView textview8;
	private TextView consumo_texto;
	private LinearLayout linear27;
	private TextView textview10;
	private TextView valorfinal;
	private TextView textview13;
	private TextView textview14;
	private TextView valorener;
	private TextView textview16;
	private TextView valorsis;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.sanepar);
		initialize(_savedInstanceState);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear2 = findViewById(R.id.linear2);
		linear1 = findViewById(R.id.linear1);
		linear7 = findViewById(R.id.linear7);
		linear11 = findViewById(R.id.linear11);
		linear19 = findViewById(R.id.linear19);
		imageview2 = findViewById(R.id.imageview2);
		textview4 = findViewById(R.id.textview4);
		textview5 = findViewById(R.id.textview5);
		linear13 = findViewById(R.id.linear13);
		linear16 = findViewById(R.id.linear16);
		linear23 = findViewById(R.id.linear23);
		button6 = findViewById(R.id.button6);
		linear15 = findViewById(R.id.linear15);
		linear25 = findViewById(R.id.linear25);
		linear26 = findViewById(R.id.linear26);
		checkbox1 = findViewById(R.id.checkbox1);
		button5 = findViewById(R.id.button5);
		checkbox2 = findViewById(R.id.checkbox2);
		linear18 = findViewById(R.id.linear18);
		linear22 = findViewById(R.id.linear22);
		textview7 = findViewById(R.id.textview7);
		c_leiant = findViewById(R.id.c_leiant);
		textview11 = findViewById(R.id.textview11);
		c_leiatu = findViewById(R.id.c_leiatu);
		linear24 = findViewById(R.id.linear24);
		textview12 = findViewById(R.id.textview12);
		cons = findViewById(R.id.cons);
		linear20 = findViewById(R.id.linear20);
		linear21 = findViewById(R.id.linear21);
		textview8 = findViewById(R.id.textview8);
		consumo_texto = findViewById(R.id.consumo_texto);
		linear27 = findViewById(R.id.linear27);
		textview10 = findViewById(R.id.textview10);
		valorfinal = findViewById(R.id.valorfinal);
		textview13 = findViewById(R.id.textview13);
		textview14 = findViewById(R.id.textview14);
		valorener = findViewById(R.id.valorener);
		textview16 = findViewById(R.id.textview16);
		valorsis = findViewById(R.id.valorsis);
	}
	
	private void initializeLogic() {
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}