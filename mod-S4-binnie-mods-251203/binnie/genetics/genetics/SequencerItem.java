// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.genetics;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.genetics.Gene;
import net.minecraft.item.ItemStack;
import binnie.core.api.genetics.IGene;

public class SequencerItem extends GeneItem
{
    private int sequenced;
    private boolean analysed;
    
    public SequencerItem(final IGene gene) {
        super(gene);
        this.sequenced = 0;
        this.analysed = false;
    }
    
    @Nullable
    public static SequencerItem create(final ItemStack itemStack) {
        final NBTTagCompound nbt = itemStack.func_77978_p();
        if (nbt != null && nbt.func_150297_b("gene", 10) && nbt.func_150297_b("seq", 1) && nbt.func_74764_b("ana")) {
            final NBTTagCompound geneNbt = nbt.func_74775_l("gene");
            final Gene gene = Gene.create(geneNbt);
            final SequencerItem sequencerItem = new SequencerItem(gene);
            sequencerItem.sequenced = nbt.func_74771_c("seq");
            sequencerItem.analysed = nbt.func_74767_n("ana");
            return sequencerItem;
        }
        return null;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt2) {
        final NBTTagCompound nbt3 = super.writeToNBT(nbt2);
        nbt3.func_74774_a("seq", (byte)this.sequenced);
        nbt3.func_74757_a("ana", this.analysed);
        return nbt3;
    }
    
    public int getSequenced() {
        return this.sequenced;
    }
    
    public void setSequenced(final int sequenced) {
        this.sequenced = sequenced;
    }
    
    public boolean isAnalysed() {
        return this.analysed;
    }
    
    public void setAnalysed(final boolean analysed) {
        this.analysed = analysed;
    }
}
