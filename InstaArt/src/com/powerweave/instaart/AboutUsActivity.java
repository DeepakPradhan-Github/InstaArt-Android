package com.powerweave.instaart;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class AboutUsActivity extends Activity{
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.about_us_layout);
		TextView tv=(TextView)findViewById(R.id.text);
		tv.setText("About Us Activity");
	}

}
