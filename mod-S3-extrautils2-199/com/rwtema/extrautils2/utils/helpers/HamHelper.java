// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.Iterator;

public class HamHelper
{
    static final Mind MIND;
    
    private static Arms takeArms() {
        return new Arms();
    }
    
    public void soliloquize(final boolean be) throws InterruptedException {
        if (be) {
            HamHelper.MIND.nobler = true;
            try {
                Fortune.OUTRAGEOUS.suffer();
            }
            catch (final SlingsException | ArrowsException ex) {}
        }
        else {
            final Arms arms = takeArms();
            final Sea<Trouble> seaOfTroubles = this.getTroubles();
            for (final Trouble trouble : seaOfTroubles) {
                arms.oppose(trouble).end();
            }
            Thread.sleep(2147483647L);
            System.exit(-1);
        }
    }
    
    private Sea<Trouble> getTroubles() {
        return new Sea<Trouble>() {
            @Override
            public Iterator<Trouble> iterator() {
                return null;
            }
        };
    }
    
    static {
        MIND = new Mind();
    }
    
    enum Fortune
    {
        OUTRAGEOUS;
        
        public void suffer() {
        }
    }
    
    private static class Arms
    {
        public Arms take(final Object t) {
            return this;
        }
        
        public Arms oppose(final Trouble trouble) {
            return this;
        }
        
        public void end() {
        }
    }
    
    static class SlingsException extends RuntimeException
    {
    }
    
    static class ArrowsException extends RuntimeException
    {
    }
    
    public static class Mind
    {
        boolean nobler;
    }
    
    public abstract class Sea<T> implements Iterable<T>
    {
    }
    
    public class Trouble
    {
    }
}
