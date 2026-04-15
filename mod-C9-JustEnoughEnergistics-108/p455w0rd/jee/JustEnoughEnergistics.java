// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee;

import p455w0rd.jee.init.ModNetworking;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "jee", name = "Just Enough Energistics", version = "1.0.8", dependencies = "required-after:appliedenergistics2@[rv6-stable-6,);required-after:jei@[4.14.3.242,)", acceptedMinecraftVersions = "[1.12.2]")
public class JustEnoughEnergistics
{
    @Mod.Instance("jee")
    public static JustEnoughEnergistics INSTANCE;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        ModNetworking.init();
    }
}
