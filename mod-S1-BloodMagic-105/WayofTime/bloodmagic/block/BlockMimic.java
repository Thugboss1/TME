// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import WayofTime.bloodmagic.item.block.ItemBlockMimic;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.altar.ComponentType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.tile.TileMimic;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.altar.IAltarComponent;
import WayofTime.bloodmagic.block.enums.EnumMimic;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockMimic extends BlockEnum<EnumMimic> implements IAltarComponent
{
    public static final int sentientMimicMeta = 4;
    
    public BlockMimic() {
        super(Material.field_151576_e, EnumMimic.class);
        this.func_149663_c("bloodmagic.mimic.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149713_g(15);
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        switch (this.func_176201_c(state)) {
            case 1:
            case 2:
            case 3:
            case 4: {
                final TileMimic tileMimic = (TileMimic)world.func_175625_s(pos);
                if (tileMimic == null || tileMimic.func_70301_a(0).func_190926_b()) {
                    return BlockMimic.field_185505_j;
                }
                final Block mimicBlock = Block.func_149634_a(tileMimic.func_70301_a(0).func_77973_b());
                if (mimicBlock == Blocks.field_150350_a) {
                    return BlockMimic.field_185505_j;
                }
                final IBlockState mimicState = tileMimic.getReplacedState();
                if (mimicBlock != this) {
                    return mimicState.func_185890_d(world, pos);
                }
                break;
            }
        }
        return BlockMimic.field_185506_k;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB func_180640_a(final IBlockState state, final World world, final BlockPos pos) {
        final TileMimic tileMimic = (TileMimic)world.func_175625_s(pos);
        if (tileMimic != null && !tileMimic.func_70301_a(0).func_190926_b()) {
            final Block mimicBlock = Block.func_149634_a(tileMimic.func_70301_a(0).func_77973_b());
            if (mimicBlock == Blocks.field_150350_a) {
                return BlockMimic.field_185505_j;
            }
            final IBlockState mimicState = tileMimic.getReplacedState();
            if (mimicBlock != this) {
                return mimicState.func_185918_c(world, pos);
            }
        }
        return BlockMimic.field_185505_j;
    }
    
    public int func_149717_k(final IBlockState state) {
        switch (this.func_176201_c(state)) {
            case 2:
            case 4: {
                return 0;
            }
            default: {
                return this.field_149786_r;
            }
        }
    }
    
    public int func_149750_m(final IBlockState state) {
        switch (this.func_176201_c(state)) {
            case 3: {
                return 15;
            }
            default: {
                return this.field_149784_t;
            }
        }
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        if (state.func_177230_c() == this) {
            return super.func_176201_c(state);
        }
        return state.func_177230_c().func_176201_c(state);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileMimic mimic = (TileMimic)world.func_175625_s(pos);
        return mimic != null && mimic.onBlockActivated(world, pos, state, player, hand, player.func_184586_b(hand), side);
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileMimic) {
            final TileMimic mimic = (TileMimic)tile;
            final ItemStack stack = mimic.func_70301_a(0);
            if (stack.func_77973_b() instanceof ItemBlock) {
                final Block block = ((ItemBlock)stack.func_77973_b()).func_179223_d();
                final IBlockState mimicState = mimic.getReplacedState();
                if (block != this) {
                    if (block.func_149645_b(mimicState) == EnumBlockRenderType.ENTITYBLOCK_ANIMATED) {
                        return RegistrarBloodMagicBlocks.BLOOD_LIGHT.func_176223_P();
                    }
                    return block.func_176221_a(mimicState, world, pos);
                }
            }
        }
        return state;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED || layer == BlockRenderLayer.CUTOUT;
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileEntity tile = world.func_175625_s(blockPos);
        if (tile instanceof TileMimic) {
            final TileMimic TileMimic = (TileMimic)world.func_175625_s(blockPos);
            if (TileMimic != null) {
                TileMimic.dropItems();
            }
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileMimic();
    }
    
    @Nullable
    @Override
    public ComponentType getType(final World world, final IBlockState state, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileMimic) {
            final TileMimic mimic = (TileMimic)tile;
            final ItemStack stack = mimic.func_70301_a(0);
            if (stack.func_77973_b() instanceof ItemBlock) {
                final Block block = ((ItemBlock)stack.func_77973_b()).func_179223_d();
                if (block instanceof IAltarComponent) {
                    return ((IAltarComponent)block).getType(world, mimic.getReplacedState(), pos);
                }
                for (final ComponentType altarComponent : ComponentType.values()) {
                    if (block == Utils.getBlockForComponent(altarComponent)) {
                        return altarComponent;
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    public ItemBlock getItem() {
        return new ItemBlockMimic(this);
    }
}
