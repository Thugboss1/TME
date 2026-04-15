// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Arrays;
import java.util.Collections;
import java.util.Collection;

public interface am extends K
{
    a a();
    
    am a(final a p0);
    
    boolean b();
    
    am a_(final boolean p0);
    
    public static class b implements a
    {
        private final Collection<G> a;
        private final a b;
        
        public b(final G filter, final a wrapped) {
            this.a = Collections.singleton(filter);
            this.b = wrapped;
        }
        
        public b(final G[] filter, final a wrapped) {
            this.a = Arrays.asList(filter);
            this.b = wrapped;
        }
        
        @Override
        public void buttonClicked(final am button, final G mouseButton) {
            if (this.a.contains(mouseButton)) {
                this.b.buttonClicked(button, mouseButton);
            }
        }
    }
    
    public interface a
    {
        void buttonClicked(final am p0, final G p1);
    }
}
