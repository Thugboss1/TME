// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.tool.elementium;

import vazkii.botania.common.item.ModItems;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import com.google.common.base.Predicates;
import net.minecraftforge.common.IShearable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.item.equipment.tool.manasteel.ItemManasteelShears;

public class ItemElementiumShears extends ItemManasteelShears
{
    public ItemElementiumShears() {
        super("elementiumShears");
        this.func_185043_a(new ResourceLocation("botania", "reddit"), (stack, worldIn, entityIn) -> stack.func_82833_r().equalsIgnoreCase("dammit reddit") ? 1.0f : 0.0f);
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        if (living.field_70170_p.field_72995_K) {
            return;
        }
        if (count != this.func_77626_a(stack) && count % 5 == 0) {
            final int range = 12;
            final List sheep = living.field_70170_p.func_175647_a((Class)Entity.class, new AxisAlignedBB(living.field_70165_t - range, living.field_70163_u - range, living.field_70161_v - range, living.field_70165_t + range, living.field_70163_u + range, living.field_70161_v + range), Predicates.instanceOf((Class)IShearable.class));
            if (sheep.size() > 0) {
                for (final IShearable target : sheep) {
                    final Entity entity = (Entity)target;
                    if (target.isShearable(stack, (IBlockAccess)entity.field_70170_p, new BlockPos(entity))) {
                        final List<ItemStack> drops = target.onSheared(stack, (IBlockAccess)entity.field_70170_p, new BlockPos(entity), EnchantmentHelper.func_77506_a(Enchantments.field_185308_t, stack));
                        for (final ItemStack drop : drops) {
                            entity.func_70099_a(drop, 1.0f);
                        }
                        ToolCommons.damageItem(stack, 1, living, 30);
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean func_82789_a(final ItemStack toRepair, @Nonnull final ItemStack repairBy) {
        return (repairBy.func_77973_b() == ModItems.manaResource && repairBy.func_77952_i() == 7) || super.func_82789_a(toRepair, repairBy);
    }
}
