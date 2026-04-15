// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal;

import WayofTime.bloodmagic.iface.IActivatable;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Sets;
import net.minecraft.launchwrapper.Launch;
import java.util.Locale;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import arcaratus.bloodarsenal.registry.BloodArsenalSounds;
import net.minecraftforge.fml.common.network.IGuiHandler;
import arcaratus.bloodarsenal.client.gui.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import arcaratus.bloodarsenal.registry.ModRecipes;
import arcaratus.bloodarsenal.network.BloodArsenalPacketHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Iterator;
import arcaratus.bloodarsenal.registry.ModModifiers;
import java.util.Collection;
import arcaratus.bloodarsenal.compat.CompatibilityPlugin;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.io.File;
import net.minecraft.creativetab.CreativeTabs;
import arcaratus.bloodarsenal.compat.ICompatibilityPlugin;
import java.util.Set;
import net.minecraftforge.fml.common.SidedProxy;
import arcaratus.bloodarsenal.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "bloodarsenal", version = "1.12.2-2.2.2-31", name = "Blood Arsenal", dependencies = "required-after:bloodmagic@[1.12.2-2.3.0,);required-after:baubles;after:guideapi;after:tconstruct", acceptedMinecraftVersions = "[1.12.2]")
public class BloodArsenal
{
    public static final String MOD_ID = "bloodarsenal";
    public static final String NAME = "Blood Arsenal";
    public static final String VERSION = "1.12.2-2.2.2-31";
    public static final String DOMAIN;
    public static final boolean IS_DEV;
    @SidedProxy(serverSide = "arcaratus.bloodarsenal.proxy.CommonProxy", clientSide = "arcaratus.bloodarsenal.proxy.ClientProxy")
    public static CommonProxy PROXY;
    @Mod.Instance("bloodarsenal")
    public static BloodArsenal INSTANCE;
    public static final Set<ICompatibilityPlugin> COMPAT_PLUGINS;
    public static final CreativeTabs TAB_BLOOD_ARSENAL;
    public static File configDir;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        BloodArsenal.COMPAT_PLUGINS.addAll(CompatibilityPlugin.Gather.gather(event.getAsmData()));
        BloodArsenal.configDir = new File(event.getModConfigurationDirectory(), "bloodarsenal");
        for (final ICompatibilityPlugin plugin : BloodArsenal.COMPAT_PLUGINS) {
            plugin.preInit();
        }
        ModModifiers.init();
        BloodArsenal.PROXY.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        BloodArsenalPacketHandler.init();
        ModRecipes.init();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)BloodArsenal.INSTANCE, (IGuiHandler)new GuiHandler());
        for (final ICompatibilityPlugin plugin : BloodArsenal.COMPAT_PLUGINS) {
            plugin.init();
        }
        RegistryShenanigans.init();
        BloodArsenalSounds.init();
        BloodArsenal.PROXY.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        for (final ICompatibilityPlugin plugin : BloodArsenal.COMPAT_PLUGINS) {
            plugin.postInit();
        }
        BloodArsenal.PROXY.postInit();
    }
    
    static {
        DOMAIN = "bloodarsenal".toLowerCase(Locale.ENGLISH) + ":";
        IS_DEV = Launch.blackboard.get("fml.deobfuscatedEnvironment");
        COMPAT_PLUGINS = Sets.newHashSet();
        TAB_BLOOD_ARSENAL = new CreativeTabs("bloodarsenal.creative_tab") {
            public ItemStack func_78016_d() {
                final ItemStack sword = new ItemStack(RegistrarBloodArsenalItems.STASIS_SWORD);
                final IActivatable activatable = (IActivatable)sword.func_77973_b();
                activatable.setActivatedState(sword, true);
                return sword;
            }
        };
    }
}
