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

public class QubbleAnimation implements INBTSerializable<NBTTagCompound>
{
    private String name;
    private List<QubbleAnimationKeyframe> keyframes;
    
    private QubbleAnimation() {
        this.keyframes = new ArrayList<QubbleAnimationKeyframe>();
    }
    
    public static QubbleAnimation create(final String name) {
        final QubbleAnimation animation = new QubbleAnimation();
        animation.setName(name);
        return animation;
    }
    
    public static QubbleAnimation deserialize(final NBTTagCompound compound) {
        final QubbleAnimation animation = new QubbleAnimation();
        animation.deserializeNBT(compound);
        return animation;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("name", this.name);
        final NBTTagList keyframesTag = new NBTTagList();
        for (final QubbleAnimationKeyframe keyframe : this.keyframes) {
            keyframesTag.func_74742_a((NBTBase)keyframe.serializeNBT());
        }
        compound.func_74782_a("keyframes", (NBTBase)keyframesTag);
        return compound;
    }
    
    public void deserializeNBT(final NBTTagCompound compound) {
        this.name = compound.func_74779_i("name");
        final NBTTagList keyframesTag = compound.func_150295_c("name", 10);
        for (int i = 0; i < keyframesTag.func_74745_c(); ++i) {
            this.keyframes.add(QubbleAnimationKeyframe.deserialize(keyframesTag.func_150305_b(i)));
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public List<QubbleAnimationKeyframe> getKeyframes() {
        return this.keyframes;
    }
    
    public QubbleAnimation copy() {
        final QubbleAnimation animation = create(this.getName());
        animation.getKeyframes().addAll(this.getKeyframes().stream().map((Function<? super Object, ?>)QubbleAnimationKeyframe::copy).collect((Collector<? super Object, ?, Collection<? extends QubbleAnimationKeyframe>>)Collectors.toList()));
        return animation;
    }
}
