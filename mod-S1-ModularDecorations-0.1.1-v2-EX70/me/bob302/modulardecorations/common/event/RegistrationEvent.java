// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.event;

import me.bob302.modulardecorations.common.crafting.requirment.ModularDecorationRequirements;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import java.util.Iterator;
import me.bob302.modulardecorations.common.crafting.component.ModularDecorationsComponents;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import me.bob302.modulardecorations.common.registry.RegistryItems;
import net.minecraft.item.ItemBlock;
import me.bob302.modulardecorations.common.tile.ResearchTableTileEntity;
import me.bob302.modulardecorations.common.tile.CircuitPressTileEntity;
import me.bob302.modulardecorations.common.tile.ModularLampTileEntity;
import me.bob302.modulardecorations.common.tile.PocketDimensionCoreTileEntity;
import me.bob302.modulardecorations.common.tile.ConveyorBeltTileEntity;
import me.bob302.modulardecorations.common.tile.AssemblyLaserTileEntity;
import me.bob302.modulardecorations.common.tile.AssemblyArmTileEntity;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import me.bob302.modulardecorations.common.tile.SatelliteDishTileEntity;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import me.bob302.modulardecorations.ModularDecorations;
import me.bob302.modulardecorations.common.block.BlockResearchTable;
import me.bob302.modulardecorations.common.block.BlockCircuitPress;
import me.bob302.modulardecorations.common.block.BlockPocketDimensionCore;
import me.bob302.modulardecorations.common.block.BlockConveyorBelt;
import me.bob302.modulardecorations.common.block.BlockModularLamp;
import me.bob302.modulardecorations.common.block.BlockSatelliteDish;
import me.bob302.modulardecorations.common.block.BlockAssemblyLaser;
import me.bob302.modulardecorations.common.registry.RegistryBlocks;
import me.bob302.modulardecorations.common.block.BlockAssemblyArm;
import net.minecraft.block.material.Material;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;

public class RegistrationEvent
{
    private static IForgeRegistry<Item> itemRegistry;
    private static IForgeRegistry<Block> blockRegistry;
    
    @SubscribeEvent
    public void onRegisterBlocks(final RegistryEvent.Register<Block> event) {
        RegistrationEvent.blockRegistry = (IForgeRegistry<Block>)event.getRegistry();
        RegistryBlocks.BLOCK_ASSEMBLY_ARM = new BlockAssemblyArm(Material.field_151573_f);
        RegistryBlocks.BLOCK_ASSEMBLY_LASER = new BlockAssemblyLaser(Material.field_151573_f);
        RegistryBlocks.BLOCK_SATELLITE_DISH = new BlockSatelliteDish(Material.field_151573_f);
        RegistryBlocks.BLOCK_MODULAR_LAMP = new BlockModularLamp(Material.field_151573_f);
        RegistryBlocks.BLOCK_CONVEYOR_BELT = new BlockConveyorBelt(Material.field_151573_f);
        RegistryBlocks.BLOCK_POCKET_CORE = new BlockPocketDimensionCore(Material.field_151566_D);
        RegistryBlocks.BLOCK_CIRCUIT_PRESS = new BlockCircuitPress(Material.field_151573_f);
        RegistryBlocks.BLOCK_RESEARCH_TABLE = new BlockResearchTable(Material.field_151575_d);
        RegistryBlocks.BLOCK_ASSEMBLY_ARM.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_ASSEMBLY_LASER.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_SATELLITE_DISH.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_MODULAR_LAMP.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_CONVEYOR_BELT.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_POCKET_CORE.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_CIRCUIT_PRESS.func_149647_a(ModularDecorations.MOD_GROUP);
        RegistryBlocks.BLOCK_RESEARCH_TABLE.func_149647_a(ModularDecorations.MOD_GROUP);
        registerBlock((Block)RegistryBlocks.BLOCK_ASSEMBLY_ARM, "assembly_arm");
        registerBlock((Block)RegistryBlocks.BLOCK_ASSEMBLY_LASER, "assembly_laser");
        registerBlock((Block)RegistryBlocks.BLOCK_SATELLITE_DISH, "satellite_dish");
        registerBlock((Block)RegistryBlocks.BLOCK_MODULAR_LAMP, "modular_lamp");
        registerBlock((Block)RegistryBlocks.BLOCK_CONVEYOR_BELT, "conveyor_belt");
        registerBlock((Block)RegistryBlocks.BLOCK_POCKET_CORE, "pocket_dimension_core");
        registerBlock((Block)RegistryBlocks.BLOCK_CIRCUIT_PRESS, "circuit_press");
        registerBlock((Block)RegistryBlocks.BLOCK_RESEARCH_TABLE, "research_table");
    }
    
    @SubscribeEvent
    public void onRegisterEntities(final RegistryEvent.Register<EntityEntry> event) {
        GameRegistry.registerTileEntity((Class)SatelliteDishTileEntity.class, new ResourceLocation("modulardecorations", "satellite_dish_tile"));
        GameRegistry.registerTileEntity((Class)AssemblyArmTileEntity.class, new ResourceLocation("modulardecorations", "assembly_arm_tile"));
        GameRegistry.registerTileEntity((Class)AssemblyLaserTileEntity.class, new ResourceLocation("modulardecorations", "assembly_laser_tile"));
        GameRegistry.registerTileEntity((Class)ConveyorBeltTileEntity.class, new ResourceLocation("modulardecorations", "conveyor_belt_tile"));
        GameRegistry.registerTileEntity((Class)PocketDimensionCoreTileEntity.class, new ResourceLocation("modulardecorations", "pocket_dimension_core"));
        GameRegistry.registerTileEntity((Class)ModularLampTileEntity.class, new ResourceLocation("modulardecorations", "modular_lamp"));
        GameRegistry.registerTileEntity((Class)CircuitPressTileEntity.class, new ResourceLocation("modulardecorations", "circuit_press"));
        GameRegistry.registerTileEntity((Class)ResearchTableTileEntity.class, new ResourceLocation("modulardecorations", "research_table"));
    }
    
    @SubscribeEvent
    public void onRegisterItems(final RegistryEvent.Register<Item> event) {
        RegistrationEvent.itemRegistry = (IForgeRegistry<Item>)event.getRegistry();
        RegistryItems.ASSEMBLY_ARM = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_ASSEMBLY_ARM), "assembly_arm");
        RegistryItems.ASSEMBLY_LASER = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_ASSEMBLY_LASER), "assembly_laser");
        RegistryItems.SATELLITE_DISH = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_SATELLITE_DISH), "satellite_dish");
        RegistryItems.MODULAR_LAMP = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_MODULAR_LAMP), "modular_lamp");
        RegistryItems.CONVEYOR_BELT = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_CONVEYOR_BELT), "conveyor_belt");
        RegistryItems.POCKET_CORE = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_POCKET_CORE), "pocket_dimension_core");
        RegistryItems.CIRCUIT_PRESS = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_CIRCUIT_PRESS), "circuit_press");
        RegistryItems.RESEARCH_TABLE = registerItem((Item)new ItemBlock((Block)RegistryBlocks.BLOCK_RESEARCH_TABLE), "research_table");
    }
    
    public static <T extends Item> T registerItem(final T item, final String name) {
        registerItem(item, new ResourceLocation("modulardecorations", name));
        return item;
    }
    
    public static <T extends Item> T registerItem(final T item, final ResourceLocation name) {
        RegistrationEvent.itemRegistry.register((IForgeRegistryEntry)((Item)item.setRegistryName(name)).func_77655_b(name.toString().replace(":", ".")));
        return item;
    }
    
    public static void registerBlock(final Block block, final String name) {
        registerBlock(block, new ResourceLocation("modulardecorations", name));
    }
    
    public static void registerBlock(final Block block, final ResourceLocation name) {
        RegistrationEvent.blockRegistry.register((IForgeRegistryEntry)((Block)block.setRegistryName(name)).func_149663_c(name.toString().replace(":", ".")));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onModelRegistry(final ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(RegistryItems.ASSEMBLY_ARM, 0, new ModelResourceLocation("modulardecorations:assembly_arm", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.ASSEMBLY_LASER, 0, new ModelResourceLocation("modulardecorations:assembly_laser", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.SATELLITE_DISH, 0, new ModelResourceLocation("modulardecorations:satellite_dish", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.MODULAR_LAMP, 0, new ModelResourceLocation("modulardecorations:modular_lamp", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.CONVEYOR_BELT, 0, new ModelResourceLocation("modulardecorations:conveyor_belt", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.POCKET_CORE, 0, new ModelResourceLocation("modulardecorations:pocket_dimension_core", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.CIRCUIT_PRESS, 0, new ModelResourceLocation("modulardecorations:circuit_press", "inventory"));
        ModelLoader.setCustomModelResourceLocation(RegistryItems.RESEARCH_TABLE, 0, new ModelResourceLocation("modulardecorations:research_table", "inventory"));
    }
    
    @SubscribeEvent
    public static void onComponentTypeRegister(final RegistryEvent.Register<ComponentType> event) {
        for (final ComponentType component : ModularDecorationsComponents.COMPONENTS) {
            event.getRegistry().register((IForgeRegistryEntry)component);
        }
    }
    
    @SubscribeEvent
    public static void onRequirementTypeRegister(final RegistryEvent.Register event) {
        if (event.getGenericType() != RequirementType.class) {
            return;
        }
        for (final RequirementType requirement : ModularDecorationRequirements.REQUIREMENTS) {
            event.getRegistry().register((IForgeRegistryEntry)requirement);
        }
    }
}
