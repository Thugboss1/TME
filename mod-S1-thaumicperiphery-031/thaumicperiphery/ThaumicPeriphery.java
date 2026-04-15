// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.SidedProxy;
import thaumicperiphery.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumicperiphery", name = "Thaumic Periphery", version = "0.3.1", dependencies = "required-after:thaumcraft;after:botania;after:embers;after:mysticalmechanics;before:mystgears", acceptedMinecraftVersions = "[1.12.2]")
public class ThaumicPeriphery
{
    public static final String MODID = "thaumicperiphery";
    public static final String NAME = "Thaumic Periphery";
    public static final String VERSION = "0.3.1";
    public static final String DEPENDENCIES = "required-after:thaumcraft;after:botania;after:embers;after:mysticalmechanics;before:mystgears";
    public static boolean botaniaLoaded;
    public static boolean embersLoaded;
    public static boolean mysticalMechanicsLoaded;
    @SidedProxy(clientSide = "thaumicperiphery.proxy.ClientProxy", serverSide = "thaumicperiphery.proxy.CommonProxy")
    public static CommonProxy proxy;
    @Mod.Instance
    public static ThaumicPeriphery instance;
    public static CreativeTabs thaumicPeripheryTab;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThaumicPeriphery.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        ThaumicPeriphery.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThaumicPeriphery.proxy.postInit(event);
    }
    
    static {
        ThaumicPeriphery.botaniaLoaded = Loader.isModLoaded("botania");
        ThaumicPeriphery.embersLoaded = Loader.isModLoaded("embers");
        ThaumicPeriphery.mysticalMechanicsLoaded = Loader.isModLoaded("mysticalmechanics");
        ThaumicPeriphery.thaumicPeripheryTab = new CreativeTabs("thaumicperiphery") {
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                ItemStack stack;
                if (Config.emberCaster) {
                    stack = new ItemStack(ModContent.caster_ember);
                }
                else if (Config.manaCaster) {
                    stack = new ItemStack(ModContent.caster_elementium);
                }
                else {
                    stack = new ItemStack(ItemsTC.casterBasic);
                }
                return stack;
            }
        };
    }
}
