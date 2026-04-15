// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import thelm.packagedauto.item.ItemPackage;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import thelm.packagedauto.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "packagedauto", name = "PackagedAuto", version = "1.12.2-1.0.12.46", guiFactory = "thelm.packagedauto.client.gui.GuiPackagedAutoConfigFactory")
public class PackagedAuto
{
    public static final String MOD_ID = "packagedauto";
    public static final String NAME = "PackagedAuto";
    public static final String VERSION = "1.12.2-1.0.12.46";
    public static final String GUI_FACTORY = "thelm.packagedauto.client.gui.GuiPackagedAutoConfigFactory";
    public static final CreativeTabs CREATIVE_TAB;
    @SidedProxy(clientSide = "thelm.packagedauto.proxy.ClientProxy", serverSide = "thelm.packagedauto.proxy.CommonProxy", modId = "packagedauto")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void firstMovement(final FMLPreInitializationEvent event) {
        PackagedAuto.proxy.register(event);
    }
    
    static {
        CREATIVE_TAB = new CreativeTabs("packagedauto") {
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                return new ItemStack((Item)ItemPackage.INSTANCE);
            }
        };
    }
}
