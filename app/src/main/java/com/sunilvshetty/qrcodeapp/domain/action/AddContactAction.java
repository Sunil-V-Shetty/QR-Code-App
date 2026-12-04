package com.sunilvshetty.qrcodeapp.domain.action;

import static android.provider.ContactsContract.Intents.Insert.DATA;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.provider.ContactsContract;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Address;
import com.sunilvshetty.qrcodeapp.domain.model.data.Contact;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.sunilvshetty.qrcodeapp.domain.model.data.Email;
import com.sunilvshetty.qrcodeapp.domain.model.data.Name;
import com.sunilvshetty.qrcodeapp.domain.model.data.Phone;

import java.util.ArrayList;

public class AddContactAction extends Action {
    private static AddContactAction INSTANCE;
    private AddContactAction() {
        super(QRCodeApp.getStringGlobal(R.string.add_contact, "Add Contact"), R.drawable.ic_baseline_add_circle_filled_24);
    }

    public static AddContactAction getInstance() {

        if (INSTANCE == null) {
            INSTANCE = new AddContactAction();
        }
        return INSTANCE;
    }

    @Override
    public void performAction(Context context, Data data) {
        Contact contactInfo = (Contact) data;

        Intent intent = new Intent(Intent.ACTION_INSERT);
        intent.setType(ContactsContract.Contacts.CONTENT_TYPE);

        ArrayList<ContentValues> dataList = new ArrayList<>();

        ContentValues names = new ContentValues();

        Name name = contactInfo.getName();

       names.put(ContactsContract.CommonDataKinds.StructuredName.PREFIX, name.getPrefix());
       names.put(ContactsContract.CommonDataKinds.StructuredName.SUFFIX, name.getSuffix());

       names.put(ContactsContract.CommonDataKinds.StructuredName.GIVEN_NAME, name.getFirstName());

       names.put(ContactsContract.CommonDataKinds.StructuredName.MIDDLE_NAME, name.getMiddleName());

       names.put(ContactsContract.CommonDataKinds.StructuredName.FAMILY_NAME, name.getLastName());

       names.put(ContactsContract.CommonDataKinds.StructuredName.DISPLAY_NAME, name.getFormattedName());

       dataList.add(names);

        Phone[] phoneList = contactInfo.getPhones();

        for (Phone phone : phoneList) {
            ContentValues row = new ContentValues();
            row.put(ContactsContract.Data.MIMETYPE, ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE);
            row.put(ContactsContract.CommonDataKinds.Phone.NUMBER, phone.getNumber());
            row.put(ContactsContract.CommonDataKinds.Phone.TYPE, AppUtils.convertPhoneType(phone.getType()));
            dataList.add(row);
        }

        intent.putExtra(ContactsContract.Intents.Insert.JOB_TITLE, contactInfo.getTitle());
        intent.putExtra(ContactsContract.Intents.Insert.COMPANY, contactInfo.getOrganization());

        Email[] emailList = contactInfo.getEmails();

        for (Email email : emailList) {
            ContentValues row = new ContentValues();
            row.put(ContactsContract.Data.MIMETYPE, ContactsContract.CommonDataKinds.Email.CONTENT_ITEM_TYPE);
            row.put(ContactsContract.CommonDataKinds.Email.ADDRESS, email.getAddress());
            row.put(ContactsContract.CommonDataKinds.Email.TYPE, AppUtils.convertEmailType(email.getType()));
            dataList.add(row);
        }

        String[] urlList = contactInfo.getUrls();

        for (String url: urlList) {
            ContentValues row = new ContentValues();
            row.put(ContactsContract.Data.MIMETYPE, ContactsContract.CommonDataKinds.Website.CONTENT_ITEM_TYPE);
            row.put(ContactsContract.CommonDataKinds.Website.URL, url);
            dataList.add(row);

        }

        Address[] addresses = contactInfo.getAddresses();

        for (Address address: addresses) {
            for (String formattedAddr: address.getFormattedAddresses()) {
                intent.putExtra(ContactsContract.Intents.Insert.POSTAL, formattedAddr);
            }

        }

        intent.putParcelableArrayListExtra(DATA, dataList);
        context.startActivity(intent);

    }
}
