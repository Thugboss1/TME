// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.item.Item;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.ndrei.teslacorelib.config.TeslaCoreLibConfig;
import java.util.Arrays;
import net.ndrei.teslacorelib.items.gears.CoreGearType;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.world.World;
import com.buuz135.industrial.utils.IFFakePlayer;
import java.util.HashMap;
import net.minecraftforge.fml.common.SidedProxy;
import com.buuz135.industrial.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "industrialforegoing", name = "industrialforegoing", version = "1.12.2-1.12.2", dependencies = "required-after:forge@[14.23.5.2806,);required-after:teslacorelib@[1.0.15,);", guiFactory = "com.buuz135.industrial.config.GuiFactoryIndustrialForegoing", updateJSON = "https://raw.githubusercontent.com/Buuz135/Industrial-Foregoing/master/update.json", acceptedMinecraftVersions = "[1.12.2]")
public class IndustrialForegoing
{
    public static final SimpleNetworkWrapper NETWORK;
    public static CreativeTabs creativeTab;
    public static IndustrialForegoing instance;
    @SidedProxy(clientSide = "com.buuz135.industrial.proxy.client.ClientProxy", serverSide = "com.buuz135.industrial.proxy.CommonProxy")
    private static CommonProxy proxy;
    private static HashMap<Integer, IFFakePlayer> worldFakePlayer;
    
    public static FakePlayer getFakePlayer(final World world) {
        if (IndustrialForegoing.worldFakePlayer.containsKey(world.field_73011_w.getDimension())) {
            return IndustrialForegoing.worldFakePlayer.get(world.field_73011_w.getDimension());
        }
        if (world instanceof WorldServer) {
            final IFFakePlayer fakePlayer = new IFFakePlayer((WorldServer)world);
            IndustrialForegoing.worldFakePlayer.put(world.field_73011_w.getDimension(), fakePlayer);
            return fakePlayer;
        }
        return null;
    }
    
    public static FakePlayer getFakePlayer(final World world, final BlockPos pos) {
        final FakePlayer player = getFakePlayer(world);
        if (player != null) {
            player.func_70080_a((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 90.0f, 90.0f);
        }
        return player;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        IndustrialForegoing.instance = this;
        IndustrialForegoing.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        IndustrialForegoing.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        IndustrialForegoing.proxy.postInit();
    }
    
    @Mod.EventHandler
    public void construction(final FMLConstructionEvent event) {
        Arrays.asList("registerMachineCase", "registerGears", "registerGearTypes#" + CoreGearType.IRON.getMaterial(), "registerGearTypes#" + CoreGearType.GOLD.getMaterial(), "registerGearTypes#" + CoreGearType.DIAMOND.getMaterial(), "registerAddons", "registerSpeedAddons", "registerEnergyAddons").forEach(s -> TeslaCoreLibConfig.INSTANCE.setDefaultFlag(s, true));
        TeslaCoreLibConfig.INSTANCE.setDefaultFlag("allowChangeEnergyDisplay", false);
    }
    
    @Mod.EventHandler
    public void serverStart(final FMLServerStartingEvent event) {
        IndustrialForegoing.worldFakePlayer.clear();
    }
    
    static {
        NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel("industrialforegoing");
        IndustrialForegoing.creativeTab = new CreativeTabs("industrialforegoing") {
            public ItemStack func_78016_d() {
                return new ItemStack((Block)BlockRegistry.blackHoleUnitBlock).func_190926_b() ? new ItemStack((Item)ItemRegistry.strawItem) : new ItemStack((Block)BlockRegistry.blackHoleUnitBlock);
            }
        };
        IndustrialForegoing.worldFakePlayer = new HashMap<Integer, IFFakePlayer>();
        if (!FluidRegistry.isUniversalBucketEnabled()) {
            FluidRegistry.enableUniversalBucket();
        }
    }
}
