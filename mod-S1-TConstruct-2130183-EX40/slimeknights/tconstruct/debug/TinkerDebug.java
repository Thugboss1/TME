// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.debug;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import net.minecraftforge.fluids.FluidRegistry;
import slimeknights.tconstruct.library.Util;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import slimeknights.tconstruct.library.utils.ListUtil;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraft.command.ICommand;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import com.google.common.eventbus.Subscribe;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.tconstruct.common.config.Config;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import slimeknights.mantle.pulsar.pulse.Pulse;

@Pulse(id = "TinkerDebug", description = "Debug utilities", defaultEnable = false)
public class TinkerDebug
{
    public static final String PulseId = "TinkerDebug";
    static final Logger log;
    
    @Subscribe
    public void preInit(final FMLPreInitializationEvent event) {
        if (Config.dumpTextureMap) {
            MinecraftForge.EVENT_BUS.register((Object)new TextureDump());
        }
    }
    
    @SubscribeEvent
    public void testSmelteryIMC(final RegistryEvent.Register<Item> event) {
        if (Config.testIMC) {
            TestIMC.integrateSmeltery();
        }
    }
    
    @Subscribe
    public void init(final FMLInitializationEvent event) {
        if (Config.testIMC) {
            TestIMC.testAll();
        }
    }
    
    @Subscribe
    public void postInit(final FMLPostInitializationEvent event) {
        if (event.getSide().isClient()) {
            ClientCommandHandler.instance.func_71560_a((ICommand)new ReloadResources());
        }
    }
    
    @Subscribe
    public void serverStart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new DamageTool());
        event.registerServerCommand((ICommand)new TestTool());
        event.registerServerCommand((ICommand)new GenValidModifiers());
        event.registerServerCommand((ICommand)new BreakTool());
        if (event.getSide().isClient()) {
            ClientCommandHandler.instance.func_71560_a((ICommand)new LocalizationCheckCommand());
            ClientCommandHandler.instance.func_71560_a((ICommand)new DumpMaterialTest());
            ClientCommandHandler.instance.func_71560_a((ICommand)new FindBestTool());
            ClientCommandHandler.instance.func_71560_a((ICommand)new GetToolGrowth());
            ClientCommandHandler.instance.func_71560_a((ICommand)new CompareVanilla());
            ClientCommandHandler.instance.func_71560_a((ICommand)new ListValidModifiers());
        }
        sanityCheck();
    }
    
    public static void sanityCheck() {
        for (final IModifier modifier : TinkerRegistry.getAllModifiers()) {
            try {
                modifier.matches(ListUtil.getListFrom(new ItemStack(Items.field_151055_y)));
                modifier.matches((NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a));
            }
            catch (final Exception e) {
                TinkerDebug.log.error("Caught exception in modifier " + modifier.getIdentifier(), (Throwable)e);
            }
        }
        for (final ResourceLocation identifier : Block.field_149771_c.func_148742_b()) {
            if (!identifier.func_110624_b().equals(Util.RESOURCE)) {
                continue;
            }
            final Block block = (Block)Block.field_149771_c.func_82594_a((Object)identifier);
            for (int i = 0; i < 16; ++i) {
                try {
                    final IBlockState state = block.func_176203_a(i);
                    state.func_177230_c().func_176201_c(state);
                }
                catch (final Exception e2) {
                    TinkerDebug.log.error("Caught exception when checking block " + identifier + ":" + i, (Throwable)e2);
                }
            }
        }
        for (final ResourceLocation identifier : Item.field_150901_e.func_148742_b()) {
            if (!identifier.func_110624_b().equals(Util.RESOURCE)) {
                continue;
            }
            final Item item = (Item)Item.field_150901_e.func_82594_a((Object)identifier);
            for (int i = 0; i < 32767; ++i) {
                try {
                    item.func_77647_b(i);
                }
                catch (final Exception e2) {
                    TinkerDebug.log.error("Caught exception when checking item " + identifier + ":" + i, (Throwable)e2);
                }
            }
        }
        for (final Map.Entry<String, Fluid> entry : FluidRegistry.getRegisteredFluids().entrySet()) {
            if (entry.getKey() == null || entry.getKey().isEmpty()) {
                TinkerDebug.log.error("Fluid " + entry.getValue().getUnlocalizedName() + " has an empty name registered!");
            }
            final String name = FluidRegistry.getFluidName((Fluid)entry.getValue());
            if (name == null || name.isEmpty()) {
                TinkerDebug.log.error("Fluid " + entry.getValue().getUnlocalizedName() + " is registered with an empty name!");
            }
        }
        TinkerDebug.log.info("Sanity Check Complete");
    }
    
    static {
        log = Util.getLogger("TinkerDebug");
    }
}
