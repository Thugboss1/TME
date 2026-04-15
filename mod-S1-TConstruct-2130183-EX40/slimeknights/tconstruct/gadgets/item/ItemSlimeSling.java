// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.item;

import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import slimeknights.mantle.util.LocUtils;
import slimeknights.tconstruct.shared.block.BlockSlime;
import net.minecraft.util.math.Vec3d;
import slimeknights.tconstruct.library.SlimeBounceHandler;
import slimeknights.tconstruct.common.Sounds;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import net.minecraft.entity.Entity;
import slimeknights.tconstruct.tools.common.network.EntityMovementChangePacket;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumAction;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.item.ItemTooltip;

public class ItemSlimeSling extends ItemTooltip
{
    public ItemSlimeSling() {
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabGadgets);
        this.field_77787_bX = true;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final ItemStack itemStackIn = playerIn.func_184586_b(hand);
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 72000;
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entity, final int timeLeft) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        switch (world.field_73011_w.getDimension()) {
            case 777:
            case 778:
            case 779:
            case 780: {
                return;
            }
            default: {
                final EntityPlayer player = (EntityPlayer)entity;
                if (!player.field_70122_E) {
                    return;
                }
                final int i = this.func_77626_a(stack) - timeLeft;
                float f = i / 20.0f;
                f = (f * f + f * 2.0f) / 3.0f;
                f *= 4.0f;
                if (f > 6.0f) {
                    f = 6.0f;
                }
                final RayTraceResult mop = this.func_77621_a(world, player, false);
                if (mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK) {
                    final Vec3d vec = player.func_70040_Z().func_72432_b();
                    player.func_70024_g(vec.field_72450_a * -f, vec.field_72448_b * -f / 3.0, vec.field_72449_c * -f);
                    if (player instanceof EntityPlayerMP) {
                        final EntityPlayerMP playerMP = (EntityPlayerMP)player;
                        TinkerNetwork.sendTo((AbstractPacket)new EntityMovementChangePacket((Entity)player), playerMP);
                    }
                    player.func_184185_a(Sounds.slimesling, 1.0f, 1.0f);
                    SlimeBounceHandler.addBounceHandler((EntityLivingBase)player);
                }
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        final int meta = stack.func_77960_j();
        if (meta < BlockSlime.SlimeType.values().length) {
            return super.func_77667_c(stack) + "." + LocUtils.makeLocString(BlockSlime.SlimeType.values()[meta].name());
        }
        return super.func_77667_c(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (final BlockSlime.SlimeType type : BlockSlime.SlimeType.VISIBLE_COLORS) {
                subItems.add((Object)new ItemStack((Item)this, 1, type.getMeta()));
            }
        }
    }
}
