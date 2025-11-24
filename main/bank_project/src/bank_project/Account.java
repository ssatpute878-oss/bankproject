package bank_project;

public class Account {
    private String customerName;
    private String customerAddress;
    private long contact;
    private String panNo;
    private long accountNo;
    private int customerId;
    private String ifsCode;
    private double amount;
    private String userName;
    private String password;

    // customerName
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // customerAddress
    public String getCustomerAddress() {
        return customerAddress;
    }
    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    // contact
    public long getContact() {
        return contact;
    }
    public void setContact(long contact) {
        this.contact = contact;
    }

    // panNo
    public String getPANNo() {
        return panNo;
    }
    public void setPANNo(String panNo) {
        this.panNo = panNo;
    }

    // accountNo
    public long getAccountNo() {
        return accountNo;
    }
    public void setAccountNo(long accountNo) {
        this.accountNo = accountNo;
    }

    // customerId
    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    // ifsCode
    public String getIFSCode() {
        return ifsCode;
    }
    public void setIFSCode(String ifsCode) {
        this.ifsCode = ifsCode;
    }

    // amount
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    // userName
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    // password
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // Optional: helpful to debug
    @Override
    public String toString() {
        return "Account{" +
                "customerName='" + customerName + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", contact=" + contact +
                ", panNo='" + panNo + '\'' +
                ", accountNo=" + accountNo +
                ", customerId=" + customerId +
                ", ifsCode='" + ifsCode + '\'' +
                ", amount=" + amount +
                ", userName='" + userName + '\'' +
                '}';
    }
}