// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.machine;

import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.HashMap;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentSelectorTag;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import hellfirepvp.modularmachinery.common.util.BlockArray;

public class TaggedPositionBlockArray extends BlockArray
{
    private Map<BlockPos, ComponentSelectorTag> taggedPositions;
    
    public TaggedPositionBlockArray() {
        this.taggedPositions = new HashMap<BlockPos, ComponentSelectorTag>();
    }
    
    public void setTag(final BlockPos pos, final ComponentSelectorTag tag) {
        this.taggedPositions.put(pos, tag);
    }
    
    @Nullable
    public ComponentSelectorTag getTag(final BlockPos pos) {
        return this.taggedPositions.get(pos);
    }
    
    @Override
    public TaggedPositionBlockArray rotateYCCW() {
        final TaggedPositionBlockArray out = new TaggedPositionBlockArray();
        for (final BlockPos pos : this.pattern.keySet()) {
            final BlockInformation info = this.pattern.get(pos);
            out.pattern.put(new BlockPos(pos.func_177952_p(), pos.func_177956_o(), -pos.func_177958_n()), info.copyRotateYCCW());
        }
        for (final BlockPos pos : this.taggedPositions.keySet()) {
            out.taggedPositions.put(new BlockPos(pos.func_177952_p(), pos.func_177956_o(), -pos.func_177958_n()), this.taggedPositions.get(pos));
        }
        return out;
    }
}
