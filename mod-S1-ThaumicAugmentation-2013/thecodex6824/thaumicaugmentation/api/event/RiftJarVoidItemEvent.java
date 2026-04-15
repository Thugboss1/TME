// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.event;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.tile.IRiftJar;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class RiftJarVoidItemEvent extends Event
{
    protected final ItemStack stack;
    protected final IRiftJar jar;
    protected final World world;
    protected final BlockPos pos;
    protected final boolean simulate;
    
    public RiftJarVoidItemEvent(final ItemStack toVoid, final IRiftJar jarCap, final World jarWorld, final BlockPos jarPos, final boolean simulated) {
        this.stack = toVoid;
        this.jar = jarCap;
        this.world = jarWorld;
        this.pos = jarPos;
        this.simulate = simulated;
    }
    
    public ItemStack getItemStack() {
        return this.stack;
    }
    
    public IRiftJar getRiftJar() {
        return this.jar;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public BlockPos getPosition() {
        return this.pos;
    }
    
    public boolean isSimulated() {
        return this.simulate;
    }
}
