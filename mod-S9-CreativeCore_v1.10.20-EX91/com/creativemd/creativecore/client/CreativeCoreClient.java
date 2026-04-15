// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client;

import net.minecraft.util.BlockRenderLayer;
import com.creativemd.creativecore.client.rendering.model.CreativeBakedQuad;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IStringSerializable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.creativemd.creativecore.client.rendering.model.CreativeBakedModel;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import com.creativemd.creativecore.client.rendering.model.CreativeCustomModelLoader;
import com.creativemd.creativecore.CreativeCore;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class CreativeCoreClient
{
    public static Minecraft mc;
    public static ItemMeshDefinition mesh;
    public static IItemColor itemColor;
    public static IBlockColor blockColor;
    
    public static float getRenderPartialTicks() {
        if (CreativeCoreClient.mc.func_147113_T()) {
            return 1.0f;
        }
        return CreativeCoreClient.mc.func_184121_ak();
    }
    
    public static void doClientThings() {
        if (CreativeCore.config.useStencil && !CreativeCoreClient.mc.func_147110_a().isStencilEnabled()) {
            CreativeCoreClient.mc.func_147110_a().enableStencil();
        }
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new CreativeCustomModelLoader());
    }
    
    public static void doClientThingsLate() {
        CreativeBakedModel.lateInit();
    }
    
    public static void registerBlockItem(final Block toRegister) {
        final Item item = Item.func_150898_a(toRegister);
        ModelLoader.setCustomMeshDefinition(item, CreativeCoreClient.mesh);
    }
    
    public static void registerItemRenderer(final Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
    
    public static void registerBlockModels(final Block block, final String modID, final String prefix, final Enum<? extends IStringSerializable>[] enumtype) {
        final ResourceLocation[] locations = new ResourceLocation[enumtype.length];
        final Item item = Item.func_150898_a(block);
        for (int i = 0; i < enumtype.length; ++i) {
            final ResourceLocation location = new ResourceLocation(modID + ":" + prefix + ((IStringSerializable)enumtype[i]).func_176610_l());
            locations[i] = location;
            ModelLoader.setCustomModelResourceLocation(item, i, new ModelResourceLocation(location, "inventory"));
        }
        ModelBakery.registerItemVariants(item, locations);
    }
    
    public static void registerItemColorHandler(final Item item) {
        CreativeCoreClient.mc.getItemColors().func_186730_a(CreativeCoreClient.itemColor, new Item[] { item });
    }
    
    public static void registerBlockColorHandler(final Block block) {
        CreativeCoreClient.mc.getItemColors().func_186731_a(CreativeCoreClient.itemColor, new Block[] { block });
    }
    
    static {
        CreativeCoreClient.mc = Minecraft.func_71410_x();
        CreativeCoreClient.mesh = (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                return new ModelResourceLocation(stack.func_77973_b().getRegistryName(), "inventory");
            }
        };
        CreativeCoreClient.itemColor = (IItemColor)new IItemColor() {
            public int func_186726_a(final ItemStack stack, final int tintIndex) {
                return tintIndex;
            }
        };
        CreativeCoreClient.blockColor = (IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final int tintIndex) {
                final CreativeBakedQuad quad = CreativeBakedQuad.lastRenderedQuad.get();
                if (quad != null && quad.cube != null && quad.cube.block != null && quad.cube.block.func_180664_k() == BlockRenderLayer.CUTOUT_MIPPED) {
                    final IBlockState newState = quad.cube.getBlockState(quad.cube.block);
                    return CreativeCoreClient.mc.func_184125_al().func_186724_a(newState, worldIn, pos, tintIndex);
                }
                return tintIndex;
            }
        };
    }
}
