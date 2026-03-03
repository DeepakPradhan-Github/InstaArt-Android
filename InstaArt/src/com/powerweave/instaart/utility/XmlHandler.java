package com.powerweave.instaart.utility;

import java.util.ArrayList;
import java.util.HashMap;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import android.text.Html;

public class XmlHandler extends DefaultHandler {
	private ArrayList<Object> list = null;
	private ArrayList<String> keys = null;
	private ArrayList<Object> keysDictionary = null;
	private HashMap<String, Object> hashMap = null;
	private StringBuffer nodeData = new StringBuffer();

	public ArrayList<Object> getParsedData() {
		return this.list;		
	}

	@Override
	public void startDocument() throws SAXException {
	}
	

	@Override
	public void endDocument() throws SAXException {
		//System.out.println("In ... endDocument()...");
		// Nothing to do
		keys = null;
		keysDictionary = null;
		hashMap = null;
		nodeData.setLength(0);
		// nodeData = null;
	}

	@Override
	public void startElement(String namespaceURI, String localName,
			String qName, Attributes atts) throws SAXException {
		//System.out.println("In ... startElement...");
		try {
//			 //Log.i(getClass().getSimpleName(),"startElement =>"+localName+"::"+qName);
			if (list == null) {
				list = new ArrayList<Object>();
				keys = new ArrayList<String>();
				keysDictionary = new ArrayList<Object>();
			} else if (keys.size() != keysDictionary.size() + 1) {
				
//				//Log.i(getClass().getSimpleName(),"new hashMap startElement =>"+localName+"::"+qName);
				hashMap = new HashMap<String, Object>();
				keysDictionary.add(hashMap);
			}

			keys.add(localName.toLowerCase());
		} catch (Exception e) {
			//Log.e(getClass().getSimpleName(), " :rasied in startElement()..."+ e.toString());
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public void endElement(String namespaceURI, String localName, String qName)
			throws SAXException {
		//System.out.println("In ... endElement...");
		//System.out.println("keysDictionary=="+keysDictionary.size());
		try {
//			 //Log.i(getClass().getSimpleName(),"endElement =>"+localName+"::"+qName);
			 
			if (keys.get(keys.size() - 1).equalsIgnoreCase(localName)) {
				keys.remove(keys.size() - 1);
			}
			if (keys.size() >= 2) {
				if (keys.size() == keysDictionary.size() + 1) {
				     //Log.i(getClass().getSimpleName(),"adding data is****"+ htmlEntityDecode( nodeData.toString() ) );nodeData.toString().replaceAll("&quot;", "\"")
					((HashMap<String, Object>) keysDictionary.get(keysDictionary.size() - 1)).put(localName, nodeData.toString().replaceAll("&quot;", "\"") );
					((HashMap<String, Object>) keysDictionary.get(keysDictionary.size() - 1)).put(localName, Html.fromHtml(nodeData.toString()).toString() );
				} else {
					((HashMap<String, Object>) keysDictionary.get(keysDictionary.size() - 2)).put(localName+""+((HashMap<String, Object>)keysDictionary.get(0)).size(),keysDictionary.get(keysDictionary.size() - 1));
					keysDictionary.remove(keysDictionary.size() - 1);
				}
			} else {
				if (keysDictionary.size() > 0) {
					list.add(keysDictionary.get(keysDictionary.size() - 1));
					keysDictionary.remove(keysDictionary.size() - 1);
				} else if (keys.size() > 0) {
					// list.add(URLDecoder.decode(nodeData.toString()));
					 //Log.i(getClass().getSimpleName(),"adding to List endElement =>"+localName+"::"+nodeData);
//					list.add(nodeData.toString());
//					 //Log.i(getClass().getSimpleName(),"adding data is****"+ htmlEntityDecode( nodeData.toString() ) );
					list.add( htmlEntityDecode( nodeData.toString() ) );
				}
			}
		} catch (Exception e) {
			//Log.e(getClass().getSimpleName(), " :raised in endElement()..."+ e.toString());
		}
		nodeData.setLength(0);
	}

	public void characters(char ch[], int start, int length) {
		//System.out.println("In ... characters...");
		try {
			// nodeData += new String(ch, 0, length);
			nodeData.append(ch, start, length);
		} catch (Exception e) {
			//Log.e(getClass().getSimpleName(), " :raised in characters()..."+ e.toString());
		}
	}

	 public static String htmlEntityDecode(String s) {
		 //System.out.println("In ... htmlEntityDecode...");
			int i = 0, j = 0, pos = 0;
			StringBuffer sb = new StringBuffer();
			while ((i = s.indexOf("&#", pos)) != -1 && (j = s.indexOf(';', i)) != -1) {
			    int n = -1;
			    for (i += 2; i < j; ++i) {
				char c = s.charAt(i);
				if ('0' <= c && c <= '9')
				    n = (n == -1 ? 0 : n * 10) + c - '0';
				else
				    break;
			    }
			    if (i != j)	n = -1;	    // malformed entity - abort
			    if (n != -1) {
				sb.append((char)n);
				i = j + 1;	    // skip ';'
			    }
			    else {
				for (int k = pos; k < i; ++k)
				    sb.append(s.charAt(k));
			    }
			    pos = i;
			}
			if (sb.length() == 0){
//				s.replaceAll("&quot;", "\"");
				return s;
			}    
			else{
			    sb.append(s.substring(pos, s.length()));
//			    sb.toString().replaceAll("&quot;", "\"");
				return sb.toString();
			}
	 }	
}