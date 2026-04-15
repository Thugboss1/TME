// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.inventory.ContainerEnchantment;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.utils.Lang;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.XUItem;
import com.rwtema.extrautils2.ExtraUtils2;

public class ItemMagicApple extends XUItemFood
{
    public ItemMagicApple() {
        super(4, 0.3f, false, "reroll_apple");
        this.func_77637_a(ExtraUtils2.creativeTabExtraUtils);
        XUItem.items.add(this);
        this.func_77655_b("extrautils2:magicapple");
        this.func_77848_i();
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 20;
    }
    
    @Override
    protected void func_77849_c(final ItemStack stack, final World worldIn, @Nonnull final EntityPlayer player) {
        super.func_77849_c(stack, worldIn, player);
        if (!worldIn.field_72995_K) {
            player.field_175152_f = worldIn.field_73012_v.nextInt();
            player.func_145747_a((ITextComponent)Lang.chat("You feel your luck changing", new Object[0]));
            if (player.field_71070_bA instanceof ContainerEnchantment) {
                player.func_71053_j();
            }
        }
    }
}
