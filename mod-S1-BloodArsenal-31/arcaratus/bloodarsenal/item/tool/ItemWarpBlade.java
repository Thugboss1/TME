// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.entity.Entity;
import arcaratus.bloodarsenal.entity.projectile.EntityWarpBlade;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.ItemSword;

public class ItemWarpBlade extends ItemSword implements IVariantProvider
{
    public ItemWarpBlade(final String name) {
        super(Item.ToolMaterial.IRON);
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77656_e(0);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final EntityWarpBlade summonedTool = new EntityWarpBlade(world, player, stack);
        player.func_184811_cZ().func_185145_a((Item)this, 20);
        world.func_72838_d((Entity)summonedTool);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
