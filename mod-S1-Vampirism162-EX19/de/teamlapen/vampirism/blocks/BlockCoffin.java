// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.IStringSerializable;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.block.state.BlockStateContainer;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.init.Biomes;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.item.ItemDye;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.material.EnumPushReaction;
import java.util.Random;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import de.teamlapen.vampirism.tileentity.TileCoffin;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;

public class BlockCoffin extends VampirismBlockContainer
{
    public static final String name = "block_coffin";
    public static final Material material;
    public static final PropertyEnum<EnumPartType> PART;
    public static final PropertyBool OCCUPIED;
    private static final String TAG = "BlockCoffin";
    
    public static boolean isOccupied(final IBlockAccess world, final BlockPos pos) {
        final IBlockState iBlockState = world.func_180495_p(pos);
        return iBlockState.func_177230_c() instanceof BlockCoffin && (boolean)iBlockState.func_177229_b((IProperty)BlockCoffin.OCCUPIED);
    }
    
    public static void setCoffinOccupied(final World world, final BlockPos pos, final boolean value) {
        final IBlockState state = world.func_180495_p(pos);
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)value), 4);
    }
    
    public static boolean isHead(final IBlockAccess world, final BlockPos pos) {
        final IBlockState iBlockState = world.func_180495_p(pos);
        return iBlockState.func_177230_c() instanceof BlockCoffin && iBlockState.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.HEAD;
    }
    
    public BlockCoffin() {
        super("block_coffin", BlockCoffin.material);
        this.func_149647_a((CreativeTabs)null);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)Boolean.TRUE).func_177226_a((IProperty)BlockCoffin.PART, (Comparable)EnumPartType.FOOT));
        this.setHasFacing();
        this.func_149711_c(0.2f);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileCoffin();
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        if (state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.FOOT) {
            super.func_180653_a(worldIn, pos, state, chance, 0);
        }
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        if (state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.FOOT) {
            final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177972_a((EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING)));
            if (iblockstate.func_177230_c() == this) {
                state = state.func_177226_a((IProperty)BlockCoffin.OCCUPIED, iblockstate.func_177229_b((IProperty)BlockCoffin.OCCUPIED));
            }
        }
        return state;
    }
    
    @Nonnull
    public EnumFacing getBedDirection(@Nonnull final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return (EnumFacing)this.func_176221_a(state, world, pos).func_177229_b((IProperty)BlockCoffin.FACING);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public ItemStack func_185473_a(final World worldIn, final BlockPos pos, @Nonnull final IBlockState state) {
        return new ItemStack((Item)ModItems.item_coffin);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return (state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.HEAD) ? null : ModItems.item_coffin;
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        i |= ((EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING)).func_176736_b();
        if (state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.HEAD) {
            i |= 0x8;
            if (state.func_177229_b((IProperty)BlockCoffin.OCCUPIED)) {
                i |= 0x4;
            }
        }
        return i;
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final EnumFacing enumfacing = EnumFacing.func_176731_b(meta);
        return ((meta & 0x8) > 0) ? this.func_176223_P().func_177226_a((IProperty)BlockCoffin.PART, (Comparable)EnumPartType.HEAD).func_177226_a((IProperty)BlockCoffin.FACING, (Comparable)enumfacing).func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)((meta & 0x4) > 0)) : this.func_176223_P().func_177226_a((IProperty)BlockCoffin.PART, (Comparable)EnumPartType.FOOT).func_177226_a((IProperty)BlockCoffin.FACING, (Comparable)enumfacing);
    }
    
    public boolean isBed(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity player) {
        return true;
    }
    
    public boolean isBedFoot(final IBlockAccess world, @Nonnull final BlockPos pos) {
        return this.func_176221_a(world.func_180495_p(pos), world, pos).func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.FOOT;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING);
        if (state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.HEAD) {
            if (worldIn.func_180495_p(pos.func_177972_a(enumfacing.func_176734_d())).func_177230_c() != this) {
                worldIn.func_175698_g(pos);
            }
        }
        else if (worldIn.func_180495_p(pos.func_177972_a(enumfacing)).func_177230_c() != this) {
            worldIn.func_175698_g(pos);
            if (!worldIn.field_72995_K) {
                this.func_176226_b(worldIn, pos, state, 0);
            }
        }
    }
    
    public boolean func_180639_a(final World worldIn, BlockPos pos, IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (!heldItem.func_190926_b() && heldItem.func_77973_b() instanceof ItemDye) {
            final TileCoffin tile = (TileCoffin)worldIn.func_175625_s(pos);
            final TileEntity other = (state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.HEAD) ? worldIn.func_175625_s(pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING)).func_176734_d())) : worldIn.func_175625_s(pos.func_177972_a((EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING)));
            if (!(other instanceof TileCoffin)) {
                return true;
            }
            tile.changeColor(heldItem.func_77960_j());
            ((TileCoffin)other).changeColor(heldItem.func_77960_j());
            if (!playerIn.field_71075_bZ.field_75098_d) {
                heldItem.func_190918_g(1);
            }
            return true;
        }
        else {
            if (state.func_177229_b((IProperty)BlockCoffin.PART) != EnumPartType.HEAD) {
                pos = pos.func_177972_a((EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING));
                state = worldIn.func_180495_p(pos);
                if (state.func_177230_c() != this) {
                    return true;
                }
            }
            if (VampirePlayer.get(playerIn).getLevel() == 0) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.coffin.cant_use", new Object[0]));
                return true;
            }
            if (!worldIn.field_73011_w.func_76567_e() || worldIn.func_180494_b(pos) == Biomes.field_76778_j) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.coffin.wrong_dimension", new Object[0]));
                return true;
            }
            if (state.func_177229_b((IProperty)BlockCoffin.OCCUPIED)) {
                final EntityPlayer entityplayer = this.getPlayerInCoffin(worldIn, pos);
                if (entityplayer != null) {
                    playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.coffin.occupied", new Object[0]));
                    return true;
                }
                state = state.func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)Boolean.FALSE);
                worldIn.func_180501_a(pos, state, 2);
            }
            final IVampirePlayer vampire = VReference.VAMPIRE_FACTION.getPlayerCapability(playerIn);
            final EntityPlayer.SleepResult entityplayer$enumstatus = vampire.trySleep(pos);
            if (entityplayer$enumstatus == EntityPlayer.SleepResult.OK) {
                state = state.func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)Boolean.TRUE);
                worldIn.func_180501_a(pos, state, 2);
                return true;
            }
            if (entityplayer$enumstatus == EntityPlayer.SleepResult.NOT_POSSIBLE_NOW) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.coffin.no_sleep", new Object[0]));
            }
            else if (entityplayer$enumstatus == EntityPlayer.SleepResult.NOT_SAFE) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("tile.bed.notSafe", new Object[0]));
            }
            return true;
        }
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d && state.func_177229_b((IProperty)BlockCoffin.PART) == EnumPartType.HEAD) {
            final BlockPos blockpos = pos.func_177972_a(((EnumFacing)state.func_177229_b((IProperty)BlockCoffin.FACING)).func_176734_d());
            if (worldIn.func_180495_p(blockpos).func_177230_c() == this) {
                worldIn.func_175698_g(blockpos);
            }
        }
    }
    
    public void setBedOccupied(final IBlockAccess world, final BlockPos pos, final EntityPlayer player, final boolean occupied) {
        if (world instanceof World) {
            IBlockState state = world.func_180495_p(pos);
            state = state.func_177230_c().func_176221_a(state, world, pos);
            state = state.func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)occupied);
            ((World)world).func_180501_a(pos, state, 2);
        }
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCoffin.FACING, (IProperty)BlockCoffin.PART, (IProperty)BlockCoffin.OCCUPIED });
    }
    
    @Nullable
    private EntityPlayer getPlayerInCoffin(final World worldIn, final BlockPos pos) {
        for (final EntityPlayer entityplayer : worldIn.field_73010_i) {
            if (VampirePlayer.get(entityplayer).isPlayerSleeping() && entityplayer.field_71081_bT.equals((Object)pos)) {
                return entityplayer;
            }
        }
        return null;
    }
    
    static {
        material = Material.field_151575_d;
        PART = PropertyEnum.func_177709_a("part", (Class)EnumPartType.class);
        OCCUPIED = PropertyBool.func_177716_a("occupied");
    }
    
    public enum EnumPartType implements IStringSerializable
    {
        HEAD("head"), 
        FOOT("foot");
        
        private final String name;
        
        private EnumPartType(final String name) {
            this.name = name;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
    }
}
