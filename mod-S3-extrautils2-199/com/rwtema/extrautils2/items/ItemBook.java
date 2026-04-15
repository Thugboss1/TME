// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.util.EnumActionResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.book.BookHandler;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemBook extends XUItemFlatMetadata
{
    public ItemBook() {
        super(new String[] { "book" });
        this.func_77625_d(1);
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (worldIn.field_72995_K) {
            ExtraUtils2.proxy.run(new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    final ItemStack bookStack = BookHandler.newStack();
                    if (StackHelper.isNull(bookStack)) {
                        return;
                    }
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiScreenBook(playerIn, bookStack, false));
                }
            });
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
}
