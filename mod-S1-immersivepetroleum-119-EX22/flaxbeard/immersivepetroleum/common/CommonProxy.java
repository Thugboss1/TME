// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundEvent;
import flaxbeard.immersivepetroleum.client.gui.GuiDistillationTower;
import flaxbeard.immersivepetroleum.common.gui.ContainerDistillationTower;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import flaxbeard.immersivepetroleum.ImmersivePetroleum;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler
{
    public void preInit() {
    }
    
    public void preInitEnd() {
    }
    
    public void init() {
    }
    
    public void postInit() {
    }
    
    public static <T extends TileEntity & IEBlockInterfaces.IGuiTile> void openGuiForTile(@Nonnull final EntityPlayer player, @Nonnull final T tile) {
        player.openGui((Object)ImmersivePetroleum.INSTANCE, tile.getGuiID(), tile.func_145831_w(), tile.func_174877_v().func_177958_n(), tile.func_174877_v().func_177956_o(), tile.func_174877_v().func_177952_p());
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        if (te instanceof IEBlockInterfaces.IGuiTile) {
            Object gui = null;
            if (ID == 0 && te instanceof TileEntityDistillationTower) {
                gui = new ContainerDistillationTower(player.field_71071_by, (TileEntityDistillationTower)te);
            }
            if (gui != null) {
                ((IEBlockInterfaces.IGuiTile)te).onGuiOpened(player, false);
            }
            return gui;
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        if (te instanceof IEBlockInterfaces.IGuiTile) {
            Object gui = null;
            if (ID == 0 && te instanceof TileEntityDistillationTower) {
                gui = new GuiDistillationTower(player.field_71071_by, (TileEntityDistillationTower)te);
            }
            return gui;
        }
        return null;
    }
    
    public void renderTile(final TileEntity te) {
    }
    
    public void handleEntitySound(final SoundEvent soundEvent, final Entity e, final boolean active, final float volume, final float pitch) {
    }
    
    public void drawUpperHalfSlab(final ItemStack stack) {
    }
}
