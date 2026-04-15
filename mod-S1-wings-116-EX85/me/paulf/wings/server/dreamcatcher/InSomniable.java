// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.dreamcatcher;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import me.paulf.wings.util.NBTSerializer;
import java.util.function.IntConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import me.paulf.wings.server.item.WingsItems;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public final class InSomniable
{
    private State state;
    
    public InSomniable() {
        this(new SearchState());
    }
    
    private InSomniable(final State state) {
        this.state = state;
    }
    
    public void onPlay(final World world, final EntityPlayer player, final BlockPos pos, final int note) {
        this.state = this.state.onPlay(world, player, pos, note);
    }
    
    public void clone(final InSomniable other) {
        this.state = other.state.copy();
    }
    
    private static final class SearchState implements State
    {
        private final int[] mask;
        private final String[] members;
        private int state;
        
        private SearchState() {
            this(131070);
        }
        
        private SearchState(final int state) {
            this.mask = new int[] { 49086, 65533, 65535, 52547, 65535, 32511, 65535, 63487, 64511 };
            this.members = new String[] { "wings.dreamcatcher.jiu", "wings.dreamcatcher.sua", "wings.dreamcatcher.siyeon", "wings.dreamcatcher.handong", "wings.dreamcatcher.yoohyeon", "wings.dreamcatcher.dami", "wings.dreamcatcher.gahyeon" };
            this.state = state;
        }
        
        @Override
        public State onPlay(final World world, final EntityPlayer player, final BlockPos pos, final int note) {
            if (note >= 6 && note <= 14) {
                final int state = (this.state | this.mask[note - 6]) << 1;
                this.state = state;
                if ((state & 0x20000) == 0x0) {
                    final ItemStack stack = new ItemStack(WingsItems.BLUE_BUTTERFLY_WINGS);
                    stack.func_190924_f(this.members[world.field_73012_v.nextInt(this.members.length)]);
                    final EntityItem entity = new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.25, pos.func_177952_p() + 0.5, stack);
                    entity.func_174869_p();
                    world.func_72838_d((Entity)entity);
                    return InSomniacState.INSTANCE;
                }
            }
            return this;
        }
        
        @Override
        public State copy() {
            return new SearchState(this.state);
        }
        
        @Override
        public void ifSearching(final IntConsumer consumer) {
            consumer.accept(this.state);
        }
    }
    
    private static final class InSomniacState implements State
    {
        private static final State INSTANCE;
        
        @Override
        public State onPlay(final World world, final EntityPlayer player, final BlockPos pos, final int note) {
            return this;
        }
        
        @Override
        public State copy() {
            return this;
        }
        
        @Override
        public void ifSearching(final IntConsumer consumer) {
        }
        
        static {
            INSTANCE = new InSomniacState();
        }
    }
    
    public static final class Serializer implements NBTSerializer<InSomniable, NBTTagCompound>
    {
        private static final String SEARCH_STATE = "SearchState";
        
        @Override
        public NBTTagCompound serialize(final InSomniable instance) {
            final NBTTagCompound compound = new NBTTagCompound();
            instance.state.ifSearching(state -> compound.func_74768_a("SearchState", state));
            return compound;
        }
        
        @Override
        public InSomniable deserialize(final NBTTagCompound compound) {
            State state;
            if (compound.func_150297_b("SearchState", 3)) {
                state = new SearchState(compound.func_74762_e("SearchState"));
            }
            else {
                state = InSomniacState.INSTANCE;
            }
            return new InSomniable(state, null);
        }
    }
    
    private interface State
    {
        State onPlay(final World p0, final EntityPlayer p1, final BlockPos p2, final int p3);
        
        State copy();
        
        void ifSearching(final IntConsumer p0);
    }
}
