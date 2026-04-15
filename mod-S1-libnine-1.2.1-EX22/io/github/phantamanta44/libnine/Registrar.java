// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine;

import net.minecraftforge.fml.common.registry.GameRegistry;
import io.github.phantamanta44.libnine.util.format.FormatUtils;
import io.github.phantamanta44.libnine.util.LazyConstant;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.function.Consumer;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.inventory.Container;
import io.github.phantamanta44.libnine.gui.L9GuiHandler;
import io.github.phantamanta44.libnine.gui.GuiIdentity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import io.github.phantamanta44.libnine.block.state.IBlockModelMapper;
import io.github.phantamanta44.libnine.block.L9BlockStated;
import java.util.HashMap;
import java.util.LinkedList;
import net.minecraft.util.SoundEvent;
import net.minecraft.item.Item;
import io.github.phantamanta44.libnine.item.L9Item;
import io.github.phantamanta44.libnine.block.L9Block;
import java.util.List;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.gui.L9Container;
import io.github.phantamanta44.libnine.tile.L9TileEntity;
import java.util.Map;

public class Registrar
{
    private final Map<Class<? extends L9TileEntity>, Virtue> tileVirtueTable;
    private final Map<Class<? extends L9Container>, Virtue> containerVirtueTable;
    @Nullable
    private Virtue bound;
    private final List<L9Block> virtueBlocks;
    private final List<L9Item> virtueItems;
    private final List<Item> rqItems;
    private final List<L9Block> rqBlocks;
    private final List<TileRegistration> rqTileEntities;
    private final List<SoundEvent> rqSounds;
    
    public Registrar() {
        this.virtueBlocks = new LinkedList<L9Block>();
        this.virtueItems = new LinkedList<L9Item>();
        this.rqItems = new LinkedList<Item>();
        this.rqBlocks = new LinkedList<L9Block>();
        this.rqTileEntities = new LinkedList<TileRegistration>();
        this.rqSounds = new LinkedList<SoundEvent>();
        this.tileVirtueTable = new HashMap<Class<? extends L9TileEntity>, Virtue>();
        this.containerVirtueTable = new HashMap<Class<? extends L9Container>, Virtue>();
    }
    
    public Virtue lookUpTileVirtue(final Class<? extends L9TileEntity> clazz) {
        return this.tileVirtueTable.get(clazz);
    }
    
    public Virtue lookUpContainerVirtue(final Class<? extends L9Container> clazz) {
        return this.containerVirtueTable.get(clazz);
    }
    
    public void begin(final Virtue virtue) {
        if (this.bound != null) {
            throw new IllegalStateException(String.format("Could not bind virtue %s because %s was already bound!", virtue.getModId(), this.getBound().getModId()));
        }
        this.bound = virtue;
    }
    
    public void end() {
        if (this.bound == null) {
            throw new IllegalStateException("No virtue is bound!");
        }
        this.virtueItems.forEach(L9Item::postInit);
        this.virtueItems.clear();
        this.virtueBlocks.forEach(L9Block::postInit);
        this.virtueBlocks.clear();
        this.bound = null;
    }
    
    public Virtue getBound() {
        if (this.bound == null) {
            throw new IllegalStateException("No virtue is bound!");
        }
        return this.bound;
    }
    
    public void queueItemReg(final Item item) {
        this.rqItems.add(item);
        if (item instanceof L9Item) {
            this.virtueItems.add((L9Item)item);
        }
    }
    
    public void queueBlockReg(final L9Block block) {
        this.rqBlocks.add(block);
        this.virtueBlocks.add(block);
    }
    
    void queueTileEntityReg(final String modId, final String className) {
        this.rqTileEntities.add(new TileRegistration(modId, className));
    }
    
    public void queueItemModelReg(final L9Item item, final int meta, final String model, final String variant) {
    }
    
    public void queueItemModelReg(final L9Item item, final int meta, final String model) {
    }
    
    public void queueItemModelReg(final L9Item item, final String model) {
    }
    
    public void queueItemBlockModelReg(final L9Block block, final int meta, final String model, final String variant) {
    }
    
    public void queueItemBlockModelReg(final L9Block block, final int meta, final String model) {
    }
    
    public void queueItemBlockModelReg(final L9Block block, final String model) {
    }
    
    public void queueBlockStateMapperReg(final L9BlockStated block, final IBlockModelMapper mapper) {
    }
    
    public void queueItemColourHandlerReg(final IItemColor handler, final Item... items) {
    }
    
    public void queueBlockColourHandlerReg(final IBlockColor handler, final L9Block... blocks) {
    }
    
    public void onRegisterColourHandlers() {
    }
    
    public void queueSoundEventReg(final SoundEvent sound) {
        this.rqSounds.add(sound);
    }
    
    public <T extends TileEntity> void queueTESRReg(final Class<T> clazz, final TileEntitySpecialRenderer<T> renderer) {
    }
    
    public <T extends Container> void queueGuiServerReg(final GuiIdentity<T, ?> identity, final L9GuiHandler.IContainerFactory<T> factory) {
        this.getBound().markUsesContainers();
        this.getBound().getGuiHandler().registerServerGui(identity, factory);
        this.containerVirtueTable.put(identity.getContainerClass(), this.getBound());
    }
    
    public <S extends Container, C> void queueGuiClientReg(final GuiIdentity<S, C> identity, final L9GuiHandler.IGuiFactory<S, C> factory) {
    }
    
    protected void hookEvents() {
        MinecraftForge.EVENT_BUS.register((Object)new RegistrarHook());
    }
    
    private class RegistrarHook
    {
        @SubscribeEvent
        public void onRegisterItems(final RegistryEvent.Register<Item> event) {
            Registrar.this.rqItems.forEach(event.getRegistry()::register);
        }
        
        @SubscribeEvent
        public void onRegisterBlocks(final RegistryEvent.Register<Block> event) {
            Registrar.this.rqBlocks.forEach(event.getRegistry()::register);
            Registrar.this.rqTileEntities.forEach(t -> {
                t.register();
                Registrar.this.tileVirtueTable.put(t.clazz.get(), t.virtue.get());
            });
        }
        
        @SubscribeEvent
        public void onRegisterSounds(final RegistryEvent.Register<SoundEvent> event) {
            Registrar.this.rqSounds.forEach(event.getRegistry()::register);
        }
    }
    
    private static class TileRegistration
    {
        private final LazyConstant<Virtue> virtue;
        private final LazyConstant<Class> clazz;
        
        TileRegistration(final String modId, final String className) {
            this.virtue = new LazyConstant<Virtue>(() -> Virtue.forMod(modId));
            this.clazz = new LazyConstant<Class>(() -> {
                try {
                    return Class.forName(className);
                }
                catch (final Exception e) {
                    new IllegalArgumentException("Invalid tile entity class: " + className, e);
                    throw;
                }
            });
        }
        
        void register() {
            GameRegistry.registerTileEntity((Class)this.clazz.get(), this.virtue.get().newResourceLocation(FormatUtils.formatClassName(this.clazz.get())));
            this.virtue.get().markUsesTileEntities();
        }
    }
}
