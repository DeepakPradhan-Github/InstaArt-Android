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

public class LazyAdapterForGallery extends BaseAdapter {

	private Activity activity;
	private String[] data;
	private static LayoutInflater inflater = null;
	public ImageLoader imageLoader;
	private ArrayList productData;

	public LazyAdapterForGallery(Activity a, String[] d, ArrayList productData) {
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
			vi = inflater.inflate(R.layout.gallary_item, null);
		HashMap hm = (HashMap) productData.get(position);
		TextView prodName = (TextView) vi.findViewById(R.id.prodNameTxtView);
		TextView prodCode = (TextView) vi.findViewById(R.id.prodCodeTxtView);
		TextView prodPrice = (TextView) vi.findViewById(R.id.prodPriceTxtView);
		ImageView image = (ImageView) vi.findViewById(R.id.prodIconImage);
		prodName.setText((CharSequence) hm.get("CATNAME"));
		prodCode.setText((CharSequence) hm.get("CATID"));
		if (hm.get("SEQUENCE") != null)
			prodPrice.setText((CharSequence) hm.get("SEQUENCE"));
		imageLoader.DisplayImage(data[position], image);
		return vi;
	}

	// public class ViewHolder{
	// public TextView textProdName,textProdCode, textProdPrice;
	// public ImageView image; }
	// public View getView(int position, View convertView, ViewGroup parent) {
	// View vi=convertView;
	// ViewHolder holder;
	// if(convertView==null){
	// vi = inflater.inflate(R.layout.gallary_item, null);
	// holder=new ViewHolder();
	// holder.textProdName=(TextView)vi.findViewById(R.id.prodNameTxtView);
	// holder.textProdCode=(TextView)vi.findViewById(R.id.prodCodeTxtView);
	// holder.textProdPrice=(TextView)vi.findViewById(R.id.prodPriceTxtView);
	//
	// holder.image=(ImageView)vi.findViewById(R.id.prodIconImage);
	// vi.setTag(holder);
	// }
	// else
	//
	// holder=(ViewHolder)vi.getTag();
	// // holder.text.setText(name[position]);
	//
	// String prodName = (String)
	// ((HashMap)productData.get(position)).get("PRODUCTNAME");
	// String prodCode = (String)
	// ((HashMap)productData.get(position)).get("PRODUCTCODE");
	// String prodPrice = (String)
	// ((HashMap)productData.get(position)).get("MAXPRICE");
	//
	// holder.textProdName.setText(prodName);
	// holder.textProdCode.setText(prodCode);
	// holder.textProdPrice.setText(prodPrice+"$");
	// // holder.image.setImageBitmap(imageData[position]);
	// imageLoader.DisplayImage(data[position], holder.image);
	// return vi;
	// }

}