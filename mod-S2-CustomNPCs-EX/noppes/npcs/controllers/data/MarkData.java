// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import noppes.npcs.api.handler.data.IAvailability;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import noppes.npcs.api.entity.data.IMark;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class MarkData implements ICapabilityProvider
{
    @CapabilityInject(MarkData.class)
    public static Capability<MarkData> MARKDATA_CAPABILITY;
    private static final String NBTKEY = "cnpcmarkdata";
    private static final ResourceLocation CAPKEY;
    private EntityLivingBase entity;
    public List<Mark> marks;
    
    public MarkData() {
        this.marks = new ArrayList<Mark>();
    }
    
    public void setNBT(final NBTTagCompound compound) {
        final List<Mark> marks = new ArrayList<Mark>();
        final NBTTagList list = compound.func_150295_c("marks", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound c = list.func_150305_b(i);
            final Mark m = new Mark();
            m.type = c.func_74762_e("type");
            m.color = c.func_74762_e("color");
            m.availability.readFromNBT(c.func_74775_l("availability"));
            marks.add(m);
        }
        this.marks = marks;
    }
    
    public NBTTagCompound getNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        final NBTTagList list = new NBTTagList();
        for (final Mark m : this.marks) {
            final NBTTagCompound c = new NBTTagCompound();
            c.func_74768_a("type", m.type);
            c.func_74768_a("color", m.color);
            c.func_74782_a("availability", (NBTBase)m.availability.writeToNBT(new NBTTagCompound()));
            list.func_74742_a((NBTBase)c);
        }
        compound.func_74782_a("marks", (NBTBase)list);
        return compound;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == MarkData.MARKDATA_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (this.hasCapability(capability, facing)) {
            return (T)this;
        }
        return null;
    }
    
    public static void register(final AttachCapabilitiesEvent<Entity> event) {
        event.addCapability(MarkData.CAPKEY, (ICapabilityProvider)new MarkData());
    }
    
    public void save() {
        this.entity.getEntityData().func_74782_a("cnpcmarkdata", (NBTBase)this.getNBT());
    }
    
    public IMark addMark(final int type) {
        final Mark m = new Mark();
        m.type = type;
        this.marks.add(m);
        if (!this.entity.field_70170_p.field_72995_K) {
            this.syncClients();
        }
        return m;
    }
    
    public IMark addMark(final int type, final int color) {
        final Mark m = new Mark();
        m.type = type;
        m.color = color;
        this.marks.add(m);
        if (!this.entity.field_70170_p.field_72995_K) {
            this.syncClients();
        }
        return m;
    }
    
    public static MarkData get(final EntityLivingBase entity) {
        final MarkData data = (MarkData)entity.getCapability((Capability)MarkData.MARKDATA_CAPABILITY, (EnumFacing)null);
        if (data.entity == null) {
            data.entity = entity;
            data.setNBT(entity.getEntityData().func_74775_l("cnpcmarkdata"));
        }
        return data;
    }
    
    public void syncClients() {
        Server.sendToAll(this.entity.func_184102_h(), EnumPacketClient.MARK_DATA, this.entity.func_145782_y(), this.getNBT());
    }
    
    static {
        MarkData.MARKDATA_CAPABILITY = null;
        CAPKEY = new ResourceLocation("customnpcs", "markdata");
    }
    
    public class Mark implements IMark
    {
        public int type;
        public Availability availability;
        public int color;
        
        public Mark() {
            this.type = 0;
            this.availability = new Availability();
            this.color = 16772433;
        }
        
        @Override
        public IAvailability getAvailability() {
            return this.availability;
        }
        
        @Override
        public int getColor() {
            return this.color;
        }
        
        @Override
        public void setColor(final int color) {
            this.color = color;
        }
        
        @Override
        public int getType() {
            return this.type;
        }
        
        @Override
        public void setType(final int type) {
            this.type = type;
        }
        
        @Override
        public void update() {
            MarkData.this.syncClients();
        }
    }
}
