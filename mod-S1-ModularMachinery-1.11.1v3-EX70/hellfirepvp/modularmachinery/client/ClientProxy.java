// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client;

import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.client.gui.GuiScreenBlueprint;
import hellfirepvp.modularmachinery.common.item.ItemBlueprint;
import hellfirepvp.modularmachinery.client.gui.GuiContainerEnergyHatch;
import hellfirepvp.modularmachinery.common.tiles.base.TileEnergyHatch;
import hellfirepvp.modularmachinery.client.gui.GuiContainerFluidHatch;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;
import hellfirepvp.modularmachinery.client.gui.GuiContainerItemBus;
import hellfirepvp.modularmachinery.common.tiles.base.TileItemBus;
import hellfirepvp.modularmachinery.client.gui.GuiMachineController;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.color.ItemColors;
import hellfirepvp.modularmachinery.common.item.ItemDynamicColor;
import hellfirepvp.modularmachinery.common.registry.RegistryItems;
import net.minecraft.client.renderer.color.BlockColors;
import hellfirepvp.modularmachinery.common.block.BlockDynamicColor;
import hellfirepvp.modularmachinery.common.registry.RegistryBlocks;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import hellfirepvp.modularmachinery.common.block.BlockVariants;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.Optional;
import hellfirepvp.modularmachinery.common.base.Mods;
import hellfirepvp.modularmachinery.client.util.SelectionBoxRenderHelper;
import hellfirepvp.modularmachinery.client.util.DebugOverlayHelper;
import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.Lists;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.List;
import hellfirepvp.modularmachinery.client.util.BlockArrayPreviewRenderHelper;
import hellfirepvp.modularmachinery.common.CommonProxy;

public class ClientProxy extends CommonProxy
{
    public static ClientScheduler clientScheduler;
    public static BlockArrayPreviewRenderHelper renderHelper;
    private List<Block> blockModelsToRegister;
    private List<Item> itemModelsToRegister;
    
    public ClientProxy() {
        this.blockModelsToRegister = Lists.newLinkedList();
        this.itemModelsToRegister = Lists.newLinkedList();
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)ClientProxy.clientScheduler);
        MinecraftForge.EVENT_BUS.register((Object)this);
        MinecraftForge.EVENT_BUS.register((Object)new DebugOverlayHelper());
        MinecraftForge.EVENT_BUS.register((Object)new SelectionBoxRenderHelper());
        if (Mods.JEI.isPresent()) {
            this.registerJEIEventHandler();
        }
        super.preInit();
    }
    
    @Optional.Method(modid = "jei")
    private void registerJEIEventHandler() {
        MinecraftForge.EVENT_BUS.register((Object)new ClientMouseJEIGuiEventHandler());
    }
    
    @SubscribeEvent
    public void onModelRegister(final ModelRegistryEvent event) {
        this.registerModels();
    }
    
    private void registerModels() {
        for (final Block block : this.blockModelsToRegister) {
            final Item i = Item.func_150898_a(block);
            if (block instanceof BlockVariants) {
                for (final IBlockState state : ((BlockVariants)block).getValidStates()) {
                    final String unlocName = block.getClass().getSimpleName().toLowerCase();
                    final String name = unlocName + "_" + ((BlockVariants)block).getBlockStateName(state);
                    ModelBakery.registerItemVariants(i, new ResourceLocation[] { new ResourceLocation("modularmachinery", name) });
                    ModelLoader.setCustomModelResourceLocation(i, block.func_176201_c(state), new ModelResourceLocation("modularmachinery:" + name, "inventory"));
                }
            }
            else {
                ModelBakery.registerItemVariants(i, new ResourceLocation[] { new ResourceLocation("modularmachinery", block.getClass().getSimpleName().toLowerCase()) });
                ModelLoader.setCustomModelResourceLocation(i, 0, new ModelResourceLocation("modularmachinery:" + block.getClass().getSimpleName().toLowerCase(), "inventory"));
            }
        }
        for (final Item item : this.itemModelsToRegister) {
            String name2 = item.getClass().getSimpleName().toLowerCase();
            if (item instanceof ItemBlock) {
                name2 = ((ItemBlock)item).func_179223_d().getClass().getSimpleName().toLowerCase();
            }
            final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            item.func_150895_a(item.func_77640_w(), (NonNullList)list);
            if (list.size() > 0) {
                for (final ItemStack j : list) {
                    ModelLoader.setCustomModelResourceLocation(item, j.func_77952_i(), new ModelResourceLocation("modularmachinery:" + name2, "inventory"));
                }
            }
            else {
                ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("modularmachinery:" + name2, "inventory"));
            }
        }
    }
    
    private void registerPendingIBlockColorBlocks() {
        final BlockColors colors = Minecraft.func_71410_x().func_184125_al();
        for (final BlockDynamicColor b : RegistryBlocks.pendingIBlockColorBlocks) {
            colors.func_186722_a(b::getColorMultiplier, new Block[] { (Block)b });
        }
    }
    
    private void registerPendingIItemColorItems() {
        final ItemColors colors = Minecraft.func_71410_x().getItemColors();
        for (final ItemDynamicColor i : RegistryItems.pendingDynamicColorItems) {
            colors.func_186730_a(i::getColorFromItemstack, new Item[] { (Item)i });
        }
    }
    
    @Override
    public void init() {
        super.init();
        this.registerPendingIBlockColorBlocks();
        this.registerPendingIItemColorItems();
    }
    
    @Override
    public void postInit() {
        super.postInit();
    }
    
    @Override
    public void registerBlockModel(final Block block) {
        this.blockModelsToRegister.add(block);
    }
    
    @Override
    public void registerItemModel(final Item item) {
        this.itemModelsToRegister.add(item);
    }
    
    @Nullable
    @Override
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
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
                return new GuiMachineController((TileMachineController)present, player);
            }
            case BUS_INVENTORY: {
                return new GuiContainerItemBus((TileItemBus)present, player);
            }
            case TANK_INVENTORY: {
                return new GuiContainerFluidHatch((TileFluidTank)present, player);
            }
            case ENERGY_INVENTORY: {
                return new GuiContainerEnergyHatch((TileEnergyHatch)present, player);
            }
            case BLUEPRINT_PREVIEW: {
                ItemStack stack;
                if (x == 0) {
                    stack = Minecraft.func_71410_x().field_71439_g.func_184614_ca();
                }
                else {
                    stack = Minecraft.func_71410_x().field_71439_g.func_184592_cb();
                }
                final DynamicMachine machine = ItemBlueprint.getAssociatedMachine(stack);
                if (machine != null) {
                    return new GuiScreenBlueprint(machine);
                }
                break;
            }
        }
        return null;
    }
    
    static {
        ClientProxy.clientScheduler = new ClientScheduler();
        ClientProxy.renderHelper = new BlockArrayPreviewRenderHelper();
    }
}
