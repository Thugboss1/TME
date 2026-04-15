// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items.inventory;

import net.minecraft.nbt.NBTBase;
import scala.collection.mutable.IndexedSeqView$;
import scala.Predef$;
import scala.collection.TraversableViewLike;
import scala.collection.IterableLike;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import scala.Function1;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import net.minecraft.util.text.ITextComponent;
import net.bdew.lib.tile.inventory.BaseInventory$class;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import scala.reflect.ScalaSignature;
import net.bdew.lib.tile.inventory.BaseInventory;

@ScalaSignature(bytes = "\u0006\u0001\r4A!\u0001\u0002\u0001\u001b\t!\u0012J\u001c<f]R|'/_%uK6\fE-\u00199uKJT!a\u0001\u0003\u0002\u0013%tg/\u001a8u_JL(BA\u0003\u0007\u0003\u0015IG/Z7t\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001A\u0004\f\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012\u0001\u00027b]\u001eT\u0011aE\u0001\u0005U\u00064\u0018-\u0003\u0002\u0016!\t1qJ\u00196fGR\u0004\"aF\u000e\u000e\u0003aQ!aA\r\u000b\u0005i1\u0011\u0001\u0002;jY\u0016L!\u0001\b\r\u0003\u001b\t\u000b7/Z%om\u0016tGo\u001c:z\u0011!q\u0002A!b\u0001\n\u0003y\u0012A\u00029mCf,'/F\u0001!!\t\ts%D\u0001#\u0015\tq2E\u0003\u0002%K\u00051QM\u001c;jifT!A\n\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018B\u0001\u0015#\u00051)e\u000e^5usBc\u0017-_3s\u0011!Q\u0003A!A!\u0002\u0013\u0001\u0013a\u00029mCf,'\u000f\t\u0005\tY\u0001\u0011)\u0019!C\u0001[\u0005!1\u000f\\8u+\u0005q\u0003CA\u00183\u001b\u0005\u0001$\"A\u0019\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0002$aA%oi\"AQ\u0007\u0001B\u0001B\u0003%a&A\u0003tY>$\b\u0005\u0003\u00058\u0001\t\u0015\r\u0011\"\u0001.\u0003\u0011\u0019\u0018N_3\t\u0011e\u0002!\u0011!Q\u0001\n9\nQa]5{K\u0002B\u0001b\u000f\u0001\u0003\u0006\u0004%\t\u0001P\u0001\bi\u0006<g*Y7f+\u0005i\u0004C\u0001 B\u001d\tys(\u0003\u0002Aa\u00051\u0001K]3eK\u001aL!AQ\"\u0003\rM#(/\u001b8h\u0015\t\u0001\u0005\u0007\u0003\u0005F\u0001\t\u0005\t\u0015!\u0003>\u0003!!\u0018m\u001a(b[\u0016\u0004\u0003\"B$\u0001\t\u0003A\u0015A\u0002\u001fj]&$h\bF\u0003J\u00172ke\n\u0005\u0002K\u00015\t!\u0001C\u0003\u001f\r\u0002\u0007\u0001\u0005C\u0003-\r\u0002\u0007a\u0006C\u00038\r\u0002\u0007a\u0006C\u0003<\r\u0002\u0007Q\bC\u0003Q\u0001\u0011\u0005\u0011+\u0001\thKR\u001c\u0016N_3J]Z,g\u000e^8ssR\ta\u0006C\u0003T\u0001\u0011\u0005A+\u0001\u0005hKR\u001cF/Y2l+\u0005)\u0006C\u0001,Z\u001b\u00059&B\u0001-&\u0003\u0011IG/Z7\n\u0005i;&!C%uK6\u001cF/Y2l\u0011\u0015a\u0006\u0001\"\u0001^\u0003\u0011aw.\u00193\u0015\u0003y\u0003\"aL0\n\u0005\u0001\u0004$\u0001B+oSRDQA\u0019\u0001\u0005\u0002u\u000b\u0011\"\\1sW\u0012K'\u000f^=")
public class InventoryItemAdapter implements BaseInventory
{
    private final EntityPlayer player;
    private final int slot;
    private final int size;
    private final String tagName;
    private ItemStack[] inv;
    
    @Override
    public ItemStack[] inv() {
        return this.inv;
    }
    
    @Override
    public void inv_$eq(final ItemStack[] x$1) {
        this.inv = x$1;
    }
    
    @Override
    public int func_70297_j_() {
        return BaseInventory$class.getInventoryStackLimit(this);
    }
    
    @Override
    public boolean func_145818_k_() {
        return BaseInventory$class.hasCustomName(this);
    }
    
    @Override
    public ITextComponent func_145748_c_() {
        return BaseInventory$class.getDisplayName(this);
    }
    
    @Override
    public String func_70005_c_() {
        return BaseInventory$class.getName(this);
    }
    
    @Override
    public boolean func_70300_a(final EntityPlayer player) {
        return BaseInventory$class.isUsableByPlayer(this, player);
    }
    
    @Override
    public void func_174886_c(final EntityPlayer player) {
        BaseInventory$class.closeInventory(this, player);
    }
    
    @Override
    public void func_174889_b(final EntityPlayer player) {
        BaseInventory$class.openInventory(this, player);
    }
    
    @Override
    public boolean func_191420_l() {
        return BaseInventory$class.isEmpty(this);
    }
    
    @Override
    public ItemStack func_70301_a(final int i) {
        return BaseInventory$class.getStackInSlot(this, i);
    }
    
    @Override
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return BaseInventory$class.isItemValidForSlot(this, slot, stack);
    }
    
    @Override
    public void func_70299_a(final int slot, final ItemStack stack) {
        BaseInventory$class.setInventorySlotContents(this, slot, stack);
    }
    
    @Override
    public ItemStack func_70304_b(final int slot) {
        return BaseInventory$class.removeStackFromSlot(this, slot);
    }
    
    @Override
    public ItemStack func_70298_a(final int slot, final int n) {
        return BaseInventory$class.decrStackSize(this, slot, n);
    }
    
    @Override
    public void func_174888_l() {
        BaseInventory$class.clear(this);
    }
    
    @Override
    public int func_174890_g() {
        return BaseInventory$class.getFieldCount(this);
    }
    
    @Override
    public int func_174887_a_(final int id) {
        return BaseInventory$class.getField(this, id);
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
        BaseInventory$class.setField(this, id, value);
    }
    
    public EntityPlayer player() {
        return this.player;
    }
    
    public int slot() {
        return this.slot;
    }
    
    public int size() {
        return this.size;
    }
    
    public String tagName() {
        return this.tagName;
    }
    
    public int func_70302_i_() {
        return this.size();
    }
    
    public ItemStack getStack() {
        return this.player().field_71071_by.func_70301_a(this.slot());
    }
    
    public void load() {
        final NBTTagCompound tag = this.getStack().func_77978_p();
        RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(tag), this.tagName(), Type$.MODULE$.TCompound()).foreach((Function1)new InventoryItemAdapter$$anonfun$load.InventoryItemAdapter$$anonfun$load$1(this));
    }
    
    public void func_70296_d() {
        if (!this.getStack().func_77942_o()) {
            this.getStack().func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = this.getStack().func_77978_p();
        final NBTTagList itemList = new NBTTagList();
        ((IterableLike)((TraversableViewLike)Predef$.MODULE$.refArrayOps((Object[])this.inv()).view().zipWithIndex(IndexedSeqView$.MODULE$.arrCanBuildFrom())).withFilter((Function1)new InventoryItemAdapter$$anonfun$markDirty.InventoryItemAdapter$$anonfun$markDirty$1(this)).withFilter((Function1)new InventoryItemAdapter$$anonfun$markDirty.InventoryItemAdapter$$anonfun$markDirty$2(this))).foreach((Function1)new InventoryItemAdapter$$anonfun$markDirty.InventoryItemAdapter$$anonfun$markDirty$3(this, itemList));
        tag.func_74782_a(this.tagName(), (NBTBase)itemList);
    }
    
    public InventoryItemAdapter(final EntityPlayer player, final int slot, final int size, final String tagName) {
        this.player = player;
        this.slot = slot;
        this.size = size;
        this.tagName = tagName;
        BaseInventory$class.$init$(this);
        if (this.getStack().func_77942_o()) {
            this.load();
        }
    }
}
