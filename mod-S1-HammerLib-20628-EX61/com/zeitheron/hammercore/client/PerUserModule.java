// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.utils.ILoadable;

public class PerUserModule implements ILoadable
{
    public CTButton[] getSkinButtons() {
        return new CTButton[0];
    }
    
    public void loadClientOpts(final NBTTagCompound nbt) {
    }
    
    public void saveClientOpts(final NBTTagCompound nbt) {
    }
    
    public interface CTButton
    {
        String getText();
        
        boolean isEnabled();
        
        void click();
        
        default CTButton create(final Supplier<String> text, final Runnable onClick) {
            return create(text, () -> true, onClick);
        }
        
        default CTButton create(final Supplier<String> text, final BooleanSupplier enabled, final Runnable onClick) {
            return new CTButton() {
                @Override
                public String getText() {
                    return text.get();
                }
                
                @Override
                public boolean isEnabled() {
                    return enabled.getAsBoolean();
                }
                
                @Override
                public void click() {
                    onClick.run();
                }
            };
        }
    }
}
