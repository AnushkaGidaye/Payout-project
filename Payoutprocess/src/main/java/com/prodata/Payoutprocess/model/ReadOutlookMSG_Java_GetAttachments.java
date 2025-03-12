package com.prodata.Payoutprocess.model;

import com.aspose.email.MapiAttachment;
import com.aspose.email.MapiMessage;

public class ReadOutlookMSG_Java_GetAttachments {
	
	public static void main(String[] args) {
 
		MapiMessage outlookMessageFile = MapiMessage.load("\\192.168.6.210\\sftp\\NAVNEET\\Name approval mail automation\\Akriti\\FW_ Name Mismatch (T-01).msg");

		// Loop through the attachments collection associated with the MapiMessage object
		for (int i = 0; i < outlookMessageFile.getAttachments().size(); i++) {
		  
		  // Set a reference to the MapiAttachment object
		  MapiAttachment outlookMessageAttachment = (MapiAttachment) outlookMessageFile.getAttachments().get_Item(i);
		  
		  // Display attachment type
		  System.out.println("Att Type : " + outlookMessageAttachment.getMimeTag());
		  
		  // Display attached file name
		  System.out.println("File Name : " + outlookMessageAttachment.getLongFileName());
		  
		  // Save attachment to the disk
		  outlookMessageAttachment.save("D:\\Files\\Email\\" + outlookMessageAttachment.getDisplayName());
		}
		 
	}
}
