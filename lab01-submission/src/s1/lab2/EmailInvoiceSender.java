package s1.lab2;

public class EmailInvoiceSender implements InvoiceSender {
    private final InvoiceFormatter formatter;

    public EmailInvoiceSender(InvoiceFormatter formatter) {
        this.formatter = formatter;
    }

    @Override
    public String send(Invoice invoice) {
        String invoiceText = formatter.format(invoice);
        System.out.println(invoiceText);

        String message = "To: " + invoice.getCustomerEmail() + System.lineSeparator()
                + "Subject: Invoice " + invoice.getNumber() + System.lineSeparator()
                + System.lineSeparator()
                + invoiceText;

        System.out.println("Sending email...");
        return message;
    }
}
