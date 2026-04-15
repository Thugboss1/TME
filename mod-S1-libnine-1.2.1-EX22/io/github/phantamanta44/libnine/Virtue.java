// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine;

import java.util.LinkedHashMap;
import io.github.phantamanta44.libnine.block.L9Block;
import io.github.phantamanta44.libnine.item.L9Item;
import io.github.phantamanta44.libnine.component.multiblock.MultiBlockType;
import io.github.phantamanta44.libnine.component.multiblock.IMultiBlockUnit;
import net.minecraft.util.SoundEvent;
import io.github.phantamanta44.libnine.util.render.TextureResource;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import io.github.phantamanta44.libnine.network.PacketClientContainerInteraction;
import net.minecraftforge.fml.relauncher.Side;
import io.github.phantamanta44.libnine.network.PacketServerSyncTileEntity;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import io.github.phantamanta44.libnine.wsd.WSDManager;
import io.github.phantamanta44.libnine.gui.L9GuiHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import io.github.phantamanta44.libnine.util.LazyConstant;
import javax.annotation.Nullable;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Map;

public class Virtue
{
    private static final Map<String, Virtue> loadedVirtues;
    private final String modId;
    private final String modPref;
    @Nullable
    private final CreativeTabs defaultCreativeTab;
    private final LazyConstant<SimpleNetworkWrapper> networkHandler;
    private final LazyConstant<L9GuiHandler> guiHandler;
    private final LazyConstant<WSDManager> wsdManager;
    private boolean usesTileEntities;
    private boolean usesContainers;
    
    public static Virtue forMod(final String modId) {
        return Virtue.loadedVirtues.get(modId);
    }
    
    public Virtue(final String modId, @Nullable final CreativeTabs defaultCreativeTab) {
        this.modId = modId;
        this.modPref = modId + ":";
        this.defaultCreativeTab = defaultCreativeTab;
        this.networkHandler = new LazyConstant<SimpleNetworkWrapper>(() -> NetworkRegistry.INSTANCE.newSimpleChannel(modId));
        this.guiHandler = new LazyConstant<L9GuiHandler>(() -> {
            final L9GuiHandler handler = new L9GuiHandler(this);
            NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)handler);
            return handler;
        });
        this.wsdManager = new LazyConstant<WSDManager>(() -> new WSDManager(this));
        final boolean b = false;
        this.usesContainers = b;
        this.usesTileEntities = b;
        Virtue.loadedVirtues.put(modId, this);
    }
    
    public Virtue(final String modId) {
        this(modId, null);
    }
    
    void markUsesTileEntities() {
        if (!this.usesTileEntities) {
            this.getNetworkHandler().registerMessage((Class)PacketServerSyncTileEntity.Handler.class, (Class)PacketServerSyncTileEntity.class, 255, Side.CLIENT);
            this.usesTileEntities = true;
        }
    }
    
    void markUsesContainers() {
        if (!this.usesContainers) {
            this.getNetworkHandler().registerMessage((Class)PacketClientContainerInteraction.Handler.class, (Class)PacketClientContainerInteraction.class, 254, Side.SERVER);
            this.usesContainers = true;
        }
    }
    
    public String getModId() {
        return this.modId;
    }
    
    @Nullable
    public CreativeTabs getDefaultCreativeTab() {
        return this.defaultCreativeTab;
    }
    
    public SimpleNetworkWrapper getNetworkHandler() {
        return this.networkHandler.get();
    }
    
    public L9GuiHandler getGuiHandler() {
        return this.guiHandler.get();
    }
    
    public WSDManager getWsdManager() {
        return this.wsdManager.get();
    }
    
    public String prefix(final String suffix) {
        return this.modPref + suffix;
    }
    
    public ResourceLocation newResourceLocation(final String resource) {
        return new ResourceLocation(this.modId, resource);
    }
    
    public ModelResourceLocation newModelResourceLocation(final String model, final String variant) {
        return new ModelResourceLocation(this.prefix(model), variant);
    }
    
    public ModelResourceLocation newModelResourceLocation(final String model) {
        return new ModelResourceLocation(this.prefix(model));
    }
    
    public TextureResource newTextureResource(final String resource, final int width, final int height) {
        return new TextureResource(this.newResourceLocation(resource), width, height);
    }
    
    public SoundEvent newSoundEvent(final String key) {
        final ResourceLocation id = this.newResourceLocation(key);
        final SoundEvent sound = new SoundEvent(id);
        sound.setRegistryName(id);
        LibNine.PROXY.getRegistrar().queueSoundEventReg(sound);
        return sound;
    }
    
    public <T extends IMultiBlockUnit<T>> MultiBlockType<T> newMultiBlockType(final String key, final int maxSearchDist, final Class<T> componentType) {
        return new MultiBlockType<T>(this.newResourceLocation(key), maxSearchDist, componentType);
    }
    
    public void setCreativeTabFor(final L9Item item) {
        if (this.defaultCreativeTab != null) {
            item.func_77637_a(this.defaultCreativeTab);
        }
    }
    
    public void setCreativeTabFor(final L9Block block) {
        if (this.defaultCreativeTab != null) {
            block.func_149647_a(this.defaultCreativeTab);
        }
    }
    
    static {
        loadedVirtues = new LinkedHashMap<String, Virtue>();
    }
}
