// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class StackUnderflowError extends Error
{
    public StackUnderflowError() {
    }
    
    public StackUnderflowError(final String s) {
        super(s);
    }
}
