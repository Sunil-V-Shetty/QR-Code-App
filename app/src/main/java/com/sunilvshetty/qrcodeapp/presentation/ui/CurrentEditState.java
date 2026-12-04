package com.sunilvshetty.qrcodeapp.presentation.ui;

import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.databinding.ContactFieldsBinding;
import com.sunilvshetty.qrcodeapp.databinding.ContentsDialogBinding;
import com.sunilvshetty.qrcodeapp.domain.model.data.created.CreatedContact;
import com.sunilvshetty.qrcodeapp.domain.model.data.created.CreatedSMS;
import com.sunilvshetty.qrcodeapp.domain.model.data.created.CreatedText;
import com.sunilvshetty.qrcodeapp.domain.model.data.created.CreatedURL;
import com.sunilvshetty.qrcodeapp.domain.model.data.created.CreatedWiFi;
import com.sunilvshetty.qrcodeapp.domain.model.data.created.ICreatedData;

public enum CurrentEditState {

    TEXT(0) {
        @Override
        public ICreatedData createData(View v) {
            return new CreatedText(((EditText) v).getText().toString());
        }

        @Override
        public boolean populateIndividualFields(ContentsDialogBinding rootBinding, ICreatedData data) {
            CreatedText createdText;
            if (data.getClass() == CreatedText.class) {
                createdText = (CreatedText) data;
            } else {
                return false;
            }
            rootBinding.textFieldCreate.setText(createdText.getText());
            return true;
        }
    }, URL(1) {
        @Override
        public ICreatedData createData(View v) {
            return new CreatedURL(((EditText) v).getText().toString());
        }

        @Override
        public boolean populateIndividualFields(ContentsDialogBinding rootBinding, ICreatedData data) {

            CreatedURL createdURL;
            if (data.getClass() == CreatedURL.class) {
                createdURL = (CreatedURL) data;
            } else {
                return false;
            }
            rootBinding.urlFieldCreate.setText(createdURL.getText());
            return true;
        }
    }, WIFI(2) {
        @Override
        public ICreatedData createData(View v) {
            ConstraintLayout layout = (ConstraintLayout) v;
            String ssid = ((EditText) layout.findViewById(R.id.enterWifiSsidCreate))
                    .getText().toString();
            String pw = ((EditText) layout.findViewById(R.id.enterWifiPwCreate))
                    .getText().toString();
            CreatedWiFi.EncryptionType encryptionType = (CreatedWiFi.EncryptionType) ((Spinner) layout.findViewById(R.id.enterWifiEncModeCreate)).getSelectedItem();
            return new CreatedWiFi(ssid, pw, encryptionType);

        }

        @Override
        public boolean populateIndividualFields(ContentsDialogBinding rootBinding, ICreatedData data) {
            CreatedWiFi createdWiFi;
            if (data.getClass() == CreatedWiFi.class) {
                createdWiFi = (CreatedWiFi) data;
            } else {
                return false;
            }

            rootBinding.enterWifiSsidCreate.setText(createdWiFi.getSsid());
            rootBinding.enterWifiPwCreate.setText(createdWiFi.getPassword());
            rootBinding.enterWifiEncModeCreate.setSelection(createdWiFi.getEncryptionType().index);
            return true;
        }
    }, CONTACT(3) {

        @Override
        public ICreatedData createData(View v) {

            ContactFieldsBinding rootBinding = ContactFieldsBinding.bind(v);

            return new CreatedContact(
                    rootBinding.enterFirstNameContactsCreate.getText().toString(),
                    rootBinding.enterLastNameContactsCreate.getText().toString(),
                    rootBinding.enterPrefixContactsCreate.getText().toString(),
                    rootBinding.enterSuffixContactsCreate.getText().toString(),
                    rootBinding.enterCompanyContactsCreate.getText().toString(),
                    rootBinding.enterJobContactsCreate.getText().toString(),
                    rootBinding.enterPhoneNoContactsCreate.getText().toString(),
                    rootBinding.enterEmailContactsCreate.getText().toString(),
                    rootBinding.enterStreetContactsCreate.getText().toString(),
                    rootBinding.enterZipCodeContactsCreate.getText().toString(),
                    rootBinding.enterRegionContactsCreate.getText().toString(),
                    rootBinding.enterCountryContactsCreate.getText().toString(),
                    rootBinding.enterUrlContactsCreate.getText().toString(),
                    rootBinding.enterNotesContactsCreate.getText().toString());
        }

        @Override
        protected boolean populateIndividualFields(ContentsDialogBinding rootBinding, ICreatedData data) {
            if (data.getClass() != CreatedContact.class) {
                return false;
            }

            ContactFieldsBinding contactBinding = rootBinding.contactFieldCreate;

            CreatedContact createdContact = (CreatedContact) data;
            contactBinding.enterFirstNameContactsCreate.setText(createdContact.firstName);
            contactBinding.enterLastNameContactsCreate.setText(createdContact.lastName);
            contactBinding.enterPrefixContactsCreate.setText(createdContact.prefix);
            contactBinding.enterSuffixContactsCreate.setText(createdContact.suffix);
            contactBinding.enterCompanyContactsCreate.setText(createdContact.company);
            contactBinding.enterJobContactsCreate.setText(createdContact.job);
            contactBinding.enterPhoneNoContactsCreate.setText(createdContact.phoneNo);
            contactBinding.enterEmailContactsCreate.setText(createdContact.email);
            contactBinding.enterStreetContactsCreate.setText(createdContact.street);
            contactBinding.enterZipCodeContactsCreate.setText(createdContact.zipCode);
            contactBinding.enterRegionContactsCreate.setText(createdContact.region);
            contactBinding.enterCountryContactsCreate.setText(createdContact.country);
            contactBinding.enterUrlContactsCreate.setText(createdContact.url);
            contactBinding.enterNotesContactsCreate.setText(createdContact.additionalNotes);

            return true;
        }
    }, SMS(4) {
        @Override
        public ICreatedData createData(View v) {
            EditText recipent = (EditText) v.findViewById(R.id.enterRecipientSmsCreate);
            EditText contents = (EditText) v.findViewById(R.id.enterContentsSmsCreate);

            return new CreatedSMS(recipent.getText().toString(), contents.getText().toString());
        }

        @Override
        protected boolean populateIndividualFields(ContentsDialogBinding rootBinding, ICreatedData data) {
            if (data.getClass() != CreatedSMS.class) {
                return false;
            }

            CreatedSMS sms = (CreatedSMS) data;

            rootBinding.enterRecipientSmsCreate.setText(sms.getRecipient());
            rootBinding.enterContentsSmsCreate.setText(sms.getContents());
            return true;
        }
    };

    public int index;

    CurrentEditState(int index) {
        this.index = index;
    }

    public abstract ICreatedData createData(View v);

    protected abstract boolean populateIndividualFields(ContentsDialogBinding rootBinding, ICreatedData data);

    public static void populateFields(ContentsDialogBinding binding, @Nullable ICreatedData data) {
        if (data == null) {
            return;
        }
        for (CurrentEditState editState : CurrentEditState.values()) {

            if (editState.populateIndividualFields(binding, data)) {
                break;
            }
        }
    }
}
