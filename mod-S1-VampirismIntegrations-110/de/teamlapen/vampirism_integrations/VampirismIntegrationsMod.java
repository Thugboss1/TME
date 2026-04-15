// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.command.ICommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import de.teamlapen.vampirism_integrations.tan.TANCompat;
import de.teamlapen.vampirism_integrations.bloodmagic.BloodmagicCompat;
import de.teamlapen.vampirism_integrations.evilcraft.EvilCraftCompat;
import de.teamlapen.vampirism_integrations.tconstruct.TConstructCompat;
import de.teamlapen.vampirism_integrations.toroquest.ToroQuestCompat;
import de.teamlapen.vampirism_integrations.waila.WailaModCompat;
import de.teamlapen.vampirism_integrations.abyssalcraft.AbyssalcraftCompat;
import de.teamlapen.vampirism_integrations.bop.BOPCompat;
import de.teamlapen.vampirism_integrations.mca.MCACompat;
import de.teamlapen.lib.lib.util.VersionChecker;
import javax.annotation.Nonnull;
import de.teamlapen.lib.lib.util.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "vampirism_integrations", version = "vampirism_integrations", dependencies = "required-after:forge@[14.23.0.2550,);required-after:vampirism@[1.5.0-beta.1,];after:guideapi;after:mca@[1.12.2-5.3.1,);after:biomesoplenty;after:abyssalcraft", updateJSON = "http://maxanier.de/projects/vampirism/versions_integrations.json", acceptedMinecraftVersions = "[1.12.2]")
public class VampirismIntegrationsMod
{
    public static final Logger log;
    @Mod.Instance
    public static VampirismIntegrationsMod instance;
    public static boolean inDev;
    @Nonnull
    public final ModCompatLoader compatLoader;
    private VersionChecker.VersionInfo versionInfo;
    
    public VampirismIntegrationsMod() {
        (this.compatLoader = new ModCompatLoader("vampirism/vampirism_integrations.cfg")).addModCompat(new VampirismCompat());
        this.compatLoader.addModCompat(new MCACompat());
        this.compatLoader.addModCompat(new BOPCompat());
        this.compatLoader.addModCompat(new AbyssalcraftCompat());
        this.compatLoader.addModCompat(new WailaModCompat());
        this.compatLoader.addModCompat(new ToroQuestCompat());
        this.compatLoader.addModCompat(new TConstructCompat());
        this.compatLoader.addModCompat(new EvilCraftCompat());
        this.compatLoader.addModCompat(new BloodmagicCompat());
        this.compatLoader.addModCompat(new TANCompat());
    }
    
    public VersionChecker.VersionInfo getVersionInfo() {
        return this.versionInfo;
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        final String currentVersion = "@VERSION@".equals("1.12.2-1.1.0") ? "0.0.0-test" : "1.12.2-1.1.0";
        if (VampirismCompat.disableVersionCheck) {
            this.versionInfo = new VersionChecker.VersionInfo(currentVersion);
        }
        else {
            this.versionInfo = VersionChecker.executeVersionCheck("http://maxanier.de/projects/vampirism/versions_integrations.json", currentVersion);
        }
        this.compatLoader.onInitStep(IInitListener.Step.INIT, (FMLStateEvent)event);
    }
    
    @Mod.EventHandler
    public void onServerStart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new Command());
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        this.compatLoader.onInitStep(IInitListener.Step.POST_INIT, (FMLStateEvent)event);
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        this.checkDevEnv();
        this.compatLoader.onInitStep(IInitListener.Step.PRE_INIT, (FMLStateEvent)event);
        MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
    }
    
    private void checkDevEnv() {
        if (Launch.blackboard.get("fml.deobfuscatedEnvironment")) {
            VampirismIntegrationsMod.inDev = true;
            VampirismIntegrationsMod.log.setDebug(true);
            if (FMLCommonHandler.instance().getSide().isClient()) {
                VampirismIntegrationsMod.log.displayModID();
            }
        }
    }
    
    static {
        log = new Logger("vampirism_integrations", "de.teamlapen.vampirism_integrations");
        VampirismIntegrationsMod.inDev = false;
    }
}
