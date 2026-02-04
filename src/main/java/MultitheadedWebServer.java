import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultitheadedWebServer {

    private final int port;

    public MultitheadedWebServer(int port) {
        this.port = port;
    }

    public void startServer(){
        ExecutorService threadPool = Executors.newFixedThreadPool(10);
        try(ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Server is running on port: " + port);

            while (true){
                Socket clientSocket = serverSocket.accept();
                // new Thread(new ClientHandler(clientSocket)).start();
                threadPool.submit(new ClientHandler(clientSocket));
            }
        } catch (IOException e){
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
