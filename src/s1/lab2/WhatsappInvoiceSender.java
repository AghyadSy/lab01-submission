package s1.lab2;

public class WhatsappInvoiceSender implements InvoiceSender {
    private final InvoiceFormatter formatter;

    public WhatsappInvoiceSender(InvoiceFormatter formatter) {
        this.formatter = formatter;
    }

    @Override
    public String send(Invoice invoice) {
        String invoiceText = formatter.format(invoice);
        System.out.println(invoiceText);

        String message = "To: sendwhatsapp" + System.lineSeparator()
                + "Subject: Invoice " + invoice.getNumber() + System.lineSeparator()
                + System.lineSeparator()
                + invoiceText;

        System.out.println("Sending sendwhatsapp...");
        return message;
    }
}
