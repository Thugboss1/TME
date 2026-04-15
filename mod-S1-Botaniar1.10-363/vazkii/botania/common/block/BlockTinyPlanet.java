// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.block.tile.TileTinyPlanet;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.mana.IManaCollisionGhost;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockTinyPlanet extends BlockMod implements ILexiconable, IManaCollisionGhost
{
    private static final AxisAlignedBB AABB;
    
    protected BlockTinyPlanet() {
        super(Material.field_151576_e, "tinyPlanetBlock");
        this.func_149711_c(20.0f);
        this.func_149752_b(100.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockTinyPlanet.AABB;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileTinyPlanet();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.tinyPlanet;
    }
    
    @Override
    public boolean isGhost(final IBlockState state, final World world, final BlockPos pos) {
        return true;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.1875, 0.1875, 0.1875, 0.8125, 0.8125, 0.8125);
    }
}
