// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.relic;

import javax.annotation.Nonnull;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumRarity;
import java.util.UUID;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IRelic;
import vazkii.botania.common.item.equipment.bauble.ItemBauble;

public abstract class ItemRelicBauble extends ItemBauble implements IRelic
{
    private final ItemRelic dummy;
    
    public ItemRelicBauble(final String name) {
        super(name);
        this.dummy = new ItemRelic("dummy");
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean held) {
        if (entity instanceof EntityPlayer) {
            this.dummy.updateRelic(stack, (EntityPlayer)entity);
        }
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player instanceof EntityPlayer) {
            final EntityPlayer ePlayer = (EntityPlayer)player;
            this.dummy.updateRelic(stack, ePlayer);
            if (this.dummy.isRightPlayer(ePlayer, stack)) {
                this.onValidPlayerWornTick(stack, ePlayer);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        super.addHiddenTooltip(par1ItemStack, world, stacks, flags);
        this.dummy.addBindInfo(stacks, par1ItemStack);
    }
    
    public void onValidPlayerWornTick(final ItemStack stack, final EntityPlayer player) {
    }
    
    @Override
    public boolean canEquip(final ItemStack stack, final EntityLivingBase player) {
        return player instanceof EntityPlayer && this.dummy.isRightPlayer((EntityPlayer)player, stack);
    }
    
    @Override
    public void bindToUUID(final UUID uuid, final ItemStack stack) {
        this.dummy.bindToUUID(uuid, stack);
    }
    
    @Override
    public UUID getSoulbindUUID(final ItemStack stack) {
        return this.dummy.getSoulbindUUID(stack);
    }
    
    @Override
    public boolean hasUUID(final ItemStack stack) {
        return this.dummy.hasUUID(stack);
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return BotaniaAPI.rarityRelic;
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
}
