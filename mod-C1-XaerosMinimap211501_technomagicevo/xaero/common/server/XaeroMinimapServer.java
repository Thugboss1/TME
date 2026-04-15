// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.server;

import java.io.IOException;
import java.io.FileNotFoundException;
import net.minecraftforge.fml.relauncher.Side;
import xaero.common.message.LevelMapPropertiesConsumer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.HashMap;
import xaero.common.server.events.ServerEvents;
import xaero.common.server.level.LevelMapPropertiesIO;
import xaero.common.server.level.LevelMapProperties;
import java.nio.file.Path;
import java.util.Map;
import xaero.common.IXaeroMinimap;

public class XaeroMinimapServer
{
    private IXaeroMinimap modMain;
    private Map<Path, LevelMapProperties> levelProperties;
    private LevelMapPropertiesIO propertiesIO;
    private ServerEvents serverEvents;
    
    public XaeroMinimapServer(final IXaeroMinimap modMain) {
        this.modMain = modMain;
        this.levelProperties = new HashMap<Path, LevelMapProperties>();
        this.propertiesIO = new LevelMapPropertiesIO();
    }
    
    public void load(final FMLInitializationEvent event) {
        System.out.println("Loading Xaero's Minimap - Stage 1/2 (Server)");
        this.serverEvents = new ServerEvents(this);
        MinecraftForge.EVENT_BUS.register((Object)this.serverEvents);
    }
    
    public void loadLater() {
        System.out.println("Loading Xaero's Minimap - Stage 2/2 (Server)");
        this.modMain.getNetwork().registerMessage((Class)LevelMapPropertiesConsumer.class, (Class)LevelMapProperties.class, 0, Side.CLIENT);
    }
    
    public LevelMapProperties getLevelProperties(final Path path) {
        LevelMapProperties properties = this.levelProperties.get(path);
        if (properties == null) {
            properties = new LevelMapProperties();
            try {
                this.propertiesIO.load(path, properties);
            }
            catch (final FileNotFoundException fnfe) {
                this.propertiesIO.save(path, properties);
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
            this.levelProperties.put(path, properties);
        }
        return properties;
    }
    
    public IXaeroMinimap getModMain() {
        return this.modMain;
    }
    
    public ServerEvents getServerEvents() {
        return this.serverEvents;
    }
}
