// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core;

import net.minecraftforge.fml.relauncher.Side;
import binnie.core.network.packet.MessageBinnie;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import java.util.Iterator;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import binnie.core.network.BinniePacketHandler;
import com.google.common.base.Preconditions;
import binnie.core.proxy.IProxyCore;
import binnie.core.gui.IBinnieGUID;
import binnie.core.network.IPacketID;
import net.minecraftforge.common.MinecraftForge;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import java.util.List;
import binnie.core.network.IPacketProvider;

public abstract class AbstractMod implements IPacketProvider, IInitializable
{
    protected final List<IInitializable> modules;
    @Nullable
    private SimpleNetworkWrapper wrapper;
    
    public AbstractMod() {
        this.modules = new ArrayList<IInitializable>();
        BinnieCore.registerMod(this);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    protected abstract void registerModules();
    
    public abstract boolean isAvailable();
    
    public abstract String getChannel();
    
    @Override
    public IPacketID[] getPacketIDs() {
        return new IPacketID[0];
    }
    
    public IBinnieGUID[] getGUIDs() {
        return new IBinnieGUID[0];
    }
    
    public Class<?>[] getConfigs() {
        return new Class[0];
    }
    
    public abstract IProxyCore getProxy();
    
    public abstract String getModId();
    
    public SimpleNetworkWrapper getNetworkWrapper() {
        Preconditions.checkState(this.wrapper != null, (Object)"Tried to get network wrapper before it has been init.");
        return this.wrapper;
    }
    
    protected abstract Class<? extends BinniePacketHandler> getPacketHandler();
    
    public Object getMod() {
        return this;
    }
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        this.getProxy().setMod(this);
        this.registerModules();
        for (final Class<?> cls : this.getConfigs()) {
            Binnie.CONFIGURATION.registerConfiguration(cls, this);
        }
        this.getProxy().preInit();
        for (final IInitializable module : this.modules) {
            module.preInit();
        }
        this.preInitModules(event);
        this.getProxy().registerModels();
    }
    
    @Override
    public void preInit() {
    }
    
    protected void preInitModules(final FMLPreInitializationEvent event) {
    }
    
    @Override
    public void init() {
        this.getProxy().init();
        (this.wrapper = NetworkRegistry.INSTANCE.newSimpleChannel(this.getChannel())).registerMessage((Class)this.getPacketHandler(), (Class)MessageBinnie.class, 1, Side.CLIENT);
        this.wrapper.registerMessage((Class)this.getPacketHandler(), (Class)MessageBinnie.class, 1, Side.SERVER);
        for (final IInitializable module : this.modules) {
            module.init();
        }
        this.getProxy().registerItemAndBlockColors();
    }
    
    @Override
    public void postInit() {
        this.getProxy().postInit();
        for (final IInitializable module : this.modules) {
            module.postInit();
        }
    }
    
    protected final void addModule(final IInitializable init) {
        this.modules.add(init);
        MinecraftForge.EVENT_BUS.register((Object)init);
    }
}
