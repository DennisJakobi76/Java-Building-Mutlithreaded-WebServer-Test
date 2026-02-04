public class MainTest {

    public static void main(String[] args) {

        MultitheadedWebServer server = new MultitheadedWebServer(8080);
        Thread serverThread = new Thread(server::startServer);
        serverThread.start();
        try{
            serverThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
