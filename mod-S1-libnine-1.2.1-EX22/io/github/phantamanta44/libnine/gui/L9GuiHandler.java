// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.gui;

import javax.annotation.Nullable;
import net.minecraft.world.World;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import gnu.trove.map.hash.TIntObjectHashMap;
import gnu.trove.map.hash.TObjectIntHashMap;
import gnu.trove.map.TIntObjectMap;
import gnu.trove.map.TObjectIntMap;
import io.github.phantamanta44.libnine.Virtue;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class L9GuiHandler implements IGuiHandler
{
    private final Virtue virtue;
    private final TObjectIntMap<GuiIdentity> guiIdentityMappings;
    private final TIntObjectMap<IContainerFactory> serverGuiMappings;
    private final TIntObjectMap<IGuiFactory> clientGuiMappings;
    private int currentIndex;
    
    public L9GuiHandler(final Virtue virtue) {
        this.virtue = virtue;
        this.guiIdentityMappings = (TObjectIntMap<GuiIdentity>)new TObjectIntHashMap();
        this.serverGuiMappings = (TIntObjectMap<IContainerFactory>)new TIntObjectHashMap();
        this.clientGuiMappings = (TIntObjectMap<IGuiFactory>)new TIntObjectHashMap();
        this.currentIndex = -1;
    }
    
    private int indexFor(final GuiIdentity identity) {
        if (!this.guiIdentityMappings.containsKey((Object)identity)) {
            this.guiIdentityMappings.put((Object)identity, ++this.currentIndex);
            return this.currentIndex;
        }
        return this.guiIdentityMappings.get((Object)identity);
    }
    
    public <T extends Container> void registerServerGui(final GuiIdentity<T, ?> identity, final IContainerFactory<T> factory) {
        this.serverGuiMappings.put(this.indexFor(identity), (Object)factory);
    }
    
    public <S extends Container, C> void registerClientGui(final GuiIdentity<S, C> identity, final IGuiFactory<S, C> factory) {
        this.clientGuiMappings.put(this.indexFor(identity), (Object)factory);
    }
    
    public int getGuiId(final GuiIdentity<?, ?> identity) {
        return this.guiIdentityMappings.get((Object)identity);
    }
    
    public void openGui(final EntityPlayer player, final GuiIdentity<?, ?> identity, final WorldBlockPos pos) {
        player.openGui((Object)this.virtue, this.getGuiId(identity), pos.getWorld(), pos.getX(), pos.getY(), pos.getZ());
    }
    
    @Nullable
    public Container getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return ((IContainerFactory)this.serverGuiMappings.get(id)).create(player, world, x, y, z);
    }
    
    @Nullable
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final Container cont = ((IContainerFactory)this.serverGuiMappings.get(id)).create(player, world, x, y, z);
        return (cont != null) ? ((IGuiFactory)this.clientGuiMappings.get(id)).create(cont, player, world, x, y, z) : null;
    }
    
    @FunctionalInterface
    public interface IGuiFactory<S extends Container, C>
    {
        @Nullable
        C create(final S p0, final EntityPlayer p1, final World p2, final int p3, final int p4, final int p5);
    }
    
    @FunctionalInterface
    public interface IContainerFactory<T extends Container>
    {
        @Nullable
        T create(final EntityPlayer p0, final World p1, final int p2, final int p3, final int p4);
    }
}
