// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IAvatarTile;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.entity.EntityMagicMissile;
import net.minecraft.world.World;
import vazkii.botania.common.Botania;
import vazkii.botania.api.mana.ManaItemHandler;
import vazkii.botania.api.item.IManaProficiencyArmor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IAvatarWieldable;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemMissileRod extends ItemMod implements IManaUsingItem, IAvatarWieldable
{
    private static final ResourceLocation avatarOverlay;
    private static final int COST_PER = 120;
    private static final int COST_AVATAR = 40;
    
    public ItemMissileRod() {
        super("missileRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        if (!(living instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)living;
        if (count != this.func_77626_a(stack) && count % (IManaProficiencyArmor.Helper.hasProficiency(player, stack) ? 1 : 2) == 0 && !player.field_70170_p.field_72995_K && ManaItemHandler.requestManaExactForTool(stack, player, 120, false)) {
            if (this.spawnMissile(player.field_70170_p, (EntityLivingBase)player, player.field_70165_t + (Math.random() - 0.05), player.field_70163_u + 2.4 + (Math.random() - 0.05), player.field_70161_v + (Math.random() - 0.05))) {
                ManaItemHandler.requestManaExactForTool(stack, player, 120, true);
            }
            Botania.proxy.sparkleFX(player.field_70165_t, player.field_70163_u + 2.4, player.field_70161_v, 1.0f, 0.4f, 1.0f, 6.0f, 6);
        }
    }
    
    public boolean spawnMissile(final World world, final EntityLivingBase thrower, final double x, final double y, final double z) {
        EntityMagicMissile missile;
        if (thrower != null) {
            missile = new EntityMagicMissile(thrower, false);
        }
        else {
            missile = new EntityMagicMissile(world);
        }
        missile.func_70107_b(x, y, z);
        if (missile.findTarget()) {
            if (!world.field_72995_K) {
                missile.func_184185_a(ModSounds.missile, 0.6f, 0.8f + (float)Math.random() * 0.2f);
                world.func_72838_d((Entity)missile);
            }
            return true;
        }
        return false;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onAvatarUpdate(final IAvatarTile tile, final ItemStack stack) {
        final TileEntity te = (TileEntity)tile;
        final World world = te.func_145831_w();
        if (tile.getCurrentMana() >= 40 && tile.getElapsedFunctionalTicks() % 3 == 0 && tile.isEnabled() && this.spawnMissile(world, null, te.func_174877_v().func_177958_n() + 0.5 + (Math.random() - 0.05), te.func_174877_v().func_177956_o() + 2.5 + (Math.random() - 0.05), te.func_174877_v().func_177952_p() + (Math.random() - 0.05))) {
            if (!world.field_72995_K) {
                tile.recieveMana(-40);
            }
            Botania.proxy.sparkleFX(te.func_174877_v().func_177958_n() + 0.5, te.func_174877_v().func_177956_o() + 2.5, te.func_174877_v().func_177952_p() + 0.5, 1.0f, 0.4f, 1.0f, 6.0f, 6);
        }
    }
    
    @Override
    public ResourceLocation getOverlayResource(final IAvatarTile tile, final ItemStack stack) {
        return ItemMissileRod.avatarOverlay;
    }
    
    static {
        avatarOverlay = new ResourceLocation("botania:textures/model/avatar_missile.png");
    }
}
