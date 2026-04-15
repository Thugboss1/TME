// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.Item;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.power.ClientPower;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.power.player.PlayerPower;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.power.player.IPlayerPowerCreator;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemChickenRing extends XUItemFlatMetadata implements IPlayerPowerCreator
{
    public ItemChickenRing() {
        super(new String[] { "chickenring", "flyingsquidring" });
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return ItemStackHelper.getBaubleProvider("RING");
    }
    
    @Override
    public boolean shouldOverride(final PlayerPower playerPower, final EntityPlayer player, final ItemStack stack, final boolean isSelected) {
        return playerPower instanceof PlayerPowerChicken && stack.func_77960_j() == 1;
    }
    
    @Override
    public PlayerPower createPower(final EntityPlayer player, final ItemStack params) {
        final int metadata = params.func_77960_j();
        if (metadata == 1) {
            return new PlayerPowerSquid(player, params);
        }
        return new PlayerPowerChicken(player, params);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        super.addInformation(stack, playerIn, tooltip, advanced);
        if (stack.func_77960_j() == 1) {
            tooltip.add(Lang.translate("Jet propulsion at your fingertips!"));
        }
        else {
            tooltip.add(Lang.translate("Flight of the majestic beast!"));
        }
        tooltip.add(Lang.translateArgs("Uses %s GP", (stack.func_77960_j() == 1) ? 16 : 1));
        tooltip.add(ClientPower.powerStatusString());
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77960_j() == 1) {
            return super.func_77667_c(stack) + ".squid";
        }
        return super.func_77667_c(stack);
    }
    
    public static class PlayerPowerSquid extends PlayerPowerFlightBase
    {
        public static final int POWER = 16;
        boolean hasHadBreakTime;
        
        public PlayerPowerSquid(final EntityPlayer player, @Nonnull final ItemStack stack) {
            super(player, stack);
            this.hasHadBreakTime = false;
        }
        
        @Override
        public int getMaxFlightTime() {
            return 200;
        }
        
        @Override
        public float power(final EntityPlayer playerMP) {
            return 16.0f;
        }
        
        @Override
        public void tickClient() {
            final EntityPlayer player = this.getPlayer();
            if (ClientPower.getClient((Item)XU2Entries.angelRing.value) != null) {
                this.tickFlight = 0;
                return;
            }
            final boolean isJumping = Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151470_d();
            if (ClientPower.isPowered()) {
                final boolean onGround = player.field_70122_E;
                if (onGround && !isJumping) {
                    this.hasHadBreakTime = false;
                }
                if (!onGround && !isJumping) {
                    this.hasHadBreakTime = true;
                }
                if (!onGround && isJumping && this.tickFlight < this.getMaxFlightTime()) {
                    ++this.tickFlight;
                    player.field_70181_x = player.field_70181_x * 0.9 + 0.1;
                    NetworkHandler.sendPacketToServer(new PacketFlightData(player));
                }
                if (!isJumping && this.tickFlight > 0) {
                    --this.tickFlight;
                }
            }
        }
        
        @Override
        public void tick() {
            --this.tickFlight;
        }
        
        @Override
        public boolean isValid(final double y, final double motion_y) {
            return this.tickFlight >= this.getMaxFlightTime() + 20;
        }
    }
    
    public static class PlayerPowerChicken extends PlayerPowerFlightBase
    {
        public static final int POWER = 1;
        boolean hasHadBreakTime;
        
        public PlayerPowerChicken(@Nonnull final EntityPlayer player, @Nonnull final ItemStack stack) {
            super(player, stack);
            this.hasHadBreakTime = false;
        }
        
        @Override
        public int getMaxFlightTime() {
            return 100;
        }
        
        @Override
        public boolean isValid(final double y, final double motion_y) {
            return this.tickFlight >= this.getMaxFlightTime() + 20 && motion_y < 0.0;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void tickClient() {
            final EntityPlayer player = this.getPlayer();
            if (ClientPower.getClient((Item)XU2Entries.angelRing.value) != null) {
                this.tickFlight = 0;
                return;
            }
            final boolean isJumping = Minecraft.func_71410_x().field_71474_y.field_74314_A.func_151470_d();
            if (!player.field_70122_E) {
                if (!isJumping) {
                    this.hasHadBreakTime = true;
                }
                if (!this.hasHadBreakTime && this.tickFlight > 0) {
                    this.tickFlight = MathHelper.func_76125_a(this.tickFlight - 4, 0, this.getMaxFlightTime());
                }
                if (ClientPower.isPowered() && isJumping && this.hasHadBreakTime && player.field_70181_x < 0.0 && this.tickFlight < this.getMaxFlightTime()) {
                    ++this.tickFlight;
                    player.field_70181_x = Math.min(player.field_70181_x + 0.1, player.field_70181_x * 0.5);
                    player.field_70143_R = 0.0f;
                    NetworkHandler.sendPacketToServer(new PacketFlightData(player));
                }
            }
            else if (!isJumping) {
                if (this.tickFlight > 0) {
                    this.tickFlight = MathHelper.func_76125_a(this.tickFlight - 4, 0, this.getMaxFlightTime());
                }
                this.hasHadBreakTime = false;
            }
        }
        
        @Override
        public void tick() {
            if (this.getPlayer().field_70122_E && this.tickFlight > 0) {
                this.tickFlight = MathHelper.func_76125_a(this.tickFlight - 4, 0, this.getMaxFlightTime());
            }
            ItemAngelRing.updateWingsDisplay(this.getPlayer().func_146103_bH().getName(), 6, false);
        }
        
        @Override
        public float power(final EntityPlayer playerMP) {
            return 1.0f;
        }
        
        @Override
        public void onAdd() {
            ItemAngelRing.updateWingsDisplay(this.getPlayer().func_146103_bH().getName(), 6, false);
        }
        
        @Override
        public void onRemove() {
            ItemAngelRing.updateWingsDisplay(this.getPlayer().func_146103_bH().getName(), 0, true);
        }
    }
}
