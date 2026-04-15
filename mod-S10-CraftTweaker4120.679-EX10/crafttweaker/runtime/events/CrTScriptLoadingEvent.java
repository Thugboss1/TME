// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.runtime.events;

public class CrTScriptLoadingEvent
{
    private final String fileName;
    
    public CrTScriptLoadingEvent(final String fileName) {
        this.fileName = fileName;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public static class Pre extends CrTScriptLoadingEvent
    {
        public Pre(final String fileName) {
            super(fileName);
        }
    }
    
    public static class Post extends CrTScriptLoadingEvent
    {
        public Post(final String fileName) {
            super(fileName);
        }
    }
}
