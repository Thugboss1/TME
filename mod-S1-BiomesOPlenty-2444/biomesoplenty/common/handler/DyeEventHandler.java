// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.EnumDyeColor;
import biomesoplenty.api.item.BOPItems;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

public class DyeEventHandler
{
    @SubscribeEvent
    public void entityInteract(final PlayerInteractEvent.EntityInteract event) {
        final ItemStack stack = event.getEntityPlayer().func_184586_b(event.getHand());
        if (stack == null) {
            return;
        }
        final Item item = stack.func_77973_b();
        EnumDyeColor dyeColor;
        if (item == BOPItems.black_dye) {
            dyeColor = EnumDyeColor.BLACK;
        }
        else if (item == BOPItems.blue_dye) {
            dyeColor = EnumDyeColor.BLUE;
        }
        else if (item == BOPItems.brown_dye) {
            dyeColor = EnumDyeColor.BROWN;
        }
        else if (item == BOPItems.green_dye) {
            dyeColor = EnumDyeColor.GREEN;
        }
        else {
            if (item != BOPItems.white_dye) {
                return;
            }
            dyeColor = EnumDyeColor.WHITE;
        }
        final Entity target = event.getTarget();
        if (target instanceof EntityWolf) {
            final EntityWolf wolf = (EntityWolf)target;
            if (dyeColor != wolf.func_175546_cu()) {
                wolf.func_175547_a(dyeColor);
                if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                    stack.func_190920_e(stack.func_190916_E() - 1);
                }
                event.setResult(Event.Result.ALLOW);
            }
        }
        else if (target instanceof EntitySheep) {
            final EntitySheep sheep = (EntitySheep)target;
            if (!sheep.func_70892_o() && dyeColor != sheep.func_175509_cj()) {
                sheep.func_175512_b(dyeColor);
                if (!event.getEntityPlayer().field_71075_bZ.field_75098_d) {
                    stack.func_190920_e(stack.func_190916_E() - 1);
                }
                event.setResult(Event.Result.ALLOW);
            }
        }
    }
}
