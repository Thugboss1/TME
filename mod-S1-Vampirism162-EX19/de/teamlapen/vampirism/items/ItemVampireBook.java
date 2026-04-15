// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.inventory.Slot;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSetSlot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.Entity;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextComponentUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import java.util.Random;
import de.teamlapen.vampirism.util.VampireBookManager;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.StringUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.nbt.NBTTagCompound;

public class ItemVampireBook extends VampirismItem
{
    private static final String regName = "vampire_book";
    
    public static boolean validBookTagContents(final NBTTagCompound nbt) {
        if (!ItemWritableBook.func_150930_a(nbt)) {
            return false;
        }
        if (!nbt.func_150297_b("title", 8)) {
            return false;
        }
        final String s = nbt.func_74779_i("title");
        return s != null && s.length() <= 32 && nbt.func_150297_b("author", 8);
    }
    
    public ItemVampireBook() {
        super("vampire_book");
        this.func_77625_d(1);
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (stack.func_77942_o()) {
            final NBTTagCompound nbttagcompound = stack.func_77978_p();
            final String s = nbttagcompound.func_74779_i("title");
            if (!StringUtils.func_151246_b(s)) {
                return s;
            }
        }
        return super.func_77653_i(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)VampireBookManager.getInstance().getRandomBook(new Random()).func_151001_c(UtilLib.translate("item.vampirism.vampire_book.name")));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        if (!worldIn.field_72995_K) {
            this.resolveContents(stack, playerIn);
        }
        playerIn.openGui((Object)VampirismMod.instance, 9, worldIn, (int)playerIn.field_70165_t, (int)playerIn.field_70163_u, (int)playerIn.field_70161_v);
        playerIn.func_71029_a(StatList.func_188057_b((Item)this));
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    private void resolveContents(final ItemStack stack, final EntityPlayer player) {
        if (!stack.func_190926_b() && stack.func_77978_p() != null) {
            final NBTTagCompound nbttagcompound = stack.func_77978_p();
            if (!nbttagcompound.func_74767_n("resolved")) {
                nbttagcompound.func_74757_a("resolved", true);
                if (validBookTagContents(nbttagcompound)) {
                    final NBTTagList nbttaglist = nbttagcompound.func_150295_c("pages", 8);
                    for (int slot = 0; slot < nbttaglist.func_74745_c(); ++slot) {
                        final String s = nbttaglist.func_150307_f(slot);
                        Object lvt_7_1_;
                        try {
                            final ITextComponent var11 = ITextComponent.Serializer.func_186877_b(s);
                            lvt_7_1_ = TextComponentUtils.func_179985_a((ICommandSender)player, var11, (Entity)player);
                        }
                        catch (final Exception var12) {
                            lvt_7_1_ = new TextComponentString(s);
                        }
                        nbttaglist.func_150304_a(slot, (NBTBase)new NBTTagString(ITextComponent.Serializer.func_150696_a((ITextComponent)lvt_7_1_)));
                    }
                    nbttagcompound.func_74782_a("pages", (NBTBase)nbttaglist);
                    if (player instanceof EntityPlayerMP && player.func_184614_ca() == stack) {
                        final Slot var13 = player.field_71070_bA.func_75147_a((IInventory)player.field_71071_by, player.field_71071_by.field_70461_c);
                        ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketSetSlot(0, var13.field_75222_d, stack));
                    }
                }
            }
        }
    }
}
