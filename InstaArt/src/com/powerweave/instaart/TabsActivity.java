package com.powerweave.instaart;

import android.app.TabActivity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TabHost.OnTabChangeListener;

public class TabsActivity extends TabActivity implements OnTabChangeListener{
	
	TabHost tabHost;
	TabWidget tabWidget;
	Resources resources;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.tab_layout);
		createTabs();
		colorTabs();
	}
 
	@Override
	public void onTabChanged(String tabId) {
		// TODO Auto-generated method stub
		colorTabs();
		
	}
	
	public void createTabs()
	{
		tabHost = getTabHost();
		TabHost.TabSpec spec;
		tabWidget = tabHost.getTabWidget();		
		tabHost.setOnTabChangedListener(this);
		
	    
	    tabHost.addTab(tabHost.newTabSpec("Jobs").setIndicator("Jobs").setContent(new Intent(this, SelectOptionActivity.class)));
	    tabHost.addTab(tabHost.newTabSpec("About Us").setIndicator("About Us").setContent(new Intent(this, AboutUsActivity.class)));
	    tabHost.addTab(tabHost.newTabSpec("Call Us").setIndicator("Call Us").setContent(new Intent(this, CallUsActivity.class)));
	    tabHost.addTab(tabHost.newTabSpec("Help").setIndicator("Help").setContent(new Intent(this, HelpActivity.class)));
	    
	    tabHost.setCurrentTab(0);
		/*	
		
		tabHost = getTabHost();
		resources = getResources();		
		TabHost.TabSpec spec;
		tabWidget = tabHost.getTabWidget();		
		tabHost.setOnTabChangedListener(this);
		spec = tabHost.newTabSpec(" Jobs").setIndicator(" Jobs").setContent(new Intent(this, SelectOptionActivity.class));			
		tabHost.addTab(spec);
		spec = tabHost.newTabSpec("About Us").setIndicator("About Us").setContent(new Intent(this, AboutUsActivity.class));			
		tabHost.addTab(spec);		
		spec = tabHost.newTabSpec("Call Us").setIndicator("Call Us").setContent(new Intent(this, CallUsActivity.class));
		tabHost.addTab(spec);
		spec = tabHost.newTabSpec("Help").setIndicator("Help").setContent(new Intent(this, HelpActivity.class));
		tabHost.addTab(spec);
		tabHost.setCurrentTab(0);       
	*/}
	
	private void colorTabs() {
		 int inactiveColor = getResources().getColor(R.color.unselected_tab);
		  int activeColor = getResources().getColor(R.color.selected_tab);
		  
		  // set the inactive tabs
		  for (int i = 0; i < tabWidget.getChildCount(); i++) {
		   tabWidget.getChildAt(i).setBackgroundColor(inactiveColor);
		  }

		  // set the active tab
		  tabWidget.getChildAt(tabHost.getCurrentTab()).setBackgroundColor(activeColor);
		
	}

}
