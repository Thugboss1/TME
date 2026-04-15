// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution;

import com.brandon3055.draconicevolution.client.gui.GuiRecipeBuilder;
import com.brandon3055.draconicevolution.client.gui.toolconfig.GuiJunkFilter;
import com.brandon3055.draconicevolution.client.gui.GuiEnergyCrystal;
import com.brandon3055.draconicevolution.client.gui.GuiFusionCraftingCore;
import com.brandon3055.draconicevolution.client.gui.GuiEnergyCore;
import com.brandon3055.draconicevolution.client.gui.GuiFlowGate;
import com.brandon3055.draconicevolution.client.gui.GuiReactor;
import com.brandon3055.draconicevolution.client.gui.GuiDraconiumChest;
import com.brandon3055.draconicevolution.client.gui.GuiDissEnchanter;
import com.brandon3055.draconicevolution.client.gui.GuiGenerator;
import com.brandon3055.draconicevolution.client.gui.GuiEnergyinfuser;
import com.brandon3055.draconicevolution.client.gui.GuiEntityDetector;
import com.brandon3055.draconicevolution.client.gui.GuiParticleGenerator;
import com.brandon3055.draconicevolution.blocks.tileentity.TileParticleGenerator;
import com.brandon3055.draconicevolution.client.gui.GuiGrinder;
import com.brandon3055.draconicevolution.client.gui.GuiDislocator;
import com.brandon3055.draconicevolution.client.gui.GuiCelestialManipulator;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.inventory.ContainerRecipeBuilder;
import com.brandon3055.draconicevolution.inventory.ContainerJunkFilter;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import com.brandon3055.draconicevolution.items.tools.MiningToolBase;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import com.brandon3055.draconicevolution.inventory.ContainerEnergyCrystal;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import com.brandon3055.draconicevolution.blocks.tileentity.flowgate.TileFlowGate;
import com.brandon3055.draconicevolution.inventory.ContainerFusionCraftingCore;
import com.brandon3055.draconicevolution.blocks.tileentity.TileFusionCraftingCore;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import com.brandon3055.draconicevolution.inventory.ContainerReactor;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import com.brandon3055.draconicevolution.inventory.ContainerDraconiumChest;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import com.brandon3055.draconicevolution.inventory.ContainerDissEnchanter;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDissEnchanter;
import com.brandon3055.draconicevolution.inventory.ContainerGenerator;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGenerator;
import com.brandon3055.draconicevolution.inventory.ContainerEnergyInfuser;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyInfuser;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEntityDetector;
import com.brandon3055.draconicevolution.inventory.ContainerGrinder;
import com.brandon3055.draconicevolution.blocks.tileentity.TileGrinder;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import com.brandon3055.draconicevolution.inventory.ContainerDummy;
import com.brandon3055.draconicevolution.blocks.tileentity.TileCelestialManipulator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static final GuiHandler instance;
    public static final int GUIID_CELESTIAL = 0;
    public static final int GUIID_SUN_DIAL = 1;
    public static final int GUIID_GRINDER = 2;
    public static final int GUIID_TELEPORTER = 3;
    public static final int GUIID_PARTICLEGEN = 5;
    public static final int GUIID_ENTITY_DETECTOR = 6;
    public static final int GUIID_ENERGY_INFUSER = 7;
    public static final int GUIID_GENERATOR = 8;
    public static final int GUIID_MANUAL = 9;
    public static final int GUIID_DISSENCHANTER = 10;
    public static final int GUIID_DRACONIUM_CHEST = 11;
    public static final int GUIID_TOOL_CONFIG = 12;
    public static final int GUIID_FLOW_GATE = 13;
    public static final int GUIID_REACTOR = 14;
    public static final int GUIID_UPGRADE_MODIFIER = 15;
    public static final int GUIID_ENERGY_CORE = 16;
    public static final int GUIID_FUSION_CRAFTING = 17;
    public static final int GUIID_ENERGY_CRYSTAL = 18;
    public static final int GUIID_JUNK_FILTER = 19;
    public static final int GUIID_CONTAINER_TEMPLATE = 100;
    
    public static void initialize() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)DraconicEvolution.instance, (IGuiHandler)GuiHandler.instance);
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tile = world.func_175625_s(pos);
        switch (ID) {
            case 0: {
                if (tile instanceof TileCelestialManipulator) {
                    return new ContainerDummy((TileBCBase)tile, player, 19, 120);
                }
                break;
            }
            case 2: {
                if (tile instanceof TileGrinder) {
                    return new ContainerGrinder(player.field_71071_by, (TileGrinder)tile);
                }
                break;
            }
            case 6: {
                if (tile instanceof TileEntityDetector) {
                    return new ContainerDummy((TileBCBase)tile, player, 19, 120);
                }
                break;
            }
            case 7: {
                if (tile instanceof TileEnergyInfuser) {
                    return new ContainerEnergyInfuser(player, (TileEnergyInfuser)tile);
                }
                break;
            }
            case 8: {
                if (tile instanceof TileGenerator) {
                    return new ContainerGenerator(player, (TileGenerator)tile);
                }
                break;
            }
            case 10: {
                if (tile instanceof TileDissEnchanter) {
                    return new ContainerDissEnchanter(player.field_71071_by, (TileDissEnchanter)tile);
                }
                break;
            }
            case 11: {
                if (tile instanceof TileDraconiumChest) {
                    return new ContainerDraconiumChest(player, (TileDraconiumChest)tile);
                }
                break;
            }
            case 14: {
                if (tile instanceof TileReactorCore) {
                    return new ContainerReactor(player, (TileReactorCore)tile);
                }
                break;
            }
            case 16: {
                if (tile instanceof TileEnergyStorageCore) {
                    return new ContainerBCBase(player, (TileBCBase)tile).addPlayerSlots(10, 116);
                }
                break;
            }
            case 17: {
                if (tile instanceof TileFusionCraftingCore) {
                    return new ContainerFusionCraftingCore(player, (TileFusionCraftingCore)tile);
                }
                break;
            }
            case 13: {
                if (tile instanceof TileFlowGate) {
                    return new ContainerDummy((TileBCBase)tile, player, -1, -1);
                }
                break;
            }
            case 18: {
                if (tile instanceof TileCrystalBase) {
                    return new ContainerEnergyCrystal(player, (TileCrystalBase)tile);
                }
                break;
            }
            case 19: {
                final PlayerSlot slot = PlayerSlot.fromIndexes(x, y);
                final ItemStack stack = slot.getStackInSlot(player);
                if (stack.func_77973_b() instanceof MiningToolBase && stack.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                    final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                    return new ContainerJunkFilter(player, slot, handler);
                }
                break;
            }
            case 2016: {
                return new ContainerRecipeBuilder(player);
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        final TileEntity tile = world.func_175625_s(pos);
        switch (ID) {
            case 0: {
                if (tile instanceof TileCelestialManipulator) {
                    return new GuiCelestialManipulator(player, (TileCelestialManipulator)tile);
                }
                break;
            }
            case 3: {
                return new GuiDislocator(player);
            }
            case 2: {
                if (tile instanceof TileGrinder) {
                    return new GuiGrinder(player.field_71071_by, (TileGrinder)tile);
                }
                break;
            }
            case 5: {
                if (tile instanceof TileParticleGenerator) {
                    return new GuiParticleGenerator((TileParticleGenerator)tile);
                }
            }
            case 6: {
                if (tile instanceof TileEntityDetector) {
                    return new GuiEntityDetector(player, (TileEntityDetector)tile);
                }
                break;
            }
            case 7: {
                if (tile instanceof TileEnergyInfuser) {
                    return new GuiEnergyinfuser(player, (TileEnergyInfuser)tile);
                }
                break;
            }
            case 8: {
                if (tile instanceof TileGenerator) {
                    return new GuiGenerator(player, (TileGenerator)tile);
                }
                break;
            }
            case 10: {
                if (tile instanceof TileDissEnchanter) {
                    return new GuiDissEnchanter(player, new ContainerDissEnchanter(player.field_71071_by, (TileDissEnchanter)tile));
                }
                break;
            }
            case 11: {
                if (tile instanceof TileDraconiumChest) {
                    return new GuiDraconiumChest((TileDraconiumChest)tile, new ContainerDraconiumChest(player, (TileDraconiumChest)tile));
                }
                break;
            }
            case 14: {
                if (tile instanceof TileReactorCore) {
                    return new GuiReactor(player, (TileReactorCore)tile);
                }
                break;
            }
            case 13: {
                if (tile instanceof TileFlowGate) {
                    return new GuiFlowGate((TileFlowGate)tile, player);
                }
                break;
            }
            case 16: {
                if (tile instanceof TileEnergyStorageCore) {
                    return new GuiEnergyCore(player, (TileEnergyStorageCore)tile);
                }
                break;
            }
            case 17: {
                if (tile instanceof TileFusionCraftingCore) {
                    return new GuiFusionCraftingCore(player, (TileFusionCraftingCore)tile);
                }
                break;
            }
            case 18: {
                if (tile instanceof TileCrystalBase) {
                    return new GuiEnergyCrystal(player, (TileCrystalBase)tile);
                }
                break;
            }
            case 19: {
                final PlayerSlot slot = PlayerSlot.fromIndexes(x, y);
                final ItemStack stack = slot.getStackInSlot(player);
                if (stack.func_77973_b() instanceof MiningToolBase && stack.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null)) {
                    final IItemHandler handler = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                    return new GuiJunkFilter(player, slot, handler);
                }
                break;
            }
            case 2016: {
                return new GuiRecipeBuilder(player);
            }
        }
        return null;
    }
    
    static {
        instance = new GuiHandler();
    }
}
