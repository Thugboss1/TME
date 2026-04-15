// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.focamacho.vampiresneedumbrellas.handlers.ModObjects;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.focamacho.vampiresneedumbrellas.handlers.RegistryHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.SidedProxy;
import com.focamacho.vampiresneedumbrellas.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "vampiresneedumbrellas", name = "Vampires Need Umbrellas", version = "1.4", acceptedMinecraftVersions = "[1.12.2]")
public class VampiresNeedUmbrellas
{
    public static final String MODID = "vampiresneedumbrellas";
    public static final String NAME = "Vampires Need Umbrellas";
    public static final String VERSION = "1.4";
    @SidedProxy(clientSide = "com.focamacho.vampiresneedumbrellas.proxy.ClientProxy", serverSide = "com.focamacho.vampiresneedumbrellas.proxy.CommonProxy")
    public static CommonProxy proxy;
    public static final CreativeTabs vampiresNeedUmbrellasTab;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        RegistryHandler.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        RegistryHandler.init(event);
    }
    
    static {
        vampiresNeedUmbrellasTab = new CreativeTabs("tab.vampiresNeedUmbrellas.name") {
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                return new ItemStack(ModObjects.umbrellaIron, 1, 0);
            }
            
            @SideOnly(Side.CLIENT)
            public boolean hasSearchBar() {
                return false;
            }
        };
    }
}
