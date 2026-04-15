// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.tileentity.chest;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.init.Items;
import net.minecraft.util.datafix.IDataWalker;
import net.minecraft.util.datafix.walkers.ItemStackDataLists;
import net.minecraft.util.datafix.FixTypes;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.item.ItemStack;

public class TileEntityDirtChest extends TileEntityIronChest
{
    private static ItemStack dirtChest9000GuideBook;
    
    public TileEntityDirtChest() {
        super(IronChestType.DIRTCHEST9000);
    }
    
    @Override
    public void wasPlaced(final EntityLivingBase entityliving, final ItemStack itemStack) {
        if (!itemStack.func_77942_o() || !itemStack.func_77978_p().func_74767_n("dirtchest")) {
            this.func_70299_a(0, TileEntityDirtChest.dirtChest9000GuideBook.func_77946_l());
        }
    }
    
    @Override
    public void removeAdornments() {
        if (!((ItemStack)this.func_190576_q().get(0)).func_190926_b() && ((ItemStack)this.func_190576_q().get(0)).func_77969_a(TileEntityDirtChest.dirtChest9000GuideBook)) {
            this.func_190576_q().set(0, (Object)ItemStack.field_190927_a);
        }
    }
    
    public static void registerFixesChest(final DataFixer fixer) {
        fixer.func_188258_a(FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackDataLists((Class)TileEntityDirtChest.class, new String[] { "Items" }));
    }
    
    static {
        (TileEntityDirtChest.dirtChest9000GuideBook = new ItemStack(Items.field_151164_bB)).func_77983_a("author", (NBTBase)new NBTTagString("cpw"));
        TileEntityDirtChest.dirtChest9000GuideBook.func_77983_a("title", (NBTBase)new NBTTagString(I18n.func_74838_a("book.ironchest.dirtchest9000.title")));
        final NBTTagList pages = new NBTTagList();
        pages.func_74742_a((NBTBase)new NBTTagString(I18n.func_74838_a("book.ironchest.dirtchest9000.page1")));
        pages.func_74742_a((NBTBase)new NBTTagString(I18n.func_74838_a("book.ironchest.dirtchest9000.page2")));
        pages.func_74742_a((NBTBase)new NBTTagString(I18n.func_74838_a("book.ironchest.dirtchest9000.page3")));
        pages.func_74742_a((NBTBase)new NBTTagString(I18n.func_74838_a("book.ironchest.dirtchest9000.page4")));
        pages.func_74742_a((NBTBase)new NBTTagString(I18n.func_74838_a("book.ironchest.dirtchest9000.page5")));
        TileEntityDirtChest.dirtChest9000GuideBook.func_77983_a("pages", (NBTBase)pages);
    }
}
