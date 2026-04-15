// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.ExtraUtils2;

public class MessageThrowable
{
    public static final MessageThrowable INSTANCE;
    
    private MessageThrowable() {
    }
    
    public void throwException(final String title, final String message) {
        ExtraUtils2.toThrow = new RuntimeException(title + " " + message);
    }
    
    static {
        INSTANCE = new Reported();
    }
    
    private static class Reported extends MessageThrowable
    {
        private Reported() {
            super(null);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void throwException(final String title, final String message) {
            ExtraUtils2.toThrow = (RuntimeException)new XUGuiDisplayError(title, message);
        }
    }
}
