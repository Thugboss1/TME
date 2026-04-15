// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import com.rwtema.extrautils2.blocks.BlockSynergy;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;

public class TileSynergyUnit extends TilePower implements IWorldPowerMultiplier
{
    public final NBTSerializable.NBTEnum<BlockSynergy.SynergyType> synergy_type;
    
    public TileSynergyUnit() {
        this.synergy_type = this.registerNBT("synergy", new NBTSerializable.NBTEnum<BlockSynergy.SynergyType>(BlockSynergy.SynergyType.BLANK));
    }
    
    @Override
    public float getPower() {
        return -1.0f;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    @Override
    public float multiplier(@Nullable final World world) {
        return 1.0f;
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return this;
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeByte(this.synergy_type.value.ordinal());
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.synergy_type.value = BlockSynergy.SynergyType.values()[packet.readUnsignedByte()];
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
    }
}
