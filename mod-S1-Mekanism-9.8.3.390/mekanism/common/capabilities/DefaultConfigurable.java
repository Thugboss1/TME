// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import mekanism.api.IConfigurable;

public class DefaultConfigurable implements IConfigurable
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IConfigurable.class, (Capability.IStorage)new DefaultStorageHelper.NullStorage(), (Callable)DefaultConfigurable::new);
    }
    
    @Override
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
    
    @Override
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
}
