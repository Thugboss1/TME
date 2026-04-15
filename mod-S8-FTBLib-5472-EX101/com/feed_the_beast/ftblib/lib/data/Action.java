// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.ResourceLocation;

public abstract class Action
{
    private final ResourceLocation id;
    private ITextComponent title;
    private boolean requiresConfirm;
    private Icon icon;
    private int order;
    
    public Action(final ResourceLocation _id, final ITextComponent t, final Icon i, final int o) {
        this.id = _id;
        this.title = t;
        this.requiresConfirm = false;
        this.icon = i;
        this.order = o;
    }
    
    public final ResourceLocation getId() {
        return this.id;
    }
    
    public abstract Type getType(final ForgePlayer p0, final NBTTagCompound p1);
    
    public abstract void onAction(final ForgePlayer p0, final NBTTagCompound p1);
    
    public Action setTitle(final ITextComponent t) {
        this.title = t;
        return this;
    }
    
    public ITextComponent getTitle() {
        return this.title;
    }
    
    public Action setRequiresConfirm() {
        this.requiresConfirm = true;
        return this;
    }
    
    public boolean getRequireConfirm() {
        return this.requiresConfirm;
    }
    
    public Action setIcon(final Icon i) {
        this.icon = i;
        return this;
    }
    
    public Icon getIcon() {
        return this.icon;
    }
    
    public Action setOrder(final int o) {
        this.order = MathHelper.func_76125_a(o, -32768, 32767);
        return this;
    }
    
    public int getOrder() {
        return this.order;
    }
    
    @Override
    public final int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o == this;
    }
    
    @Override
    public final String toString() {
        return this.id.toString();
    }
    
    public enum Type
    {
        ENABLED, 
        DISABLED, 
        INVISIBLE;
        
        public static Type fromBoolean(final boolean value) {
            return value ? Type.ENABLED : Type.DISABLED;
        }
        
        public boolean isEnabled() {
            return this == Type.ENABLED;
        }
        
        public boolean isVisible() {
            return this != Type.INVISIBLE;
        }
    }
    
    public static class Inst implements Comparable<Inst>
    {
        public static final DataOut.Serializer<Inst> SERIALIZER;
        public static final DataIn.Deserializer<Inst> DESERIALIZER;
        public final ResourceLocation id;
        public final ITextComponent title;
        public final boolean requiresConfirm;
        public final Icon icon;
        public boolean enabled;
        public int order;
        
        private Inst(final DataIn data) {
            this.id = data.readResourceLocation();
            this.title = data.readTextComponent();
            this.requiresConfirm = data.readBoolean();
            this.icon = data.readIcon();
            this.enabled = data.readBoolean();
            this.order = data.readVarInt();
        }
        
        public Inst(final Action action, final Type t) {
            this.id = action.getId();
            this.title = action.getTitle();
            this.requiresConfirm = action.getRequireConfirm();
            this.icon = action.getIcon();
            this.enabled = t.isEnabled();
            this.order = action.getOrder();
        }
        
        private void writeData(final DataOut data) {
            data.writeResourceLocation(this.id);
            data.writeTextComponent(this.title);
            data.writeBoolean(this.requiresConfirm);
            data.writeIcon(this.icon);
            data.writeBoolean(this.enabled);
            data.writeVarInt(this.order);
        }
        
        @Override
        public int compareTo(final Inst o) {
            final int i = Integer.compare(this.order, o.order);
            return (i == 0) ? this.title.func_150260_c().compareToIgnoreCase(o.title.func_150260_c()) : i;
        }
        
        static {
            SERIALIZER = ((data, object) -> object.writeData(data));
            DESERIALIZER = Inst::new;
        }
    }
}
