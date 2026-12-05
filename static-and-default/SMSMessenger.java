class SMSMessenger implements Messenger {
    private String phoneNumber;

    public SMSMessenger(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void sendMessage(String message) {
        System.out.println("SMS to " + phoneNumber + ": " + message);
    }

    @Override
    public void sendWithTimestamp(String message) {
        System.out.print("[URGENT] ");
        sendMessage(message);
    }
}
