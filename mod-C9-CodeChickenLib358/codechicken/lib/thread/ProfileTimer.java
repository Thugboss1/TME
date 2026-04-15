// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.thread;

public class ProfileTimer
{
    public double decay;
    public long startTime;
    public long nanoTime;
    public int scanCount;
    public int logScans;
    public String logName;
    
    public ProfileTimer() {
        this(0.98);
    }
    
    public ProfileTimer(final double decay) {
        this.decay = decay;
    }
    
    public ProfileTimer log(final String logName, final int scans) {
        this.logScans = scans;
        this.logName = logName;
        return this;
    }
    
    public void start() {
        this.startTime = System.nanoTime();
    }
    
    public void end() {
        final long t = System.nanoTime() - this.startTime;
        this.nanoTime = (long)(this.nanoTime * this.decay + t * (1.0 - this.decay));
        ++this.scanCount;
        if (this.logScans > 0 && this.scanCount % this.logScans == 0) {
            System.out.println("Profiled " + this.logName + " " + this.nanoTime + "ns");
        }
    }
}
