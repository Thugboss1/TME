// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.blocks.tiles.TileBlockAnvil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcs;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;

public class BlockCarpentryBench extends BlockInterface
{
    public static final PropertyInteger ROTATION;
    
    public BlockCarpentryBench() {
        super(Material.field_151575_d);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    public boolean func_180639_a(final World par1World, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!par1World.field_72995_K) {
            player.openGui((Object)CustomNpcs.instance, EnumGuiType.PlayerAnvil.ordinal(), par1World, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockCarpentryBench.ROTATION);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCarpentryBench.ROTATION, (Comparable)(meta % 4));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCarpentryBench.ROTATION });
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        final int var6 = MathHelper.func_76128_c(entity.field_70177_z / 90.0f + 0.5) & 0x3;
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockCarpentryBench.ROTATION, (Comparable)var6), 2);
    }
    
    public TileEntity func_149915_a(final World var1, final int var2) {
        return new TileBlockAnvil();
    }
    
    static {
        ROTATION = PropertyInteger.func_177719_a("rotation", 0, 3);
    }
}
