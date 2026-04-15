// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import de.teamlapen.vampirism.tileentity.TileAlchemicalCauldron;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.client.render.tiles.TotemTESR;
import de.teamlapen.vampirism.tileentity.TileTotem;
import de.teamlapen.vampirism.client.render.tiles.PedestalTESR;
import de.teamlapen.vampirism.tileentity.TilePedestal;
import de.teamlapen.vampirism.client.render.tiles.AltarInfusionTESR;
import de.teamlapen.vampirism.tileentity.TileAltarInfusion;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import de.teamlapen.vampirism.client.render.tiles.CoffinTESR;
import de.teamlapen.vampirism.tileentity.TileCoffin;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.blocks.BlockGarlicBeacon;
import de.teamlapen.vampirism.blocks.VampirismFlower;
import net.minecraft.util.EnumFacing;
import de.teamlapen.vampirism.blocks.BlockCastleSlab;
import de.teamlapen.vampirism.blocks.BlockAltarPillar;
import net.minecraft.util.IStringSerializable;
import de.teamlapen.vampirism.blocks.BlockCastleBlock;
import net.minecraft.item.Item;
import de.teamlapen.lib.lib.util.InventoryRenderHelper;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModBlocksRender
{
    public static void register() {
        registerRenderer();
        registerTileRenderer();
    }
    
    static void registerColors() {
        Minecraft.func_71410_x().func_184125_al().func_186722_a((state, worldIn, pos, tintIndex) -> {
            if (tintIndex == 1) {
                return 10053375;
            }
            return 8934911;
        }, new Block[] { ModBlocks.alchemical_fire });
        Minecraft.func_71410_x().func_184125_al().func_186722_a((state, worldIn, pos, tintIndex) -> {
            if (tintIndex == 255) {
                final TileEntity tile = (worldIn == null || pos == null) ? null : worldIn.func_175625_s(pos);
                if (tile != null && tile instanceof TileAlchemicalCauldron) {
                    return ((TileAlchemicalCauldron)tile).getLiquidColorClient();
                }
            }
            return 16777215;
        }, new Block[] { (Block)ModBlocks.alchemical_cauldron });
        Minecraft.func_71410_x().func_184125_al().func_186722_a((state, worldIn, pos, tintIndex) -> {
            if (tintIndex == 255) {
                final TileEntity tile = (worldIn == null || pos == null) ? null : worldIn.func_175625_s(pos);
                if (tile instanceof TileTotem) {
                    final IPlayableFaction f = ((TileTotem)tile).getControllingFaction();
                    if (f != null) {
                        return f.getColor();
                    }
                }
            }
            return 16777215;
        }, new Block[] { (Block)ModBlocks.totem_top });
    }
    
    private static void registerRenderer() {
        final InventoryRenderHelper renderHelper = new InventoryRenderHelper("vampirism");
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.castle_block), (IStringSerializable[])BlockCastleBlock.EnumType.values());
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.altar_pillar), (IStringSerializable[])BlockAltarPillar.EnumPillarType.values());
        renderHelper.registerRender(ModBlocks.altar_tip);
        renderHelper.registerRender((Block)ModBlocks.altar_infusion);
        renderHelper.registerRender(ModBlocks.cursed_earth);
        renderHelper.registerRender((Block)ModBlocks.blood_container);
        renderHelper.registerRender((Block)ModBlocks.altar_inspiration);
        renderHelper.registerRender(ModBlocks.fire_place);
        renderHelper.registerRender(ModBlocks.blood_potion_table);
        renderHelper.registerRender((Block)ModBlocks.sunscreen_beacon);
        renderHelper.registerRender((Block)ModBlocks.castle_stairs_dark);
        renderHelper.registerRender((Block)ModBlocks.castle_stairs_dark_stone);
        renderHelper.registerRender((Block)ModBlocks.castle_stairs_purple);
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.castle_slab), (IStringSerializable[])BlockCastleSlab.EnumType.values());
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.hunter_table), (IStringSerializable[])EnumFacing.field_176754_o);
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.hunter_table2), (IStringSerializable[])EnumFacing.field_176754_o);
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.vampirism_flower), (IStringSerializable[])VampirismFlower.EnumFlowerType.values());
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.church_altar), (IStringSerializable[])EnumFacing.field_176754_o);
        renderHelper.registerRender(Item.func_150898_a((Block)ModBlocks.weapon_table), "inventory");
        renderHelper.registerRender((Block)ModBlocks.alchemical_cauldron);
        renderHelper.registerRender((Block)ModBlocks.blood_pedestal);
        renderHelper.registerRenderAllMeta(Item.func_150898_a((Block)ModBlocks.blood_grinder), (IStringSerializable[])EnumFacing.field_176754_o);
        renderHelper.registerRender((Block)ModBlocks.blood_sieve);
        renderHelper.registerRender(ModBlocks.totem_base);
        renderHelper.registerRender((Block)ModBlocks.totem_top);
        for (final EnumFacing f : EnumFacing.field_176754_o) {
            for (final BlockGarlicBeacon.Type t : BlockGarlicBeacon.Type.values()) {
                ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)ModBlocks.garlic_beacon), f.func_176736_b() | t.getId() << 2, new ModelResourceLocation(new ResourceLocation("vampirism", "garlic_beacon"), "facing=" + f.func_176610_l() + ",type=" + t.func_176610_l()));
            }
        }
        ModelLoader.setCustomStateMapper((Block)ModBlocks.weapon_table, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation(new ResourceLocation("vampirism", "weapon_table"), "normal");
            }
        });
        ModelBakery.registerItemVariants(Item.func_150898_a((Block)ModBlocks.block_blood_fluid), new ResourceLocation[0]);
        ModelLoader.setCustomMeshDefinition(Item.func_150898_a((Block)ModBlocks.block_blood_fluid), stack -> new ModelResourceLocation(new ResourceLocation("vampirism", "fluids"), "blood"));
        ModelLoader.setCustomStateMapper((Block)ModBlocks.block_blood_fluid, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation(new ResourceLocation("vampirism", "fluids"), "blood");
            }
        });
        ModelLoader.setCustomStateMapper((Block)ModBlocks.block_impure_blood_fluid, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation(new ResourceLocation("vampirism", "fluids"), "impure_blood");
            }
        });
        ModelLoader.setCustomStateMapper((Block)ModBlocks.block_coffin, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation(new ResourceLocation("vampirism", "block_coffin"), "normal");
            }
        });
        ModelLoader.setCustomStateMapper((Block)ModBlocks.tent_main, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation((ResourceLocation)Block.field_149771_c.func_177774_c((Object)ModBlocks.tent), this.func_178131_a((Map)state.func_177228_b()));
            }
        });
        ModelLoader.setCustomStateMapper((Block)ModBlocks.alchemical_fire, (IStateMapper)new StateMapperBase() {
            protected ModelResourceLocation func_178132_a(final IBlockState state) {
                return new ModelResourceLocation(new ResourceLocation("vampirism", "alchemical_fire"), "normal");
            }
        });
    }
    
    private static void registerTileRenderer() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCoffin.class, (TileEntitySpecialRenderer)new CoffinTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileAltarInfusion.class, (TileEntitySpecialRenderer)new AltarInfusionTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePedestal.class, (TileEntitySpecialRenderer)new PedestalTESR());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileTotem.class, (TileEntitySpecialRenderer)new TotemTESR());
    }
}
