// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import javax.annotation.Nullable;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.network.SpecialChat;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import com.rwtema.extrautils2.power.Freq;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import com.mojang.authlib.GameProfile;
import com.rwtema.extrautils2.backend.IMetaProperty;
import com.rwtema.extrautils2.power.IPower;

public abstract class TilePower extends XUTile implements IPower
{
    public static final String NBT_FREQUENCY = "Frequency";
    public static final String NBT_OWNER = "Owner";
    public static final String NBT_ACTIVE = "Active";
    public static final int FREQUENCY_CREATIVE = 1337;
    public static final IMetaProperty<Boolean> ENABLED_STATE;
    public int frequency;
    public boolean active;
    protected GameProfile owner;
    
    @Override
    public World world() {
        return this.func_145831_w();
    }
    
    @Override
    public int frequency() {
        return this.frequency;
    }
    
    @Override
    public void powerChanged(final boolean powered) {
        if (this.active != powered) {
            this.active = powered;
            this.func_70296_d();
            this.onPowerChanged();
        }
    }
    
    public abstract void onPowerChanged();
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74768_a("Frequency", this.frequency);
        compound.func_74757_a("Active", this.active);
        if (this.owner != null) {
            compound.func_74782_a("Owner", (NBTBase)NBTHelper.proifleToNBT(this.owner));
        }
        return compound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.frequency = compound.func_74762_e("Frequency");
        this.active = compound.func_74767_n("Active");
        this.owner = NBTHelper.profileFromNBT(compound.func_74775_l("Owner"));
    }
    
    @OverridingMethodsMustInvokeSuper
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
        if (!this.field_145850_b.field_72995_K && placer instanceof EntityPlayerMP) {
            this.frequency = Freq.getBasePlayerFreq((EntityPlayerMP)placer);
        }
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return IWorldPowerMultiplier.CONSTANT;
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K) {
            PowerManager.instance.removePowerHandler(this);
        }
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        if (!this.field_145850_b.field_72995_K) {
            PowerManager.instance.removePowerHandler(this);
        }
    }
    
    public void onLoad() {
        if (!this.field_145850_b.field_72995_K) {
            PowerManager.instance.addPowerHandler(this);
        }
    }
    
    public boolean isValidPlayer(final EntityPlayer playerIn) {
        return PowerManager.canUse(playerIn, this);
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        packet.writeBoolean(this.active);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        this.active = packet.readBoolean();
    }
    
    @Nonnull
    @Override
    public String getName() {
        return this.getBlockState().getUnlocalizedName();
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this.handleFluids(worldIn, playerIn, hand, heldItem, side)) {
            return true;
        }
        if (this instanceof IDynamicHandler) {
            if (!worldIn.field_72995_K) {
                if (PowerManager.canUse(playerIn, this)) {
                    this.openGUI(playerIn);
                }
                else {
                    SpecialChat.sendChat(playerIn, (ITextComponent)Lang.chat("Access Denied. Use command /%s to try to ally with the owner.", "xu_powersharing"));
                }
            }
            return true;
        }
        return false;
    }
    
    @Nullable
    @Override
    public BlockPos getLocation() {
        return this.func_174877_v();
    }
    
    static {
        ENABLED_STATE = new IMetaProperty.WrapTile<Boolean, TilePower>(TilePower.class, (IProperty)PropertyBool.func_177716_a("active")) {
            @Override
            public Boolean getValue(final TilePower tile) {
                return tile.active;
            }
        };
    }
}
