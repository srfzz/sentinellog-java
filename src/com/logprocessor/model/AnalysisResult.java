package model;

public class AnalysisResult {

    private final int errorCount;
    private final long timeStamp;


    public AnalysisResult(int errorCount, long timeStamp) {
        this.errorCount = errorCount;
        this.timeStamp = timeStamp;
    }
    public int getErrorCount(){
        return errorCount;
    }
    public long getTimeStamp(){
        return timeStamp;
    }

}
