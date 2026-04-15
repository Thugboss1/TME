// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.Item;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.command.ICommand;
import flaxbeard.immersivepetroleum.common.util.CommandHandler;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import flaxbeard.immersivepetroleum.common.IPSaveData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.util.HashMap;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import flaxbeard.immersivepetroleum.api.energy.FuelHandler;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import flaxbeard.immersivepetroleum.api.crafting.DistillationRecipe;
import flaxbeard.immersivepetroleum.common.Config;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import flaxbeard.immersivepetroleum.common.network.IPPacketHandler;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.SidedProxy;
import flaxbeard.immersivepetroleum.common.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "immersivepetroleum", version = "1.1.9", dependencies = "required-after:immersiveengineering@[0.12-80,);", acceptedMinecraftVersions = "[1.12.2]")
public class ImmersivePetroleum
{
    public static final String MODID = "immersivepetroleum";
    public static final String VERSION = "1.1.9";
    @SidedProxy(clientSide = "flaxbeard.immersivepetroleum.client.ClientProxy", serverSide = "flaxbeard.immersivepetroleum.common.CommonProxy")
    public static CommonProxy proxy;
    @Mod.Instance("immersivepetroleum")
    public static ImmersivePetroleum INSTANCE;
    public static CreativeTabs creativeTab;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        IPContent.preInit();
        ImmersivePetroleum.proxy.preInit();
        ImmersivePetroleum.proxy.preInitEnd();
        IPPacketHandler.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        DistillationRecipe.energyModifier = Config.IPConfig.Refining.distillationTower_energyModifier;
        DistillationRecipe.timeModifier = Config.IPConfig.Refining.distillationTower_timeModifier;
        PumpjackHandler.oilChance = Config.IPConfig.Extraction.reservoir_chance;
        blusunrize.immersiveengineering.common.Config.manual_int.put("distillationTower_operationCost", (int)(2048.0f * Config.IPConfig.Refining.distillationTower_energyModifier));
        blusunrize.immersiveengineering.common.Config.manual_int.put("pumpjack_consumption", Config.IPConfig.Extraction.pumpjack_consumption);
        blusunrize.immersiveengineering.common.Config.manual_int.put("pumpjack_speed", Config.IPConfig.Extraction.pumpjack_speed);
        int oil_min = 1000000;
        int oil_max = 5000000;
        for (final PumpjackHandler.ReservoirType type : PumpjackHandler.reservoirList.keySet()) {
            if (type.name.equals("oil")) {
                oil_min = type.minSize;
                oil_max = type.maxSize;
                break;
            }
        }
        blusunrize.immersiveengineering.common.Config.manual_int.put("pumpjack_days", ((oil_max + oil_min) / 2 + oil_min) / (Config.IPConfig.Extraction.pumpjack_speed * 24000));
        blusunrize.immersiveengineering.common.Config.manual_double.put("autoLubricant_speedup", 1.25);
        IPContent.init();
        final HashMap<String, Integer> map = FuelHandler.getFuelFluxesPerTick();
        if (map.size() > 0 && map.containsKey("gasoline")) {
            blusunrize.immersiveengineering.common.Config.manual_int.put("portableGenerator_flux", map.get("gasoline"));
        }
        else {
            blusunrize.immersiveengineering.common.Config.manual_int.put("portableGenerator_flux", -1);
        }
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ImmersivePetroleum.INSTANCE, (IGuiHandler)ImmersivePetroleum.proxy);
        ImmersivePetroleum.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ImmersivePetroleum.proxy.postInit();
        PumpjackHandler.recalculateChances(true);
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartedEvent event) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            final World world = FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_();
            if (!world.field_72995_K) {
                IPSaveData worldData = (IPSaveData)world.func_72943_a((Class)IPSaveData.class, "ImmersivePetroleum-SaveData");
                if (worldData == null) {
                    worldData = new IPSaveData("ImmersivePetroleum-SaveData");
                    world.func_72823_a("ImmersivePetroleum-SaveData", (WorldSavedData)worldData);
                }
                IPSaveData.setInstance(world.field_73011_w.getDimension(), worldData);
            }
        }
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandHandler());
    }
    
    static {
        FluidRegistry.enableUniversalBucket();
        ImmersivePetroleum.creativeTab = new CreativeTabs("immersivepetroleum") {
            public ItemStack func_78016_d() {
                return ItemStack.field_190927_a;
            }
            
            public ItemStack func_151244_d() {
                final UniversalBucket bucket = ForgeModContainer.getInstance().universalBucket;
                final ItemStack stack = new ItemStack((Item)bucket);
                final FluidStack fs = new FluidStack(IPContent.fluidCrudeOil, bucket.getCapacity());
                final IFluidHandlerItem fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                if (fluidHandler.fill(fs, true) == fs.amount) {
                    return fluidHandler.getContainer();
                }
                return new ItemStack((Block)IPContent.blockFluidDiesel, 1, 0);
            }
            
            @SideOnly(Side.CLIENT)
            public void func_78018_a(final NonNullList<ItemStack> list) {
                final UniversalBucket bucket = ForgeModContainer.getInstance().universalBucket;
                ItemStack stack = new ItemStack((Item)bucket);
                FluidStack fs = new FluidStack(IPContent.fluidCrudeOil, bucket.getCapacity());
                IFluidHandlerItem fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                if (fluidHandler.fill(fs, true) == fs.amount) {
                    list.add((Object)fluidHandler.getContainer());
                }
                stack = new ItemStack((Item)bucket);
                fs = new FluidStack(IPContent.fluidDiesel, bucket.getCapacity());
                fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                if (fluidHandler.fill(fs, true) == fs.amount) {
                    list.add((Object)fluidHandler.getContainer());
                }
                stack = new ItemStack((Item)bucket);
                fs = new FluidStack(IPContent.fluidGasoline, bucket.getCapacity());
                fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                if (fluidHandler.fill(fs, true) == fs.amount) {
                    list.add((Object)fluidHandler.getContainer());
                }
                stack = new ItemStack((Item)bucket);
                fs = new FluidStack(IPContent.fluidLubricant, bucket.getCapacity());
                fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                if (fluidHandler.fill(fs, true) == fs.amount) {
                    list.add((Object)fluidHandler.getContainer());
                }
                stack = new ItemStack((Item)bucket);
                fs = new FluidStack(IPContent.fluidNapalm, bucket.getCapacity());
                fluidHandler = (IFluidHandlerItem)new FluidBucketWrapper(stack);
                if (fluidHandler.fill(fs, true) == fs.amount) {
                    list.add((Object)fluidHandler.getContainer());
                }
                super.func_78018_a((NonNullList)list);
            }
        };
    }
}
