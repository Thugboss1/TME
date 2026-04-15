// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.qubble;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class QubbleAnimationKeyframe implements INBTSerializable<NBTTagCompound>
{
    private int duration;
    private Type type;
    private List<QubbleAnimationAction> actions;
    
    private QubbleAnimationKeyframe() {
        this.actions = new ArrayList<QubbleAnimationAction>();
    }
    
    public static QubbleAnimationKeyframe create(final int duration, final Type type) {
        final QubbleAnimationKeyframe keyframe = new QubbleAnimationKeyframe();
        keyframe.setDuration(duration);
        keyframe.setType(type);
        return keyframe;
    }
    
    public static QubbleAnimationKeyframe deserialize(final NBTTagCompound compound) {
        final QubbleAnimationKeyframe keyframe = new QubbleAnimationKeyframe();
        keyframe.deserializeNBT(compound);
        return keyframe;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("duration", this.duration);
        compound.func_74778_a("type", this.type.name());
        final NBTTagList actionsTag = new NBTTagList();
        for (final QubbleAnimationAction action : this.actions) {
            actionsTag.func_74742_a((NBTBase)action.serializeNBT());
        }
        compound.func_74782_a("actions", (NBTBase)actionsTag);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.duration = compound.func_74762_e("duration");
        this.type = Type.valueOf(compound.func_74779_i("type"));
        final NBTTagList actionsTag = compound.func_150295_c("actions", 10);
        for (int i = 0; i < actionsTag.func_74745_c(); ++i) {
            this.actions.add(QubbleAnimationAction.deserialize(actionsTag.func_150305_b(i)));
        }
    }
    
    public int getDuration() {
        return this.duration;
    }
    
    public void setDuration(final int duration) {
        this.duration = duration;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public void setType(final Type type) {
        this.type = type;
    }
    
    public List<QubbleAnimationAction> getActions() {
        return this.actions;
    }
    
    public QubbleAnimationKeyframe copy() {
        final QubbleAnimationKeyframe keyframe = create(this.getDuration(), this.getType());
        keyframe.getActions().addAll(this.getActions().stream().map((Function<? super Object, ?>)QubbleAnimationAction::copy).collect((Collector<? super Object, ?, Collection<? extends QubbleAnimationAction>>)Collectors.toList()));
        return keyframe;
    }
    
    public enum Type
    {
        DYNAMIC, 
        STATIC, 
        RESET;
    }
}
