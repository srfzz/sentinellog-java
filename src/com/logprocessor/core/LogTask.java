package core;

import java.util.concurrent.Callable;

import model.AnalysisResult;

public class LogTask implements Callable<AnalysisResult>{


    private final String logData;
    public LogTask(String logData) {
        this.logData = logData;
    }
    @Override
    public AnalysisResult call() throws Exception {
       String[] lines = logData.split("\n");
       int count = 0;
       for(String line:lines){
        if(line.contains("Error")){
            count++;
        }
       }


        return new AnalysisResult(count, System.currentTimeMillis());
    }
    

   

}
