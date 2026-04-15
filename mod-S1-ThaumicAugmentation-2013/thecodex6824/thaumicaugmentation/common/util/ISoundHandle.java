// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

public interface ISoundHandle
{
    void stop();
    
    public static class Noop implements ISoundHandle
    {
        @Override
        public void stop() {
        }
    }
}
