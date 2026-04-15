// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockFaceShape;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.common.tile.TileVoidRechargePedestal;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.item.block.ItemBlockNoImpetusNodeNBT;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockVoidRechargePedestal extends BlockTABase implements IItemBlockProvider
{
    public BlockVoidRechargePedestal() {
        super(Material.field_151576_e);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return new ItemBlockNoImpetusNodeNBT(this) {
            public IRarity getForgeRarity(final ItemStack stack) {
                return TAMaterials.RARITY_ELDRITCH;
            }
        };
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null) {
                final IItemHandler inventory = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing);
                if (inventory != null) {
                    boolean didSomething = false;
                    final ItemStack old = inventory.extractItem(0, 1, false);
                    if (hand != null && player != null && inventory.isItemValid(0, player.func_184586_b(hand))) {
                        final ItemStack copy = player.func_184586_b(hand).func_77946_l();
                        copy.func_190920_e(1);
                        inventory.insertItem(0, copy, false);
                        player.func_184586_b(hand).func_190918_g(1);
                        didSomething = true;
                    }
                    if (!old.func_190926_b()) {
                        if (hand != null && player.func_184586_b(hand).func_190926_b()) {
                            player.func_184611_a(hand, old);
                        }
                        else if (!player.field_71071_by.func_70441_a(old)) {
                            world.func_72838_d(old.func_77973_b().createEntity(world, (Entity)player, old));
                        }
                        didSomething = true;
                    }
                    return didSomething;
                }
            }
        }
        else if (world.field_72995_K) {
            return true;
        }
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileVoidRechargePedestal();
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && !world.field_72995_K) {
            final IItemHandler inv = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            if (inv != null) {
                for (int i = 0; i < inv.getSlots(); ++i) {
                    final ItemStack stack = inv.getStackInSlot(i);
                    if (!stack.func_190926_b()) {
                        world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5 + world.field_73012_v.nextGaussian() / 2.0, pos.func_177956_o() + 0.5 + Math.abs(world.field_73012_v.nextGaussian() / 2.0), pos.func_177952_p() + 0.5 + world.field_73012_v.nextGaussian() / 2.0, stack));
                    }
                }
            }
        }
        if (tile instanceof IBreakCallback) {
            ((IBreakCallback)tile).onBlockBroken();
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_185481_k(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
