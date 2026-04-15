// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.IAvatarTile;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import vazkii.botania.api.item.IManaProficiencyArmor;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityFlameRing;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.item.IAvatarWieldable;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemFireRod extends ItemMod implements IManaUsingItem, IAvatarWieldable
{
    private static final ResourceLocation avatarOverlay;
    private static final int COST = 900;
    private static final int COOLDOWN = 1200;
    
    public ItemFireRod() {
        super("fireRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K && ManaItemHandler.requestManaExactForTool(stack, player, 900, false)) {
            final EntityFlameRing entity = new EntityFlameRing(player.field_70170_p);
            entity.func_70107_b(pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1), pos.func_177952_p() + 0.5);
            player.field_70170_p.func_72838_d((Entity)entity);
            player.func_184811_cZ().func_185145_a((Item)this, IManaProficiencyArmor.Helper.hasProficiency(player, stack) ? 600 : 1200);
            ManaItemHandler.requestManaExactForTool(stack, player, 900, true);
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187594_A, SoundCategory.PLAYERS, 1.0f, 1.0f);
            if (stack.func_77952_i() > 0) {
                stack.func_77964_b(0);
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void onAvatarUpdate(final IAvatarTile tile, final ItemStack stack) {
        final TileEntity te = (TileEntity)tile;
        final World world = te.func_145831_w();
        if (!world.field_72995_K && tile.getCurrentMana() >= 900 && tile.getElapsedFunctionalTicks() % 300 == 0 && tile.isEnabled()) {
            final EntityFlameRing entity = new EntityFlameRing(world);
            entity.func_70107_b(te.func_174877_v().func_177958_n() + 0.5, (double)te.func_174877_v().func_177956_o(), te.func_174877_v().func_177952_p() + 0.5);
            world.func_72838_d((Entity)entity);
            tile.recieveMana(-900);
        }
    }
    
    @Override
    public ResourceLocation getOverlayResource(final IAvatarTile tile, final ItemStack stack) {
        return ItemFireRod.avatarOverlay;
    }
    
    static {
        avatarOverlay = new ResourceLocation("botania:textures/model/avatar_fire.png");
    }
}
