public class HelloWorld {
    public static void main(String[] args) {
        // Create the dependency implementation
        MessageService messageService = new ConsoleMessageService();

        // Inject the dependency into the consumer
        MessagePrinter printer = new MessagePrinter(messageService);

        // Use the consumer
        printer.printMessage();
    }
}
