// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon.multiblock;

import java.util.EnumMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import java.util.List;

public class Multiblock
{
    public final List<MultiblockComponent> components;
    public final List<ItemStack> materials;
    public BlockPos minPos;
    public BlockPos maxPos;
    public BlockPos offPos;
    public final HashMap<BlockPos, MultiblockComponent> locationCache;
    
    public Multiblock() {
        this.components = new ArrayList<MultiblockComponent>();
        this.materials = new ArrayList<ItemStack>();
        this.minPos = BlockPos.field_177992_a;
        this.maxPos = BlockPos.field_177992_a;
        this.offPos = BlockPos.field_177992_a;
        this.locationCache = new HashMap<BlockPos, MultiblockComponent>();
    }
    
    public void addComponent(final MultiblockComponent component) {
        if (this.getComponentForLocation(component.getRelativePosition()) != null) {
            throw new IllegalArgumentException("Location in multiblock already occupied");
        }
        this.components.add(component);
        this.changeAxisForNewComponent(component.getRelativePosition());
        this.calculateCostForNewComponent(component);
        this.addComponentToLocationCache(component);
    }
    
    public void addComponent(final BlockPos pos, final IBlockState state) {
        this.addComponent(new MultiblockComponent(pos, state));
    }
    
    private void changeAxisForNewComponent(final BlockPos pos) {
        if (pos.func_177958_n() < this.minPos.func_177958_n()) {
            this.minPos = new BlockPos(pos.func_177958_n(), this.minPos.func_177956_o(), this.minPos.func_177952_p());
        }
        else if (pos.func_177958_n() > this.maxPos.func_177958_n()) {
            this.maxPos = new BlockPos(pos.func_177958_n(), this.maxPos.func_177956_o(), this.maxPos.func_177952_p());
        }
        if (pos.func_177956_o() < this.minPos.func_177956_o()) {
            this.minPos = new BlockPos(this.minPos.func_177958_n(), pos.func_177956_o(), this.minPos.func_177952_p());
        }
        else if (pos.func_177956_o() > this.maxPos.func_177956_o()) {
            this.maxPos = new BlockPos(this.maxPos.func_177958_n(), pos.func_177956_o(), this.maxPos.func_177952_p());
        }
        if (pos.func_177952_p() < this.minPos.func_177952_p()) {
            this.minPos = new BlockPos(this.minPos.func_177958_n(), this.minPos.func_177956_o(), pos.func_177952_p());
        }
        else if (pos.func_177952_p() > this.maxPos.func_177952_p()) {
            this.maxPos = new BlockPos(this.maxPos.func_177958_n(), this.maxPos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    private void calculateCostForNewComponent(final MultiblockComponent comp) {
        final ItemStack[] materials = comp.getMaterials();
        if (materials != null) {
            for (final ItemStack stack : materials) {
                this.addStack(stack);
            }
        }
    }
    
    private void addStack(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        for (final ItemStack oStack : this.materials) {
            if (oStack.func_77969_a(stack) && ItemStack.func_77970_a(oStack, stack)) {
                oStack.func_190917_f(stack.func_190916_E());
                return;
            }
        }
        this.materials.add(stack);
    }
    
    public void setRenderOffset(final BlockPos pos) {
        this.offPos = pos;
    }
    
    public List<MultiblockComponent> getComponents() {
        return this.components;
    }
    
    public void rotate(final double angle) {
        for (final MultiblockComponent comp : this.getComponents()) {
            comp.rotate(angle);
        }
        this.updateLocationCache();
    }
    
    public Multiblock copy() {
        final Multiblock mb = new Multiblock();
        for (final MultiblockComponent comp : this.getComponents()) {
            mb.addComponent(comp.copy());
        }
        return mb;
    }
    
    public Map<EnumFacing, Multiblock> createRotations() {
        final Map<EnumFacing, Multiblock> ret = new EnumMap<EnumFacing, Multiblock>(EnumFacing.class);
        ret.put(EnumFacing.SOUTH, this);
        ret.put(EnumFacing.WEST, ret.get(EnumFacing.SOUTH).copy());
        ret.get(EnumFacing.WEST).rotate(1.5707963267948966);
        ret.put(EnumFacing.NORTH, ret.get(EnumFacing.WEST).copy());
        ret.get(EnumFacing.NORTH).rotate(1.5707963267948966);
        ret.put(EnumFacing.EAST, ret.get(EnumFacing.NORTH).copy());
        ret.get(EnumFacing.EAST).rotate(1.5707963267948966);
        return ret;
    }
    
    public MultiblockSet makeSet() {
        return new MultiblockSet(this);
    }
    
    public int getXSize() {
        return Math.abs(this.minPos.func_177958_n()) + Math.abs(this.maxPos.func_177958_n()) + 1;
    }
    
    public int getYSize() {
        return Math.abs(this.minPos.func_177956_o()) + Math.abs(this.maxPos.func_177956_o()) + 1;
    }
    
    public int getZSize() {
        return Math.abs(this.minPos.func_177952_p()) + Math.abs(this.maxPos.func_177952_p()) + 1;
    }
    
    public void updateLocationCache() {
        this.locationCache.clear();
        for (final MultiblockComponent comp : this.components) {
            this.addComponentToLocationCache(comp);
        }
    }
    
    private void addComponentToLocationCache(final MultiblockComponent comp) {
        final BlockPos pos = comp.getRelativePosition();
        this.locationCache.put(pos, comp);
    }
    
    public MultiblockComponent getComponentForLocation(final BlockPos pos) {
        return this.locationCache.get(pos);
    }
}
