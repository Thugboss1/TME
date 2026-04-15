// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.util.EnumBlockRenderType;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.Item;
import vazkii.botania.common.Botania;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.item.EnumDyeColor;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.block.BlockModFlower;

public class BlockBuriedPetals extends BlockModFlower
{
    private static final AxisAlignedBB AABB;
    
    public BlockBuriedPetals() {
        super("buriedPetals");
        this.func_149715_a(0.25f);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.NONE;
    }
    
    @Nonnull
    @Override
    public AxisAlignedBB func_185496_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockBuriedPetals.AABB;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final EnumDyeColor color = (EnumDyeColor)state.func_177229_b((IProperty)BotaniaStateProps.COLOR);
        final int hex = color.func_193350_e();
        final int r = (hex & 0xFF0000) >> 16;
        final int g = (hex & 0xFF00) >> 8;
        final int b = hex & 0xFF;
        Botania.proxy.setSparkleFXNoClip(true);
        Botania.proxy.sparkleFX(pos.func_177958_n() + 0.3 + rand.nextFloat() * 0.5, pos.func_177956_o() + 0.1 + rand.nextFloat() * 0.1, pos.func_177952_p() + 0.3 + rand.nextFloat() * 0.5, r / 255.0f, g / 255.0f, b / 255.0f, rand.nextFloat(), 5);
        Botania.proxy.setSparkleFXNoClip(false);
    }
    
    @Override
    public boolean registerInCreative() {
        return false;
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return ModItems.petal;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public final void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { this.func_176494_l() }).func_178441_a());
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.1, 1.0);
    }
}
