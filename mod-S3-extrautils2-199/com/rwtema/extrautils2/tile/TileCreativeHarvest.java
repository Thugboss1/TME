// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import java.util.Optional;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.compatibility.BlockCompat;
import com.rwtema.extrautils2.blocks.BlockCreativeHarvest;
import net.minecraft.item.ItemBlock;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.block.Block;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.tile.tesr.ITESREnchantment;

public class TileCreativeHarvest extends XUTile implements ITESREnchantment<TileCreativeHarvest>
{
    public final NBTSerializable.NBTBlockState mimicState;
    public final NBTSerializable.NBTBoolean pickupable;
    
    public TileCreativeHarvest() {
        this.mimicState = this.registerNBT("state", new NBTSerializable.NBTBlockState());
        this.pickupable = this.registerNBT("pickupable", new NBTSerializable.NBTBoolean(false));
    }
    
    @Nullable
    @Override
    public NBTTagCompound getSaveInfo() {
        final IBlockState value = this.mimicState.value;
        if (value == null) {
            return null;
        }
        final NBTTagCompound nbtTagCompound = new NBTTagCompound();
        nbtTagCompound.func_74782_a("creative_block", (NBTBase)this.mimicState.serializeNBT());
        final ItemStack stack = value.func_177230_c().func_185473_a(this.field_145850_b, this.field_174879_c, value);
        nbtTagCompound.func_74782_a("display_stack", (NBTBase)stack.serializeNBT());
        return nbtTagCompound;
    }
    
    @Override
    public void loadSaveInfo(@Nonnull final NBTTagCompound tag) {
        if (tag.func_150297_b("creative_block", 10)) {
            this.mimicState.deserializeNBT(tag.func_74775_l("creative_block"));
            if (this.mimicState.value == null) {
                this.mimicState.value = Blocks.field_150348_b.func_176223_P();
            }
            this.pickupable.value = true;
        }
        super.loadSaveInfo(tag);
    }
    
    @Override
    public boolean shouldShowEnchantment() {
        return this.mimicState.value != null;
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this.mimicState.value != null || !playerIn.field_71075_bZ.field_75098_d) {
            if (playerIn.func_70093_af()) {
                if (worldIn.field_72995_K) {
                    return true;
                }
                if (!playerIn.field_71075_bZ.field_75098_d && !this.pickupable.value) {
                    return true;
                }
                final Optional<ItemStack> pickBlock = this.getPickBlock(playerIn, null);
                if (!pickBlock.isPresent()) {
                    return true;
                }
                Block.func_180635_a(worldIn, pos, (ItemStack)pickBlock.get());
                worldIn.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)this.getBlockState()));
                worldIn.func_175656_a(pos, Blocks.field_150350_a.func_176223_P());
            }
            return false;
        }
        if (worldIn.field_72995_K) {
            return true;
        }
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (StackHelper.isNonNull(stack) && stack.func_77973_b() instanceof ItemBlock) {
            final ItemBlock itemblock = (ItemBlock)stack.func_77973_b();
            if (!(itemblock.func_179223_d() instanceof BlockCreativeHarvest)) {
                this.mimicState.value = BlockCompat.invokeGetStateForPlacement(itemblock.func_179223_d(), worldIn, pos, side, hitX, hitY, hitZ, itemblock.func_77647_b(stack.func_77960_j()), (EntityLivingBase)playerIn, EnumHand.MAIN_HAND, stack);
                this.func_70296_d();
                this.markForUpdate();
            }
        }
        return true;
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        if (this.mimicState.value == null) {
            packet.writeInt(-1);
        }
        else {
            final Block block = this.mimicState.value.func_177230_c();
            packet.writeInt(Block.func_149682_b(block));
            packet.writeByte(block.func_176201_c(this.mimicState.value));
        }
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final int i = packet.readInt();
        this.mimicState.value = null;
        if (i >= 0) {
            final int meta = packet.readUnsignedByte();
            final Block blockById = Block.func_149729_e(i);
            if (blockById != Blocks.field_150350_a) {
                final IBlockState stateFromMeta = blockById.func_176203_a(meta);
                if (this.mimicState.value != stateFromMeta) {
                    this.mimicState.value = stateFromMeta;
                    this.markForUpdate();
                }
            }
        }
    }
}
