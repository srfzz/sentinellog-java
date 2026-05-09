import java.util.Arrays;
import java.util.List;

import core.ProcessorEngine;

public class App {
public static void main(String[] args) throws Exception {
        List<String> logChunks = Arrays.asList(
            "INFO: User login\nERROR: Disk full",
            "INFO: Update started\nERROR: Unauthorized access",
            "INFO: Cleanup complete"
        );

        System.out.println("Starting SentinelLog Engine...");
        ProcessorEngine engine = new ProcessorEngine(4); 
        engine.execute(logChunks);
    }
}
