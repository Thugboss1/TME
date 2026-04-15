// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.gameobject;

import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

public class BlockIdentity
{
    public static final BlockIdentity AIR;
    private final Block block;
    private final int meta;
    
    public static BlockIdentity getForState(final IBlockState state) {
        final Block block = state.func_177230_c();
        return (block == Blocks.field_150350_a) ? BlockIdentity.AIR : new BlockIdentity(block, block.func_176201_c(state));
    }
    
    public BlockIdentity(final Block block, final int meta) {
        this.block = block;
        this.meta = meta;
    }
    
    public BlockIdentity(final Block block) {
        this(block, -1);
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public int getMeta() {
        return this.meta;
    }
    
    public boolean isAir() {
        return this.block == Blocks.field_150350_a;
    }
    
    public IBlockState createState() {
        return (this.meta == -1) ? this.block.func_176223_P() : this.block.func_176203_a(this.meta);
    }
    
    public boolean matches(final IBlockState state) {
        if (this.isAir()) {
            return state.func_177230_c() == Blocks.field_150350_a;
        }
        return state.func_177230_c() == this.block && (this.meta == -1 || this.block.func_176201_c(state) == this.meta);
    }
    
    @Override
    public int hashCode() {
        if (this.isAir()) {
            return 0;
        }
        return this.block.hashCode() * 523 ^ this.meta;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof BlockIdentity)) {
            return false;
        }
        final BlockIdentity o = (BlockIdentity)obj;
        return (this.isAir() && o.isAir()) || (this.block == o.block && this.meta == o.meta);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.block.getRegistryName());
        if (this.meta != -1) {
            sb.append(":").append(this.meta);
        }
        return sb.toString();
    }
    
    static {
        AIR = new BlockIdentity(Blocks.field_150350_a);
    }
}
