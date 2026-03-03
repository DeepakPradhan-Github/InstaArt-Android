package com.powerweave.intaart.lazyloadinglist;

import java.util.ArrayList;
import java.util.HashMap;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.powerweave.instaart.R;

public class LazyAdapter extends BaseAdapter {

	private Activity activity;
	private String[] data;
	private static LayoutInflater inflater = null;
	public ImageLoader imageLoader;
	private ArrayList productData;	

	public LazyAdapter(Activity a, String[] d, ArrayList productData) {
		activity = a;
		data = d;
		this.productData = productData;
		inflater = (LayoutInflater) activity
				.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		imageLoader = new ImageLoader(activity.getApplicationContext());
	}

	public int getCount() {
		return data.length;
	}

	public Object getItem(int position) {
		return position;
	}

	public long getItemId(int position) {
		return position;
	}

	public View getView(int position, View convertView, ViewGroup parent) {
		View vi = convertView;
		if (convertView == null)
		vi = inflater.inflate(R.layout.product_listrow, null);
		HashMap hm = (HashMap) productData.get(position);
		TextView jobID = (TextView) vi.findViewById(R.id.jobIdTxtView);
		TextView dateSend = (TextView) vi.findViewById(R.id.dateSendTxtView);
		TextView jobType = (TextView) vi.findViewById(R.id.jobTypeTxtView);
		TextView jobStatus = (TextView) vi.findViewById(R.id.jobStatusTxtView);
		ImageView image = (ImageView) vi.findViewById(R.id.prodIconImage);
		jobID.setText((CharSequence) hm.get("JobId"));
		dateSend.setText((CharSequence) hm.get("SubmissionDate"));
		jobType.setText((CharSequence) hm.get("TypeOfJob"));
		jobStatus.setText((CharSequence) hm.get("JobStatus"));
		/*if (hm.get("PRICE") != null)
			prodPrice.setText((CharSequence) hm.get("PRICE"));*/
		imageLoader.DisplayImage(data[position], image);
		return vi;
	}
}