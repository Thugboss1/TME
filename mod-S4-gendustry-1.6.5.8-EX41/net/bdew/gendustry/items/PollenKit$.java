// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import scala.Function0;
import scala.Function1;
import forestry.api.genetics.IPollinatable;
import scala.reflect.ClassTag$;
import net.minecraft.world.IBlockAccess;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichBlockAccess$;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.items.BaseItem;

public final class PollenKit$ extends BaseItem
{
    public static final PollenKit$ MODULE$;
    
    static {
        new PollenKit$();
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            return EnumActionResult.PASS;
        }
        if (!world.field_72995_K) {
            final Item func_77973_b = player.field_71071_by.func_70448_g().func_77973_b();
            if (func_77973_b == null) {
                if (this != null) {
                    return EnumActionResult.FAIL;
                }
            }
            else if (!func_77973_b.equals(this)) {
                return EnumActionResult.FAIL;
            }
            RichBlockAccess$.MODULE$.getTileSafe$extension(PimpVanilla$.MODULE$.pimpBlockAccess((IBlockAccess)world), pos, ClassTag$.MODULE$.apply((Class)IPollinatable.class)).map((Function1)new PollenKit$$anonfun$onItemUse.PollenKit$$anonfun$onItemUse$1()).orElse((Function0)new PollenKit$$anonfun$onItemUse.PollenKit$$anonfun$onItemUse$2(world, pos)).foreach((Function1)new PollenKit$$anonfun$onItemUse.PollenKit$$anonfun$onItemUse$3(player, world, stack));
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.SUCCESS;
    }
    
    private PollenKit$() {
        super("pollen_kit");
        MODULE$ = this;
    }
}
