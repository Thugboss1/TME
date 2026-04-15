// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import mekanism.common.util.SecurityUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.security.ISecurityTile;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityPersonalChest extends TileEntityContainerBlock implements ISecurityTile
{
    public static int[] INV;
    public float lidAngle;
    public float prevLidAngle;
    public TileComponentSecurity securityComponent;
    
    public TileEntityPersonalChest() {
        super("PersonalChest");
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(54, (Object)ItemStack.field_190927_a);
        this.securityComponent = new TileComponentSecurity(this);
    }
    
    @Override
    public void onUpdate() {
        this.prevLidAngle = this.lidAngle;
        final float increment = 0.1f;
        if (this.playersUsing.size() > 0 && this.lidAngle == 0.0f) {
            this.field_145850_b.func_184148_a((EntityPlayer)null, (double)(this.func_174877_v().func_177958_n() + 0.5f), this.func_174877_v().func_177956_o() + 0.5, (double)(this.func_174877_v().func_177952_p() + 0.5f), SoundEvents.field_187657_V, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
        if ((this.playersUsing.size() == 0 && this.lidAngle > 0.0f) || (this.playersUsing.size() > 0 && this.lidAngle < 1.0f)) {
            final float angle = this.lidAngle;
            if (this.playersUsing.size() > 0) {
                this.lidAngle += increment;
            }
            else {
                this.lidAngle -= increment;
            }
            if (this.lidAngle > 1.0f) {
                this.lidAngle = 1.0f;
            }
            final float split = 0.5f;
            if (this.lidAngle < split && angle >= split) {
                this.field_145850_b.func_184148_a((EntityPlayer)null, this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.5, this.func_174877_v().func_177952_p() + 0.5, SoundEvents.field_187651_T, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
            }
            if (this.lidAngle < 0.0f) {
                this.lidAngle = 0.0f;
            }
        }
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return true;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == EnumFacing.DOWN || SecurityUtils.getSecurity(this, Side.SERVER) != SecurityMode.PUBLIC) {
            return InventoryUtils.EMPTY;
        }
        if (TileEntityPersonalChest.INV == null) {
            TileEntityPersonalChest.INV = new int[54];
            for (int i = 0; i < TileEntityPersonalChest.INV.length; ++i) {
                TileEntityPersonalChest.INV[i] = i;
            }
        }
        return TileEntityPersonalChest.INV;
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side == EnumFacing.DOWN;
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
}
