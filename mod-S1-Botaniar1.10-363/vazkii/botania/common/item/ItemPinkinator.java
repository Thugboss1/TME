// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.advancements.UseItemSuccessTrigger;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.entity.EntityPinkWither;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemPinkinator extends ItemMod
{
    public ItemPinkinator() {
        super("pinkinator");
        this.func_77625_d(1);
        this.func_77664_n();
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int range = 16;
        final List<EntityWither> withers = world.func_72872_a((Class)EntityWither.class, new AxisAlignedBB(player.field_70165_t - range, player.field_70163_u - range, player.field_70161_v - range, player.field_70165_t + range, player.field_70163_u + range, player.field_70161_v + range));
        for (final EntityWither wither : withers) {
            if (!world.field_72995_K && !wither.field_70128_L && !(wither instanceof EntityPinkWither)) {
                wither.func_70106_y();
                final EntityPinkWither pink = new EntityPinkWither(world);
                pink.func_70012_b(wither.field_70165_t, wither.field_70163_u, wither.field_70161_v, wither.field_70177_z, wither.field_70125_A);
                pink.func_180482_a(world.func_175649_E(new BlockPos((Entity)pink)), (IEntityLivingData)null);
                world.func_72838_d((Entity)pink);
                pink.func_70656_aK();
                pink.func_184185_a(SoundEvents.field_187539_bB, 4.0f, (1.0f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
                UseItemSuccessTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack, (WorldServer)world, player.field_70165_t, player.field_70163_u, player.field_70161_v);
                stack.func_190918_g(1);
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        tooltip.add(I18n.func_135052_a("botaniamisc.pinkinatorDesc", new Object[0]));
    }
}
