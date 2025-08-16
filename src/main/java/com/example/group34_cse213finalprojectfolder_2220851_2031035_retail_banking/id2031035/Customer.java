package com.example.group34_cse213finalprojectfolder_2220851_2031035_retail_banking.id2031035;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String customerId;
    private final String name;
    private final String nid;
    private String address;
    private String phone;
    private String email;
    private int openingBalance;
    private String accountStatus;
    private String nomineeName;
    private String nomineeNid;
    private boolean smsAlert;
    private List<Account> accounts;


    public Customer(boolean smsAlert, String nomineeNid, String nomineeName, String accountStatus, int openingBalance, String email, String phone, String address, String nid, String name, String customerId) {
        this.smsAlert = smsAlert;
        this.nomineeNid = nomineeNid;
        this.nomineeName = nomineeName;
        this.accountStatus = accountStatus;
        this.openingBalance = openingBalance;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.nid = nid;
        this.name = name;
        this.customerId = customerId;
        this.accounts = new ArrayList<>();
    }
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getNid() {
        return nid;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public int getOpeningBalance() {
        return openingBalance;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public String getNomineeNid() {
        return nomineeNid;
    }

    public boolean isSmsAlert() {
        return smsAlert;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public void setNomineeNid(String nomineeNid) {
        this.nomineeNid = nomineeNid;
    }

    public void setSmsAlert(boolean smsAlert) {
        this.smsAlert = smsAlert;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account getAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", name='" + name + '\'' +
                ", nid='" + nid + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", openingBalance=" + openingBalance +
                ", accountStatus='" + accountStatus + '\'' +
                ", nomineeName='" + nomineeName + '\'' +
                ", nomineeNid='" + nomineeNid + '\'' +
                ", smsAlert=" + smsAlert +
                '}';
    }

}
