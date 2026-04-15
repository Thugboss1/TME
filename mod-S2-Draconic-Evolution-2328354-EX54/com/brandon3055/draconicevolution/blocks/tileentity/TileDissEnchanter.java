// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.data.MCDataInput;
import net.minecraft.init.Items;
import com.brandon3055.draconicevolution.integration.ModHelper;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.blocks.TileInventoryBase;

public class TileDissEnchanter extends TileInventoryBase
{
    public TileDissEnchanter() {
        this.setInventorySize(3);
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        if (index == 0) {
            return stack.func_77948_v() && ModHelper.canRemoveEnchants(stack);
        }
        return index == 1 && stack.func_77973_b() == Items.field_151122_aG;
    }
    
    public void receivePacketFromClient(final MCDataInput data, final EntityPlayerMP client, final int pid) {
        final ItemStack input = this.func_70301_a(0);
        final ItemStack books = this.func_70301_a(1);
        final ItemStack output = this.func_70301_a(2);
        if (input.func_190926_b() || !input.func_77948_v() || books.func_190926_b() || books.func_190916_E() <= 0 || !output.func_190926_b()) {
            return;
        }
        final NBTTagList list = input.func_77986_q();
        if (list == null) {
            return;
        }
        final int targetId = data.readInt();
        int i = 0;
        while (i < list.func_74745_c()) {
            final NBTTagCompound compound = list.func_150305_b(i);
            final int id = compound.func_74765_d("id");
            final int lvl = compound.func_74765_d("lvl");
            final Enchantment e = Enchantment.func_185262_c(id);
            if (e != null && id == targetId) {
                final int cost = (int)(lvl / (double)e.func_77325_b() * 20.0 * DEConfig.disenchnaterCostMultiplyer);
                if (!client.field_71075_bZ.field_75098_d && cost > client.field_71068_ca) {
                    client.func_145747_a(new TextComponentTranslation("chat.dissEnchanter.notEnoughLevels.msg", new Object[] { cost }).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                    return;
                }
                if (!client.field_71075_bZ.field_75098_d) {
                    client.func_82242_a(-cost);
                }
                final NBTTagCompound stackCompound = input.func_77978_p();
                if (stackCompound == null) {
                    return;
                }
                books.func_190918_g(1);
                if (books.func_190916_E() <= 0) {
                    this.func_70299_a(1, ItemStack.field_190927_a);
                }
                int repairCost = stackCompound.func_74762_e("RepairCost");
                repairCost -= (int)(repairCost * (1.0 / list.func_74745_c()));
                stackCompound.func_74768_a("RepairCost", repairCost);
                final ItemStack book = new ItemStack(Items.field_151134_bR);
                ItemEnchantedBook.func_92115_a(book, new EnchantmentData(e, lvl));
                this.func_70299_a(2, book);
                list.func_74744_a(i);
                if (list.func_74745_c() <= 0) {
                    stackCompound.func_82580_o("ench");
                }
            }
            else {
                ++i;
            }
        }
    }
}
