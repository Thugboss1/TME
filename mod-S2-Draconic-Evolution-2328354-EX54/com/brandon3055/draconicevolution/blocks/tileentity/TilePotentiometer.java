// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.Potentiometer;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import com.brandon3055.brandonscore.lib.IActivatableTile;
import com.brandon3055.brandonscore.lib.IRedstoneEmitter;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TilePotentiometer extends TileBCBase implements IRedstoneEmitter, IActivatableTile
{
    public final ManagedByte ROTATION;
    public final ManagedByte POWER;
    
    public TilePotentiometer() {
        this.ROTATION = (ManagedByte)this.register("ROTATION", (IManagedData)new ManagedByte(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.POWER = (ManagedByte)this.register("POWER", (IManagedData)new ManagedByte(0)).saveToTile().saveToItem().syncViaTile().finish();
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    public EnumFacing getRotation() {
        return EnumFacing.func_82600_a((int)this.ROTATION.value);
    }
    
    public void setRotation(final EnumFacing rotation) {
        this.ROTATION.value = (byte)rotation.func_176745_a();
        super.update();
    }
    
    public int getWeakPower(final IBlockState blockState, final EnumFacing side) {
        return this.POWER.value;
    }
    
    public int getStrongPower(final IBlockState blockState, final EnumFacing side) {
        return this.POWER.value;
    }
    
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            final ManagedByte power = this.POWER;
            --power.value;
            if (this.POWER.value < 0) {
                this.POWER.value = 15;
            }
        }
        else {
            final ManagedByte power2 = this.POWER;
            ++power2.value;
            if (this.POWER.value > 15) {
                this.POWER.value = 0;
            }
        }
        if (this.field_145850_b.field_72995_K) {
            ChatHelper.indexedMsg((ICommandSender)player, this.POWER.toString());
        }
        else {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187839_fV, SoundCategory.BLOCKS, 0.3f, 0.5f + this.POWER.value / 20.0f);
        }
        this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        this.field_145850_b.func_175685_c(this.field_174879_c.func_177972_a(((EnumFacing)this.getState((Block)DEFeatures.potentiometer).func_177229_b((IProperty)Potentiometer.FACING)).func_176734_d()), this.func_145838_q(), true);
        super.update();
        return true;
    }
}
