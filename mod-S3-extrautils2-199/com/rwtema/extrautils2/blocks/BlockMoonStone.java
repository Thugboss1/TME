// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import java.util.ArrayList;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStone;
import com.rwtema.extrautils2.items.ItemIngredients;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Box;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.helpers.WorldHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import com.rwtema.extrautils2.backend.model.BoxMimic;
import com.rwtema.extrautils2.backend.model.Textures;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.model.BoxModel;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.backend.XUBlock;

public class BlockMoonStone extends XUBlock
{
    public static IBlockState mimicState;
    
    public BlockMoonStone() {
        super(Material.field_151576_e);
    }
    
    @Nonnull
    @Override
    public BoxModel getWorldModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        return this.getModel();
    }
    
    @Override
    public void registerTextures() {
        Textures.register("moon_stone_cutout");
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getRenderModel(final IBlockAccess world, final BlockPos pos, @Nullable final IBlockState state) {
        final BoxModel model = BoxModel.newStandardBlock(false);
        ((ArrayList<BoxMimic>)model).add(new BoxMimic(world, pos, BlockMoonStone.mimicState));
        final WorldClient theWorld = (world instanceof WorldClient) ? world : Minecraft.func_71410_x().field_71441_e;
        if (theWorld != null && WorldHelper.isFullMoon((World)theWorld)) {
            final Box box = model.addBox(-9.765625E-4f, -9.765625E-4f, -9.765625E-4f, 1.0009766f, 1.0009766f, 1.0009766f).setTexture("moon_stone_cutout");
            box.layer = BlockRenderLayer.TRANSLUCENT;
            final int combinedLight = world.func_175626_b(pos, 0);
            int b = combinedLight >> 4 & 0xF;
            b *= (int)WorldHelper.getMoonBrightness((World)theWorld);
            final int alpha = 255 - 2 * b * 12;
            box.color = ColorHelper.makeAlphaWhite(alpha);
        }
        return model;
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public BoxModel getInventoryModel(@Nullable final ItemStack item) {
        final BoxModel boxes = BoxModel.newStandardBlock();
        boxes.sprite = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178122_a(BlockMoonStone.mimicState);
        return boxes;
    }
    
    @Override
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Blocks.field_150348_b.func_180660_a(BlockMoonStone.mimicState, rand, fortune);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return Blocks.field_150348_b.func_180651_a(BlockMoonStone.mimicState);
    }
    
    public int func_149745_a(final Random random) {
        return 1;
    }
    
    @Nonnull
    @Override
    public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
        final List<ItemStack> drops = Blocks.field_150348_b.getDrops(world, pos, BlockMoonStone.mimicState, fortune);
        if (world instanceof World) {
            final World world2 = (World)world;
            if (WorldHelper.isFullMoon(world2)) {
                drops.add(ItemIngredients.Type.MOON_STONE.newStack(1));
            }
        }
        return drops;
    }
    
    public BoxModel getModel() {
        return BoxModel.newStandardBlock();
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, @Nonnull final BlockRenderLayer layer) {
        return Blocks.field_150348_b.canRenderInLayer(BlockMoonStone.mimicState, layer) || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    static {
        BlockMoonStone.mimicState = Blocks.field_150348_b.func_176223_P().func_177226_a((IProperty)BlockStone.field_176247_a, (Comparable)BlockStone.EnumType.STONE);
    }
}
