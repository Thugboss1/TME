// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import thelm.packageddraconic.block.BlockFusionCrafter;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import thelm.packageddraconic.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "packageddraconic", name = "PackagedDraconic", version = "1.12.2-1.0.0.13", dependencies = "required-after:packagedauto@[1.12.2-1.0.11,);required-after:draconicevolution;", guiFactory = "thelm.packageddraconic.client.gui.GuiPackagedDraconicConfigFactory")
public class PackagedDraconic
{
    public static final String MOD_ID = "packageddraconic";
    public static final String NAME = "PackagedDraconic";
    public static final String VERSION = "1.12.2-1.0.0.13";
    public static final String DEPENDENCIES = "required-after:packagedauto@[1.12.2-1.0.11,);required-after:draconicevolution;";
    public static final String GUI_FACTORY = "thelm.packageddraconic.client.gui.GuiPackagedDraconicConfigFactory";
    public static final CreativeTabs CREATIVE_TAB;
    @SidedProxy(clientSide = "thelm.packageddraconic.proxy.ClientProxy", serverSide = "thelm.packageddraconic.proxy.CommonProxy", modId = "packageddraconic")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void firstMovement(final FMLPreInitializationEvent event) {
        PackagedDraconic.proxy.register(event);
    }
    
    @Mod.EventHandler
    public void secondMovement(final FMLInitializationEvent event) {
        PackagedDraconic.proxy.register(event);
    }
    
    static {
        CREATIVE_TAB = new CreativeTabs("packageddraconic") {
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                return new ItemStack((Block)BlockFusionCrafter.INSTANCE);
            }
        };
    }
}
