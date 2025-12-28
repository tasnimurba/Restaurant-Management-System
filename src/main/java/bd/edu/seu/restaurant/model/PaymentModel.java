package bd.edu.seu.restaurant.model;

public class PaymentModel
{
    private String mobile;
    private String service;
    private String amount;

   // public PaymentModel(String mobile, String amount) {
        //this.mobile = mobile;
       // this.amount = amount;
    //}

    public PaymentModel(String mobile, String service, String amount) {
        this.mobile = mobile;
        this.service = service;
        this.amount = amount;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
