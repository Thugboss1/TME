// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GeneratorsGuiHandler implements IGuiHandler
{
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return MekanismGenerators.proxy.getServerGui(ID, player, world, new BlockPos(x, y, z));
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return MekanismGenerators.proxy.getClientGui(ID, player, world, new BlockPos(x, y, z));
    }
}
