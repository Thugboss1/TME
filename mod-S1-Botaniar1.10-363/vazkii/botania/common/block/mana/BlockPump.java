// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.block.tile.mana.TilePump;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.common.property.Properties;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockPump extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB X_AABB;
    private static final AxisAlignedBB Z_AABB;
    
    public BlockPump() {
        super(Material.field_151576_e, "pump");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)Properties.StaticProperty, (Comparable)true).func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.SOUTH));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.CARDINALS, (IProperty)Properties.StaticProperty }, new IUnlistedProperty[] { Properties.AnimationProperty });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)).func_176745_a();
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177226_a((IProperty)Properties.StaticProperty, (Comparable)true);
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta < 2 || meta > 5) {
            meta = 2;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)placer.func_174811_aO().func_176734_d()), 2);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)).func_176740_k() == EnumFacing.Axis.X) {
            return BlockPump.X_AABB;
        }
        return BlockPump.Z_AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return ((TilePump)world.func_175625_s(pos)).comparator;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.poolCart;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TilePump();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerInventoryVariant(this);
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        X_AABB = new AxisAlignedBB(0.0, 0.0, 0.25, 1.0, 0.5, 0.75);
        Z_AABB = new AxisAlignedBB(0.25, 0.0, 0.0, 0.75, 0.5, 1.0);
    }
}
