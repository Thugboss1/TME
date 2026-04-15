// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common;

import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.common.container.ContainerEnergyHatch;
import hellfirepvp.modularmachinery.common.tiles.base.TileEnergyHatch;
import hellfirepvp.modularmachinery.common.container.ContainerFluidHatch;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;
import hellfirepvp.modularmachinery.common.container.ContainerItemBus;
import hellfirepvp.modularmachinery.common.tiles.base.TileItemBus;
import hellfirepvp.modularmachinery.common.container.ContainerController;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapterRegistry;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.machine.MachineRegistry;
import hellfirepvp.modularmachinery.common.crafting.IntegrationTypeHelper;
import hellfirepvp.modularmachinery.common.util.FuelItemHelper;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationCrafttweaker;
import hellfirepvp.modularmachinery.common.base.Mods;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.block.Block;
import hellfirepvp.modularmachinery.common.lib.BlocksMM;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.registry.internal.PrimerEventHandler;
import net.minecraftforge.common.MinecraftForge;
import java.io.File;
import hellfirepvp.modularmachinery.common.registry.internal.InternalRegistryPrimer;
import hellfirepvp.modularmachinery.common.data.ModDataHolder;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler
{
    public static CreativeTabs creativeTabModularMachinery;
    public static ModDataHolder dataHolder;
    public static InternalRegistryPrimer registryPrimer;
    
    public void loadModData(final File configDir) {
        CommonProxy.dataHolder.setup(configDir);
        if (CommonProxy.dataHolder.requiresDefaultMachinery()) {
            CommonProxy.dataHolder.copyDefaultMachinery();
        }
    }
    
    public CommonProxy() {
        CommonProxy.registryPrimer = new InternalRegistryPrimer();
        MinecraftForge.EVENT_BUS.register((Object)new PrimerEventHandler(CommonProxy.registryPrimer));
    }
    
    public void preInit() {
        CommonProxy.creativeTabModularMachinery = new CreativeTabs("modularmachinery") {
            public ItemStack func_78016_d() {
                return new ItemStack((Block)BlocksMM.blockController);
            }
        };
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)"modularmachinery", (IGuiHandler)this);
        if (Mods.CRAFTTWEAKER.isPresent()) {
            MinecraftForge.EVENT_BUS.register((Object)new ModIntegrationCrafttweaker());
        }
    }
    
    public void init() {
        FuelItemHelper.initialize();
        IntegrationTypeHelper.filterModIdComponents();
        IntegrationTypeHelper.filterModIdRequirementTypes();
        MachineRegistry.getRegistry().registerMachines(MachineRegistry.getRegistry().loadMachines(null));
        RecipeAdapterRegistry.registerDynamicMachineAdapters();
        RecipeRegistry.getRegistry().loadRecipeRegistry(null, true);
    }
    
    public void postInit() {
    }
    
    public void registerBlockModel(final Block block) {
    }
    
    public void registerItemModel(final Item item) {
    }
    
    @Nullable
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final GuiType type = GuiType.values()[MathHelper.func_76125_a(ID, 0, GuiType.values().length - 1)];
        final Class<? extends TileEntity> required = type.requiredTileEntity;
        TileEntity present = null;
        if (required != null) {
            final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
            if (te == null || !required.isAssignableFrom(te.getClass())) {
                return null;
            }
            present = te;
        }
        switch (type) {
            case CONTROLLER: {
                return new ContainerController((TileMachineController)present, player);
            }
            case BUS_INVENTORY: {
                return new ContainerItemBus((TileItemBus)present, player);
            }
            case TANK_INVENTORY: {
                return new ContainerFluidHatch((TileFluidTank)present, player);
            }
            case ENERGY_INVENTORY: {
                return new ContainerEnergyHatch((TileEnergyHatch)present, player);
            }
            default: {
                return null;
            }
        }
    }
    
    @Nullable
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
    
    static {
        CommonProxy.dataHolder = new ModDataHolder();
    }
    
    public enum GuiType
    {
        CONTROLLER((Class<? extends TileEntity>)TileMachineController.class), 
        BUS_INVENTORY((Class<? extends TileEntity>)TileItemBus.class), 
        TANK_INVENTORY((Class<? extends TileEntity>)TileFluidTank.class), 
        ENERGY_INVENTORY((Class<? extends TileEntity>)TileEnergyHatch.class), 
        BLUEPRINT_PREVIEW((Class<? extends TileEntity>)null);
        
        public final Class<? extends TileEntity> requiredTileEntity;
        
        private GuiType(final Class<? extends TileEntity> requiredTileEntity) {
            this.requiredTileEntity = requiredTileEntity;
        }
    }
}
