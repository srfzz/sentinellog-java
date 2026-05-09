package core;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

import model.AnalysisResult;

public class ProcessorEngine {
    
    private final ExecutorService executorService;


    public ProcessorEngine(int threads) {
        this.executorService=new ThreadPoolExecutor(
            threads,threads*2,60L,TimeUnit.SECONDS,new LinkedBlockingQueue<Runnable>(100)
        );
    }
    public void execute(List<String> chunks) throws Exception {
        List<Future<AnalysisResult>> results=new ArrayList<>();
        for(String chunk:chunks){
         results.add(executorService.submit(new LogTask(chunk)));
        }
        int totalErrors = 0;
        for (Future<AnalysisResult> future : results) {
            totalErrors += future.get().getErrorCount();
        }
        System.out.println(">>> Total Security Errors Found: " + totalErrors);
        shutdown();
    }
    private void shutdown() {
        executorService.shutdown();
    }
}
