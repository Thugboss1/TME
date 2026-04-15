// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.item.ItemCacophonium;
import net.minecraft.util.SoundCategory;
import net.minecraft.item.ItemStack;

public class TileCacophonium extends TileMod
{
    private static final String TAG_STACK = "stack";
    public ItemStack stack;
    
    public TileCacophonium() {
        this.stack = ItemStack.field_190927_a;
    }
    
    public void annoyDirewolf() {
        ItemCacophonium.playSound(this.field_145850_b, this.stack, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p(), SoundCategory.BLOCKS, 1.0f);
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        NBTTagCompound cmp2 = new NBTTagCompound();
        if (!this.stack.func_190926_b()) {
            cmp2 = this.stack.func_77955_b(cmp2);
        }
        cmp.func_74782_a("stack", (NBTBase)cmp2);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        final NBTTagCompound cmp2 = cmp.func_74775_l("stack");
        this.stack = new ItemStack(cmp2);
    }
}
