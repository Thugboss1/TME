// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Supplier;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.AbstractMod;
import net.minecraft.util.ResourceLocation;
import java.io.File;

public interface IBinnieProxy extends IProxyCore
{
    boolean isClient();
    
    boolean isServer();
    
    File getDirectory();
    
    void bindTexture(final ResourceLocation p0);
    
    void openGui(final AbstractMod p0, final int p1, final EntityPlayer p2, final BlockPos p3);
    
    World getWorld();
    
    Minecraft getMinecraftInstance();
    
    boolean needsTagCompoundSynched(final Item p0);
    
    void registerTileEntity(final Class<? extends TileEntity> p0, final ResourceLocation p1);
    
     <T extends TileEntity> void registerTileEntity(final Class<? extends T> p0, final ResourceLocation p1, final ClientSupplier<TileEntitySpecialRenderer<T>> p2);
    
    public interface ClientSupplier<T> extends Supplier<T>
    {
        @SideOnly(Side.CLIENT)
        T get();
    }
}
